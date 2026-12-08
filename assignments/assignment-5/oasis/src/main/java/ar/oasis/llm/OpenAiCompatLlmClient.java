package ar.oasis.llm;

import ar.oasis.llm.payload.JsonModePayloadStrategy;
import ar.oasis.llm.payload.PayloadStrategy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/**
 * OpenAI-compatible {@code /chat/completions} client in pure Java 8,
 * supporting OpenRouter and NVIDIA via {@link PayloadStrategy}.
 */
public class OpenAiCompatLlmClient implements LlmClient {

    public static final String DEFAULT_PROVIDER = "openrouter";
    private static final String OPENROUTER_URL = "https://openrouter.ai/api/v1/chat/completions";
    private static final String NVIDIA_URL = "https://integrate.api.nvidia.com/v1/chat/completions";
    private static final String DEFAULT_OPENROUTER_MODEL = "meta-llama/llama-3.3-70b-instruct:free";
    private static final String DEFAULT_NVIDIA_MODEL = "meta/llama-3.3-70b-instruct";

    private final String endpointUrl;
    private final String apiKey;
    private final String model;
    private final PayloadStrategy payloadStrategy;

    public OpenAiCompatLlmClient(String provider, String modelOverride) {
        this(provider, modelOverride, new JsonModePayloadStrategy());
    }

    public OpenAiCompatLlmClient(String provider, String modelOverride, PayloadStrategy payloadStrategy) {
        this.payloadStrategy = payloadStrategy;
        String p = (provider == null || provider.isEmpty()) ? DEFAULT_PROVIDER : provider.toLowerCase();
        String envVar;
        String defaultModel;

        if ("nvidia".equals(p)) {
            this.endpointUrl = NVIDIA_URL;
            envVar = "NVIDIA_API_KEY";
            defaultModel = DEFAULT_NVIDIA_MODEL;
        } else if ("openrouter".equals(p)) {
            this.endpointUrl = OPENROUTER_URL;
            envVar = "OPENROUTER_API_KEY";
            defaultModel = DEFAULT_OPENROUTER_MODEL;
        } else {
            throw new IllegalArgumentException("Unknown provider: " + provider + " (use openrouter or nvidia)");
        }

        this.apiKey = EnvLoader.get(envVar);
        if (this.apiKey == null || this.apiKey.isEmpty()) {
            throw new IllegalStateException("Missing API key: set " + envVar + " in environment or .env");
        }

        String envModel = EnvLoader.get("OASIS_MODEL");
        this.model = (modelOverride != null && !modelOverride.isEmpty())
                ? modelOverride
                : (envModel != null && !envModel.isEmpty() ? envModel : defaultModel);
    }

    @Override
    public String chat(String systemPrompt, String userPrompt) throws IOException {
        String payload = payloadStrategy.buildPayload(model, systemPrompt, userPrompt);

        HttpURLConnection conn = (HttpURLConnection) new URL(endpointUrl).openConnection();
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
        int marker = json.indexOf("\"content\"");
        if (marker < 0) {
            return json;
        }
        int colon = json.indexOf(':', marker);
        int startQuote = json.indexOf('"', colon + 1);
        if (startQuote < 0) {
            return json;
        }
        StringBuilder out = new StringBuilder();
        boolean escaped = false;
        for (int i = startQuote + 1; i < json.length(); i++) {
            char c = json.charAt(i);
            if (escaped) {
                switch (c) {
                    case 'n': out.append('\n'); break;
                    case 't': out.append('\t'); break;
                    case 'r': out.append('\r'); break;
                    case '"': out.append('"'); break;
                    case '\\': out.append('\\'); break;
                    default: out.append(c); break;
                }
                escaped = false;
            } else if (c == '\\') {
                escaped = true;
            } else if (c == '"') {
                break;
            } else {
                out.append(c);
            }
        }
        return out.toString();
    }
}
