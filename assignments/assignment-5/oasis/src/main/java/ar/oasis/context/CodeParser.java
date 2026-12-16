package ar.oasis.context;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.CallableDeclaration;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.ConstructorDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.comments.Comment;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.resolution.declarations.ResolvedMethodDeclaration;
import com.github.javaparser.symbolsolver.javaparsermodel.declarations.JavaParserMethodDeclaration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Extracts a target Java method and its transitive project-local dependencies
 * up to a bounded call depth, using JavaParser and JavaSymbolSolver.
 */
public class CodeParser {

    public static final int DEFAULT_MAX_DEPTH = 2;
    public static final String INCLUDE_MARKER = "@oasis-include";

    private final Path sourceRoot;
    private final int maxDepth;
    private final JavaParser parser;
    private final List<CompilationUnit> parsedUnits = new ArrayList<>();

    public CodeParser(Path sourceRoot, int maxDepth, JavaParser parser) {
        this.sourceRoot = sourceRoot.toAbsolutePath().normalize();
        this.maxDepth = maxDepth;
        this.parser = parser;
    }

    /**
     * Builds an ordered map of {@code qualifiedSignature -> methodSource}
     * starting from {@code className.methodName} down to {@code maxDepth}.
     */
    public Map<String, String> buildContext(String className, String methodName) throws IOException {
        parseSourceTreeIfNeeded();

        ClassOrInterfaceDeclaration ownerClass = findTargetClass(className)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Class not found: " + className));

        MethodDeclaration entryMethod = selectEntryMethod(ownerClass, className, methodName);

        Map<String, String> contextBySignature = new LinkedHashMap<>();
        Set<String> visitedSignatures = new HashSet<>();
        collectDependencies(entryMethod, 0, visitedSignatures, contextBySignature);
        collectConstructors(ownerClass, contextBySignature);
        return contextBySignature;
    }

    // Lazily parse all .java files under sourceRoot once and cache their ASTs.
    private void parseSourceTreeIfNeeded() throws IOException {
        if (!parsedUnits.isEmpty()) {
            return;
        }
        List<Path> javaFiles;
        try (Stream<Path> walk = Files.walk(sourceRoot)) {
            javaFiles = walk
                    .filter(path -> path.toString().endsWith(".java"))
                    .collect(Collectors.toList());
        }
        for (Path file : javaFiles) {
            parser.parse(file).getResult().ifPresent(parsedUnits::add);
        }
    }

    // Locate the first matching class declaration in the cached ASTs.
    private Optional<ClassOrInterfaceDeclaration> findTargetClass(String className) {
        for (CompilationUnit unit : parsedUnits) {
            for (ClassOrInterfaceDeclaration type : unit.findAll(ClassOrInterfaceDeclaration.class)) {
                if (matchesClassName(type, className)) {
                    return Optional.of(type);
                }
            }
        }
        return Optional.empty();
    }

    // Match either the fully qualified name (ar.pkg.Board) or simple name (Board).
    private static boolean matchesClassName(ClassOrInterfaceDeclaration type, String targetName) {
        String qualifiedName = type.getFullyQualifiedName().orElse(type.getNameAsString());
        return qualifiedName.equals(targetName) || type.getNameAsString().equals(targetName);
    }

    // Recursively collect the method source (stripped of comments/annotations) and its callees up to maxDepth.
    private void collectDependencies(
            MethodDeclaration method,
            int currentDepth,
            Set<String> visitedSignatures,
            Map<String, String> contextBySignature
    ) {
        String signature = formatQualifiedSignature(method);
        // Prevent infinite recursion on direct or mutually recursive calls.
        if (!visitedSignatures.add(signature)) {
            return;
        }
        contextBySignature.put(signature, stripCommentsAndAnnotations(method));

        if (currentDepth >= maxDepth) {
            return;
        }

        for (MethodCallExpr call : method.findAll(MethodCallExpr.class)) {
            resolveProjectMethod(call).ifPresent(target ->
                    collectDependencies(target, currentDepth + 1, visitedSignatures, contextBySignature));
        }
    }

    private static MethodDeclaration selectEntryMethod(
            ClassOrInterfaceDeclaration ownerClass,
            String className,
            String methodName
    ) {
        List<MethodDeclaration> candidates = ownerClass.getMethodsByName(methodName);
        if (candidates.isEmpty()) {
            throw new IllegalArgumentException("Method not found: " + className + "." + methodName);
        }
        return candidates.stream()
                .filter(CodeParser::hasIncludeMarker)
                .findFirst()
                .orElse(candidates.get(0));
    }

    // Include marked constructors if any exist; otherwise include all target class constructors.
    private void collectConstructors(
            ClassOrInterfaceDeclaration ownerClass,
            Map<String, String> contextBySignature
    ) {
        List<ConstructorDeclaration> allConstructors = ownerClass.getConstructors();
        List<ConstructorDeclaration> markedConstructors = allConstructors.stream()
                .filter(CodeParser::hasIncludeMarker)
                .collect(Collectors.toList());
        List<ConstructorDeclaration> toInclude = markedConstructors.isEmpty()
                ? allConstructors
                : markedConstructors;

        for (ConstructorDeclaration constructor : toInclude) {
            String signature = formatQualifiedSignature(constructor);
            contextBySignature.putIfAbsent(signature, stripCommentsAndAnnotations(constructor));
        }
    }

    private static boolean hasIncludeMarker(CallableDeclaration<?> callable) {
        boolean inHeaderComment = callable.getComment()
                .map(comment -> comment.getContent().contains(INCLUDE_MARKER))
                .orElse(false);
        if (inHeaderComment) {
            return true;
        }
        boolean inBodyComment = callable.getAllContainedComments().stream()
                .anyMatch(comment -> comment.getContent().contains(INCLUDE_MARKER));
        if (inBodyComment) {
            return true;
        }
        return callable.getAnnotations().stream()
                .anyMatch(annotation -> annotation.getNameAsString().equals("OasisInclude"));
    }

    private static String stripCommentsAndAnnotations(CallableDeclaration<?> callable) {
        CallableDeclaration<?> withoutComments = callable.clone();
        withoutComments.removeComment();
        withoutComments.getAllContainedComments().forEach(Comment::remove);
        withoutComments.getAnnotations().clear();
        return withoutComments.toString();
    }

    // Build "pkg.Class.callable(Params)" to uniquely identify methods and constructors across classes.
    private static String formatQualifiedSignature(CallableDeclaration<?> callable) {
        String owner = callable.findAncestor(ClassOrInterfaceDeclaration.class)
                .flatMap(ClassOrInterfaceDeclaration::getFullyQualifiedName)
                .orElse("<unknown>");
        return owner + "." + callable.getSignature().asString();
    }

    // Resolve a method call to its project-local AST declaration, skipping JDK/external calls.
    private Optional<MethodDeclaration> resolveProjectMethod(MethodCallExpr call) {
        try {
            ResolvedMethodDeclaration resolved = call.resolve();
            if (resolved instanceof JavaParserMethodDeclaration) {
                return Optional.of(((JavaParserMethodDeclaration) resolved).getWrappedNode());
            }
        } catch (RuntimeException ignored) {
            // Unresolvable calls (e.g., missing external jars) are skipped gracefully.
        }
        return Optional.empty();
    }
}
