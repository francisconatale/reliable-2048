package ar.oasis.llm.payload;

/**
 * Fallback payload strategy for models/providers that reject {@code response_format}.
 */
public class PlainChatPayloadStrategy implements PayloadStrategy {

    private final double temperature;

    public PlainChatPayloadStrategy(double temperature) {
        this.temperature = temperature;
    }

    public PlainChatPayloadStrategy() {
        this(0.2);
    }

    @Override
    public String buildPayload(String model, String systemPrompt, String userPrompt) {
        return "{"
                + "\"model\":\"" + PayloadStrategy.escapeJson(model) + "\","
                + "\"temperature\":" + temperature + ","
                + "\"messages\":["
                + "{\"role\":\"system\",\"content\":\"" + PayloadStrategy.escapeJson(systemPrompt) + "\"},"
                + "{\"role\":\"user\",\"content\":\"" + PayloadStrategy.escapeJson(userPrompt) + "\"}"
                + "]"
                + "}";
    }
}
