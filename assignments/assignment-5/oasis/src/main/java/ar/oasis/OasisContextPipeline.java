package ar.oasis;

import ar.oasis.context.ContextBuilder;
import ar.oasis.parser.InvariantParser;
import ar.oasis.parser.InvariantParser.ProgramPointInvariants;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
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

    public static class MethodBundle {
        private final String className;
        private final String methodName;
        private final List<String> objectInvariants = new ArrayList<>();
        private final List<String> preInvariants = new ArrayList<>();
        private final List<String> postInvariants = new ArrayList<>();
        private Map<String, String> codeContext = new LinkedHashMap<>();

        public MethodBundle(String className, String methodName) {
            this.className = className;
            this.methodName = methodName;
        }

        public String getClassName() {
            return className;
        }

        public String getMethodName() {
            return methodName;
        }

        public List<String> getObjectInvariants() {
            return objectInvariants;
        }

        public List<String> getPreInvariants() {
            return preInvariants;
        }

        public List<String> getPostInvariants() {
            return postInvariants;
        }

        public Map<String, String> getCodeContext() {
            return codeContext;
        }
    }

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

        for (ProgramPointInvariants section : sections) {
            if (!section.isMethodPoint() && "OBJECT".equals(section.getProgramPoint())) {
                objectInvariantsByClass
                        .computeIfAbsent(section.getClassName(), k -> new ArrayList<>())
                        .addAll(section.getInvariants());
                continue;
            }
            if (!section.isGlobalMethodPoint()) {
                continue;
            }
            String key = section.getClassName() + "." + section.getMethodName();
            MethodBundle bundle = bundlesByMethod.computeIfAbsent(
                    key, k -> new MethodBundle(section.getClassName(), section.getMethodName()));

            if ("ENTER".equals(section.getProgramPoint())) {
                bundle.preInvariants.addAll(section.getInvariants());
            } else if ("EXIT".equals(section.getProgramPoint())) {
                bundle.postInvariants.addAll(section.getInvariants());
            }
        }

        for (MethodBundle bundle : bundlesByMethod.values()) {
            List<String> objInvs = objectInvariantsByClass.get(bundle.getClassName());
            if (objInvs != null) {
                bundle.objectInvariants.addAll(objInvs);
            }
            try {
                bundle.codeContext = contextBuilder.buildContext(
                        bundle.getClassName(), bundle.getMethodName());
            } catch (IllegalArgumentException ignored) {
                // Constructors or synthetic methods may not match MethodDeclaration; skip context.
            }
        }

        return new ArrayList<>(bundlesByMethod.values());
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

    public static String formatPrompt(String template, MethodBundle b) {
        String objectInvs = b.getObjectInvariants().isEmpty()
                ? "(none)"
                : String.join("\n", b.getObjectInvariants());
        String preInvs = b.getPreInvariants().isEmpty()
                ? "(none)"
                : String.join("\n", b.getPreInvariants());
        String postInvs = b.getPostInvariants().isEmpty()
                ? "(none)"
                : String.join("\n", b.getPostInvariants());

        StringBuilder code = new StringBuilder();
        b.getCodeContext().forEach((sig, src) ->
                code.append("// ").append(sig).append("\n").append(src).append("\n\n"));

        return template
                .replace("{{METHOD_SIGNATURE}}", b.getClassName() + "." + b.getMethodName())
                .replace("{{JAVA_SOURCE_CODE}}", code.toString().trim())
                .replace("{{OBJECT_INVARIANTS}}", objectInvs)
                .replace("{{PRE_INVARIANTS}}", preInvs)
                .replace("{{POST_INVARIANTS}}", postInvs)
                .replace("{{TEST_RESULTS}}", "(not available)")
                .replace("{{MUTATION_RESULTS}}", "(not available)")
                .replace("{{METHOD_SPECIFICATION}}", "(not available)");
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

        String template = loadUserPromptTemplate();
        Path outDir = Paths.get("prompts-dump");
        for (MethodBundle b : bundles) {
            if (b.getCodeContext().isEmpty()) {
                continue;
            }
            String simpleClass = b.getClassName().contains(".")
                    ? b.getClassName().substring(b.getClassName().lastIndexOf('.') + 1)
                    : b.getClassName();
            Path classDir = outDir.resolve(simpleClass);
            java.nio.file.Files.createDirectories(classDir);

            String prompt = formatPrompt(template, b);
            java.nio.file.Files.write(
                    classDir.resolve(b.getMethodName() + ".txt"),
                    prompt.getBytes(StandardCharsets.UTF_8));
        }
        System.out.println("Dumped prompts to: " + outDir.toAbsolutePath());
    }
}
