package ar.oasis.llm.payload;

/**
 * Strategy for building the JSON request payload for an LLM {@code /chat/completions}
 * endpoint, allowing model-specific parameters (e.g. {@code response_format}, {@code temperature}).
 */
public interface PayloadStrategy {

    String buildPayload(String model, String systemPrompt, String userPrompt);

    static String escapeJson(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
