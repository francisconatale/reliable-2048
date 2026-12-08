package ar.oasis.context;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.printer.configuration.DefaultConfigurationOption;
import com.github.javaparser.printer.configuration.DefaultPrinterConfiguration;
import com.github.javaparser.printer.configuration.DefaultPrinterConfiguration.ConfigOption;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.resolution.declarations.ResolvedMethodDeclaration;
import com.github.javaparser.symbolsolver.JavaSymbolSolver;
import com.github.javaparser.symbolsolver.javaparsermodel.declarations.JavaParserMethodDeclaration;
import com.github.javaparser.symbolsolver.resolution.typesolvers.CombinedTypeSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.JavaParserTypeSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.ReflectionTypeSolver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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
public class ContextBuilder {

    public static final int DEFAULT_MAX_DEPTH = 2;

    private final Path sourceRoot;
    private final int maxDepth;
    private final Map<String, CompilationUnit> parsedUnits = new LinkedHashMap<>();

    public ContextBuilder(Path sourceRoot, int maxDepth) {
        this.sourceRoot = sourceRoot.toAbsolutePath().normalize();
        this.maxDepth = maxDepth;
        configureSymbolSolver();
    }

    /**
     * Builds an ordered map of {@code qualifiedSignature -> methodSource}
     * starting from {@code className.methodName} down to {@code maxDepth}.
     */
    public Map<String, String> buildContext(String className, String methodName) throws IOException {
        parseSourceTreeIfNeeded();

        MethodDeclaration entryMethod = findTargetMethod(className, methodName)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Method not found: " + className + "." + methodName));

        Map<String, String> contextBySignature = new LinkedHashMap<>();
        Set<String> visitedSignatures = new HashSet<>();
        collectDependencies(entryMethod, 0, visitedSignatures, contextBySignature);
        return contextBySignature;
    }

    private void configureSymbolSolver() {
        CombinedTypeSolver typeSolver = new CombinedTypeSolver(
                new ReflectionTypeSolver(),
                new JavaParserTypeSolver(sourceRoot)
        );
        StaticJavaParser.getParserConfiguration()
                .setSymbolResolver(new JavaSymbolSolver(typeSolver));
    }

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
        contextBySignature.put(signature, method.toString(
                new DefaultPrinterConfiguration().addOption(
                        new DefaultConfigurationOption(ConfigOption.PRINT_COMMENTS, false))));

        if (currentDepth >= maxDepth) {
            return;
        }

        for (MethodCallExpr call : method.findAll(MethodCallExpr.class)) {
            resolveProjectMethod(call).ifPresent(target ->
                    collectDependencies(target, currentDepth + 1, visitedSignatures, contextBySignature));
        }
    }

    private Optional<MethodDeclaration> resolveProjectMethod(MethodCallExpr call) {
        try {
            ResolvedMethodDeclaration resolved = call.resolve();
            // Only JavaParserMethodDeclaration belongs to our sourceRoot;
            // ReflectionMethodDeclaration (JDK/libraries) is intentionally skipped.
            if (resolved instanceof JavaParserMethodDeclaration) {
                return Optional.of(((JavaParserMethodDeclaration) resolved).getWrappedNode());
            }
        } catch (RuntimeException ignored) {
            // Unresolvable calls (e.g., missing external jars) are skipped gracefully.
        }
        return Optional.empty();
    }

    private Optional<MethodDeclaration> findTargetMethod(String className, String methodName) {
        for (CompilationUnit unit : parsedUnits.values()) {
            for (ClassOrInterfaceDeclaration type : unit.findAll(ClassOrInterfaceDeclaration.class)) {
                if (matchesClassName(type, className)) {
                    List<MethodDeclaration> matches = type.getMethodsByName(methodName);
                    if (!matches.isEmpty()) {
                        return Optional.of(matches.get(0));
                    }
                }
            }
        }
        return Optional.empty();
    }

    private static boolean matchesClassName(ClassOrInterfaceDeclaration type, String targetName) {
        String qualifiedName = type.getFullyQualifiedName().orElse(type.getNameAsString());
        return qualifiedName.equals(targetName) || type.getNameAsString().equals(targetName);
    }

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
            parsedUnits.put(file.toString(), StaticJavaParser.parse(file));
        }
    }

    private static String formatQualifiedSignature(MethodDeclaration method) {
        String owner = method.findAncestor(ClassOrInterfaceDeclaration.class)
                .flatMap(ClassOrInterfaceDeclaration::getFullyQualifiedName)
                .orElse("<unknown>");
        return owner + "." + method.getSignature().asString();
    }

    private static void printContext(Map<String, String> contextBySignature) {
        for (Map.Entry<String, String> entry : contextBySignature.entrySet()) {
            System.out.println("// === " + entry.getKey() + " ===");
            System.out.println(entry.getValue());
            System.out.println();
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("Usage: ContextBuilder <sourceRoot> <className> <methodName> [maxDepth]");
            System.exit(1);
        }
        Path sourceRoot = Paths.get(args[0]);
        String className = args[1];
        String methodName = args[2];
        int maxDepth = args.length >= 4 ? Integer.parseInt(args[3]) : DEFAULT_MAX_DEPTH;

        ContextBuilder builder = new ContextBuilder(sourceRoot, maxDepth);
        printContext(builder.buildContext(className, methodName));
    }
}
