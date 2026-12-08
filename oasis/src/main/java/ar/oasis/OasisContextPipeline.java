package ar.oasis;

import ar.oasis.context.ContextBuilder;
import ar.oasis.parser.InvariantParser;
import ar.oasis.parser.InvariantParser.ProgramPointInvariants;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Connects {@link InvariantParser} and {@link ContextBuilder} to produce
 * method-level bundles (pre/post invariants + source code context) for OASIs-Lite.
 */
public class OasisContextPipeline {

    public static class MethodBundle {
        private final String className;
        private final String methodName;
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
        Map<String, MethodBundle> bundlesByMethod = new LinkedHashMap<>();

        for (ProgramPointInvariants section : sections) {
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
            try {
                bundle.codeContext = contextBuilder.buildContext(
                        bundle.getClassName(), bundle.getMethodName());
            } catch (IllegalArgumentException ignored) {
                // Constructors or synthetic methods may not match MethodDeclaration; skip context.
            }
        }

        return new ArrayList<>(bundlesByMethod.values());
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

            StringBuilder sb = new StringBuilder();
            sb.append("METHOD: ").append(b.getClassName()).append(".").append(b.getMethodName()).append("\n\n");
            sb.append("--- PRE (ENTER) ---\n");
            b.getPreInvariants().forEach(inv -> sb.append("  ").append(inv).append("\n"));
            sb.append("\n--- POST (EXIT) ---\n");
            b.getPostInvariants().forEach(inv -> sb.append("  ").append(inv).append("\n"));
            sb.append("\n--- CODE CONTEXT ---\n");
            b.getCodeContext().forEach((sig, code) ->
                    sb.append("// ").append(sig).append("\n").append(code).append("\n\n"));

            java.nio.file.Files.write(
                    classDir.resolve(b.getMethodName() + ".txt"),
                    sb.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        }
        System.out.println("Dumped prompts to: " + outDir.toAbsolutePath());
    }
}
