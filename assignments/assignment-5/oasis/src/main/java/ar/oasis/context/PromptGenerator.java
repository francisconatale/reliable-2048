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

    public List<MethodContext> buildContexts(Path daikonOutputFile) throws IOException {
        List<ProgramPointInvariants> allProgramPoints = invariantParser.parse(daikonOutputFile);
        List<MethodContext> contexts = groupInvariantsByMethod(allProgramPoints);
        attachCodeContext(contexts);
        return contexts;
    }

    private List<MethodContext> groupInvariantsByMethod(List<ProgramPointInvariants> allProgramPoints) {
        Map<String, List<String>> objectInvariantsByClass = extractObjectInvariantsByClass(allProgramPoints);
        Map<String, MethodContext> contextsByMethod = new LinkedHashMap<>();

        for (ProgramPointInvariants point : allProgramPoints) {
            if (!point.isGlobalMethodPoint()) {
                continue;
            }
            MethodContext context = getOrCreateContext(contextsByMethod, point, objectInvariantsByClass);
            if (point.isEnter()) {
                context.getPreInvariants().addAll(point.getInvariants());
            } else if (point.isExit()) {
                context.getPostInvariants().addAll(point.getInvariants());
            }
        }

        return new ArrayList<>(contextsByMethod.values());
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

    private MethodContext getOrCreateContext(
            Map<String, MethodContext> contextsByMethod,
            ProgramPointInvariants point,
            Map<String, List<String>> objectInvariantsByClass) {
        String methodKey = point.getClassName() + "." + point.getMethodName();
        return contextsByMethod.computeIfAbsent(methodKey, key -> {
            MethodContext context = new MethodContext(point.getClassName(), point.getMethodName());
            context.getObjectInvariants().addAll(
                    objectInvariantsByClass.getOrDefault(point.getClassName(), Collections.emptyList()));
            return context;
        });
    }

    private void attachCodeContext(List<MethodContext> contexts) throws IOException {
        for (MethodContext context : contexts) {
            try {
                context.setCodeContext(codeParser.buildContext(
                        context.getClassName(), context.getMethodName()));
            } catch (IllegalArgumentException ignored) {
                // Constructors or synthetic methods may not match MethodDeclaration; skip context.
            }
        }
    }

    public String formatPrompt(MethodContext context) {
        return template
                .replace("{{METHOD_SIGNATURE}}", context.getClassName() + "." + context.getMethodName())
                .replace("{{JAVA_SOURCE_CODE}}", formatCodeContext(context.getCodeContext()))
                .replace("{{OBJECT_INVARIANTS}}", formatInvariants(context.getObjectInvariants()))
                .replace("{{PRE_INVARIANTS}}", formatInvariants(context.getPreInvariants()))
                .replace("{{POST_INVARIANTS}}", formatInvariants(context.getPostInvariants()))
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
