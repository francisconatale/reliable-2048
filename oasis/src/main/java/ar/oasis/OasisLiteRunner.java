package ar.oasis;

import ar.oasis.llm.LlmClient;
import ar.oasis.llm.OpenAiCompatLlmClient;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Sends a method's invariants + code context (from {@link OasisContextPipeline})
 * to {@link LlmClient} and requests a structured FP/FN/OK verdict.
 */
public class OasisLiteRunner {

    private static final String SYSTEM_PROMPT =
            "You are OASIs-Lite, a Java oracle assessment assistant.\n"
            + "Given a method's Daikon pre/post invariants and its source code context, "
            + "determine whether the invariants suffer from:\n"
            + "- FP (False Positive): invariant is too strong and fails on valid inputs.\n"
            + "- FN (False Negative): invariant is too weak and misses faulty states.\n"
            + "- OK: invariant accurately captures the intended behavior.\n\n"
            + "Respond ONLY with a valid JSON object matching this exact schema:\n"
            + "{\n"
            + "  \"verdict\": \"FP | FN | OK\",\n"
            + "  \"reason\": \"concise explanation\",\n"
            + "  \"counterexample\": \"concrete input or scenario if verdict != OK, else empty string\"\n"
            + "}";

    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: OasisLiteRunner <promptFile.txt> [provider] [model]");
            System.exit(1);
        }
        Path promptFile = Paths.get(args[0]);
        String provider = args.length >= 2 ? args[1] : OpenAiCompatLlmClient.DEFAULT_PROVIDER;
        String model = args.length >= 3 ? args[2] : null;

        String userPrompt = new String(Files.readAllBytes(promptFile), StandardCharsets.UTF_8);
        LlmClient client = new OpenAiCompatLlmClient(provider, model);
        String response = client.chat(SYSTEM_PROMPT, userPrompt);
        System.out.println(response);
    }
}
