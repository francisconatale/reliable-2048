package ar.oasis.evaluation;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/**
 * OpenRouter {@code /chat/completions} client in pure Java 8.
 */
public class OpenRouterClient {

    private static final String OPENROUTER_URL = "https://openrouter.ai/api/v1/chat/completions";
    private static final String DEFAULT_MODEL = "openrouter/free";
    private static final double DEFAULT_TEMPERATURE = 0.2;
    private static final Gson GSON = new Gson();

    private final String apiKey;
    private final String model;

    public OpenRouterClient() {
        this(null);
    }

    public OpenRouterClient(String modelOverride) {
        this.apiKey = System.getenv("OPENROUTER_API_KEY");
        if (this.apiKey == null || this.apiKey.isEmpty()) {
            throw new IllegalStateException("Missing API key: set OPENROUTER_API_KEY in environment");
        }

        String envModel = System.getenv("OASIS_MODEL");
        this.model = (modelOverride != null && !modelOverride.isEmpty())
                ? modelOverride
                : (envModel != null && !envModel.isEmpty() ? envModel : DEFAULT_MODEL);
    }

    public String chat(String systemPrompt, String userPrompt) throws IOException {
        String payload = buildPayload(systemPrompt, userPrompt);

        HttpURLConnection conn = (HttpURLConnection) new URL(OPENROUTER_URL).openConnection();
        conn.setRequestMethod("POST");
        conn.setConnectTimeout(30_000);
        conn.setReadTimeout(120_000);
        conn.setDoOutput(true);
        conn.setRequestProperty("Authorization", "Bearer " + apiKey);
        conn.setRequestProperty("Content-Type", "application/json");

        try (OutputStream os = conn.getOutputStream()) {
            os.write(payload.getBytes(StandardCharsets.UTF_8));
        }

        int status = conn.getResponseCode();
        InputStream stream = status >= 400 ? conn.getErrorStream() : conn.getInputStream();
        String body = readStream(stream);
        if (status >= 400) {
            throw new IOException("LLM HTTP " + status + ": " + body);
        }
        return extractAssistantContent(body);
    }

    private String buildPayload(String systemPrompt, String userPrompt) {
        JsonObject root = new JsonObject();
        root.addProperty("model", model);
        root.addProperty("temperature", DEFAULT_TEMPERATURE);
        JsonObject responseFormat = new JsonObject();
        responseFormat.addProperty("type", "json_object");
        root.add("response_format", responseFormat);

        JsonArray messages = new JsonArray();
        messages.add(message("system", systemPrompt));
        messages.add(message("user", userPrompt));
        root.add("messages", messages);

        return GSON.toJson(root);
    }

    private static JsonObject message(String role, String content) {
        JsonObject msg = new JsonObject();
        msg.addProperty("role", role);
        msg.addProperty("content", content);
        return msg;
    }

    private static String readStream(InputStream stream) throws IOException {
        if (stream == null) {
            return "";
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append('\n');
            }
            return sb.toString();
        }
    }

    private static String extractAssistantContent(String json) {
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();
        return root.getAsJsonArray("choices")
                .get(0).getAsJsonObject()
                .getAsJsonObject("message")
                .get("content").getAsString();
    }
}
