package ar.oasis.context;

import ar.oasis.context.InvariantParser.ProgramPointInvariants;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Combines Daikon invariants with Java source context and formats per-method prompts.
 */
public class PromptGenerator {

    private final InvariantParser invariantParser;
    private final CodeParser codeParser;
    private final String template;

    public PromptGenerator(InvariantParser invariantParser, CodeParser codeParser, String template) {
        this.invariantParser = invariantParser;
        this.codeParser = codeParser;
        this.template = template;
    }

    public List<MethodBundle> buildBundles(Path daikonOutputFile) throws IOException {
        List<ProgramPointInvariants> allProgramPoints = invariantParser.parse(daikonOutputFile);
        List<MethodBundle> bundles = groupInvariantsByMethod(allProgramPoints);
        attachCodeContext(bundles);
        return bundles;
    }

    private List<MethodBundle> groupInvariantsByMethod(List<ProgramPointInvariants> allProgramPoints) {
        Map<String, List<String>> objectInvariantsByClass = extractObjectInvariantsByClass(allProgramPoints);
        Map<String, MethodBundle> bundlesByMethod = new LinkedHashMap<>();

        for (ProgramPointInvariants point : allProgramPoints) {
            if (!point.isGlobalMethodPoint()) {
                continue;
            }
            MethodBundle bundle = getOrCreateBundle(bundlesByMethod, point, objectInvariantsByClass);
            if (point.isEnter()) {
                bundle.getPreInvariants().addAll(point.getInvariants());
            } else if (point.isExit()) {
                bundle.getPostInvariants().addAll(point.getInvariants());
            }
        }

        return new ArrayList<>(bundlesByMethod.values());
    }

    private Map<String, List<String>> extractObjectInvariantsByClass(List<ProgramPointInvariants> allProgramPoints) {
        Map<String, List<String>> invariantsByClass = new LinkedHashMap<>();
        for (ProgramPointInvariants point : allProgramPoints) {
            if (point.isObjectInvariant()) {
                invariantsByClass.computeIfAbsent(point.getClassName(), key -> new ArrayList<>())
                        .addAll(point.getInvariants());
            }
        }
        return invariantsByClass;
    }

    private MethodBundle getOrCreateBundle(
            Map<String, MethodBundle> bundlesByMethod,
            ProgramPointInvariants point,
            Map<String, List<String>> objectInvariantsByClass) {
        String methodKey = point.getClassName() + "." + point.getMethodName();
        return bundlesByMethod.computeIfAbsent(methodKey, key -> {
            MethodBundle bundle = new MethodBundle(point.getClassName(), point.getMethodName());
            bundle.getObjectInvariants().addAll(
                    objectInvariantsByClass.getOrDefault(point.getClassName(), Collections.emptyList()));
            return bundle;
        });
    }

    private void attachCodeContext(List<MethodBundle> bundles) throws IOException {
        for (MethodBundle bundle : bundles) {
            try {
                bundle.setCodeContext(codeParser.buildContext(
                        bundle.getClassName(), bundle.getMethodName()));
            } catch (IllegalArgumentException ignored) {
                // Constructors or synthetic methods may not match MethodDeclaration; skip context.
            }
        }
    }

    public String formatPrompt(MethodBundle bundle) {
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

    private static String formatCodeContext(Map<String, String> codeContext) {
        StringBuilder formattedContext = new StringBuilder();
        codeContext.forEach((signature, source) ->
                formattedContext.append("// ").append(signature).append("\n").append(source).append("\n\n"));
        return formattedContext.toString().trim();
    }

    private static String formatInvariants(List<String> invariants) {
        return invariants.isEmpty() ? "(none)" : String.join("\n", invariants);
    }
}
