package ar.oasis.llm;

import java.io.IOException;

/**
 * Abstraction for an LLM chat client, allowing different providers or
 * offline test doubles (e.g., replay/mock clients) to be swapped cleanly.
 */
public interface LlmClient {

    String chat(String systemPrompt, String userPrompt) throws IOException;
}
