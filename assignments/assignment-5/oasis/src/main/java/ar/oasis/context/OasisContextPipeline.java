package ar.oasis.context;

import ar.oasis.context.InvariantParser.ProgramPointInvariants;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Connects {@link InvariantParser} and {@link ContextBuilder} to produce
 * method-level bundles (pre/post invariants + source code context) for OASIs.
 */
public class OasisContextPipeline {

    private final InvariantParser invariantParser;
    private final ContextBuilder contextBuilder;

    public OasisContextPipeline(Path sourceRoot, int maxDepth) {
        this.invariantParser = new InvariantParser();
        this.contextBuilder = new ContextBuilder(sourceRoot, maxDepth);
    }

    public List<MethodBundle> run(Path daikonOutputFile) throws IOException {
        List<ProgramPointInvariants> sections = invariantParser.parse(daikonOutputFile);
        Map<String, List<String>> objectInvariantsByClass = new LinkedHashMap<>();
        Map<String, MethodBundle> bundlesByMethod = new LinkedHashMap<>();

        collectInvariants(sections, objectInvariantsByClass, bundlesByMethod);
        attachObjectInvariantsAndCodeContext(bundlesByMethod, objectInvariantsByClass);

        return new ArrayList<>(bundlesByMethod.values());
    }

    private void collectInvariants(
            List<ProgramPointInvariants> sections,
            Map<String, List<String>> objectInvariantsByClass,
            Map<String, MethodBundle> bundlesByMethod) {
        for (ProgramPointInvariants section : sections) {
            if (!section.isMethodPoint() && "OBJECT".equals(section.getProgramPoint())) {
                objectInvariantsByClass
                        .computeIfAbsent(section.getClassName(), key -> new ArrayList<>())
                        .addAll(section.getInvariants());
                continue;
            }
            if (!section.isGlobalMethodPoint()) {
                continue;
            }
            String methodKey = section.getClassName() + "." + section.getMethodName();
            MethodBundle bundle = bundlesByMethod.computeIfAbsent(
                    methodKey, key -> new MethodBundle(section.getClassName(), section.getMethodName()));

            if ("ENTER".equals(section.getProgramPoint())) {
                bundle.getPreInvariants().addAll(section.getInvariants());
            } else if ("EXIT".equals(section.getProgramPoint())) {
                bundle.getPostInvariants().addAll(section.getInvariants());
            }
        }
    }

    private void attachObjectInvariantsAndCodeContext(
            Map<String, MethodBundle> bundlesByMethod,
            Map<String, List<String>> objectInvariantsByClass) throws IOException {
        for (MethodBundle bundle : bundlesByMethod.values()) {
            List<String> classInvariants = objectInvariantsByClass.get(bundle.getClassName());
            if (classInvariants != null) {
                bundle.getObjectInvariants().addAll(classInvariants);
            }
            try {
                bundle.setCodeContext(contextBuilder.buildContext(
                        bundle.getClassName(), bundle.getMethodName()));
            } catch (IllegalArgumentException ignored) {
                // Constructors or synthetic methods may not match MethodDeclaration; skip context.
            }
        }
    }

    private static final String USER_PROMPT_TEMPLATE_RESOURCE = "/prompts/user-prompt.txt";

    public static String loadUserPromptTemplate() throws IOException {
        try (InputStream in = OasisContextPipeline.class.getResourceAsStream(USER_PROMPT_TEMPLATE_RESOURCE)) {
            if (in == null) {
                throw new IllegalStateException("Missing user prompt template resource: " + USER_PROMPT_TEMPLATE_RESOURCE);
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = in.read(buf)) != -1) {
                out.write(buf, 0, n);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    public static String formatPrompt(String template, MethodBundle bundle) {
        return template
                .replace("{{METHOD_SIGNATURE}}", bundle.getClassName() + "." + bundle.getMethodName())
                .replace("{{JAVA_SOURCE_CODE}}", formatCodeContext(bundle.getCodeContext()))
                .replace("{{OBJECT_INVARIANTS}}", formatInvariants(bundle.getObjectInvariants()))
                .replace("{{PRE_INVARIANTS}}", formatInvariants(bundle.getPreInvariants()))
                .replace("{{POST_INVARIANTS}}", formatInvariants(bundle.getPostInvariants()))
                .replace("{{TEST_RESULTS}}", "(not available)")
                .replace("{{MUTATION_RESULTS}}", "(not available)")
                .replace("{{METHOD_SPECIFICATION}}", "(not available)");
    }

    private static String formatInvariants(List<String> invariants) {
        return invariants.isEmpty() ? "(none)" : String.join("\n", invariants);
    }

    private static String formatCodeContext(Map<String, String> codeContext) {
        StringBuilder code = new StringBuilder();
        codeContext.forEach((signature, source) ->
                code.append("// ").append(signature).append("\n").append(source).append("\n\n"));
        return code.toString().trim();
    }

    private static void dumpPrompts(List<MethodBundle> bundles, Path outputDir) throws IOException {
        String template = loadUserPromptTemplate();
        for (MethodBundle bundle : bundles) {
            if (bundle.getCodeContext().isEmpty()) {
                continue;
            }
            Path classDir = outputDir.resolve(simpleClassName(bundle.getClassName()));
            Files.createDirectories(classDir);

            String prompt = formatPrompt(template, bundle);
            Files.write(
                    classDir.resolve(bundle.getMethodName() + ".txt"),
                    prompt.getBytes(StandardCharsets.UTF_8));
        }
    }

    private static String simpleClassName(String fullClassName) {
        int lastDot = fullClassName.lastIndexOf('.');
        return lastDot >= 0 ? fullClassName.substring(lastDot + 1) : fullClassName;
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Usage: OasisContextPipeline <sourceRoot> <daikonOutputFile> [maxDepth]");
            System.exit(1);
        }
        Path sourceRoot = Paths.get(args[0]);
        Path daikonFile = Paths.get(args[1]);
        int maxDepth = args.length >= 3 ? Integer.parseInt(args[2]) : ContextBuilder.DEFAULT_MAX_DEPTH;

        OasisContextPipeline pipeline = new OasisContextPipeline(sourceRoot, maxDepth);
        List<MethodBundle> bundles = pipeline.run(daikonFile);

        Path outputDir = Paths.get("prompts-dump");
        dumpPrompts(bundles, outputDir);
        System.out.println("Dumped prompts to: " + outputDir.toAbsolutePath());
    }
}
