package ar.oasis.llm.payload;

/**
 * Payload strategy for models supporting {@code response_format: {"type": "json_object"}}.
 */
public class JsonModePayloadStrategy implements PayloadStrategy {

    private final double temperature;

    public JsonModePayloadStrategy(double temperature) {
        this.temperature = temperature;
    }

    public JsonModePayloadStrategy() {
        this(0.2);
    }

    @Override
    public String buildPayload(String model, String systemPrompt, String userPrompt) {
        return "{"
                + "\"model\":\"" + PayloadStrategy.escapeJson(model) + "\","
                + "\"temperature\":" + temperature + ","
                + "\"response_format\":{\"type\":\"json_object\"},"
                + "\"messages\":["
                + "{\"role\":\"system\",\"content\":\"" + PayloadStrategy.escapeJson(systemPrompt) + "\"},"
                + "{\"role\":\"user\",\"content\":\"" + PayloadStrategy.escapeJson(userPrompt) + "\"}"
                + "]"
                + "}";
    }
}
