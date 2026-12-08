package ar.oasis;

import ar.oasis.OasisContextPipeline.MethodBundle;
import ar.oasis.context.ContextBuilder;
import ar.oasis.llm.LlmClient;
import ar.oasis.llm.OpenAiCompatLlmClient;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Sends a method's invariants + code context (from {@link OasisContextPipeline})
 * to {@link LlmClient} and requests a structured FP/FN/OK verdict.
 */
public class OasisRunner {

    private static final String SYSTEM_PROMPT_RESOURCE = "/prompts/system-prompt.txt";

    private static String loadSystemPrompt() throws IOException {
        try (InputStream in = OasisRunner.class.getResourceAsStream(SYSTEM_PROMPT_RESOURCE)) {
            if (in == null) {
                throw new IllegalStateException("Missing system prompt resource: " + SYSTEM_PROMPT_RESOURCE);
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[4096];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8).trim();
        }
    }

    private static void runPipeline(Path sourceRoot, Path daikonFile, String provider, String model) throws Exception {
        OasisContextPipeline pipeline = new OasisContextPipeline(sourceRoot, ContextBuilder.DEFAULT_MAX_DEPTH);
        List<MethodBundle> bundles = pipeline.run(daikonFile);
        String systemPrompt = loadSystemPrompt();
        String userTemplate = OasisContextPipeline.loadUserPromptTemplate();
        LlmClient client = new OpenAiCompatLlmClient(provider, model);

        for (MethodBundle bundle : bundles) {
            if (bundle.getCodeContext().isEmpty()) {
                continue;
            }
            String userPrompt = OasisContextPipeline.formatPrompt(userTemplate, bundle);
            String response = client.chat(systemPrompt, userPrompt);
            System.out.println("=== " + bundle.getClassName() + "." + bundle.getMethodName() + " ===");
            System.out.println(response);
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage:");
            System.err.println("  OasisRunner <promptFile.txt> [provider] [model]");
            System.err.println("  OasisRunner --pipeline <sourceRoot> <daikonOutputFile> [provider] [model]");
            System.exit(1);
        }

        if ("--pipeline".equals(args[0])) {
            if (args.length < 3) {
                System.err.println("Usage: OasisRunner --pipeline <sourceRoot> <daikonOutputFile> [provider] [model]");
                System.exit(1);
            }
            Path sourceRoot = Paths.get(args[1]);
            Path daikonFile = Paths.get(args[2]);
            String provider = args.length >= 4 ? args[3] : OpenAiCompatLlmClient.DEFAULT_PROVIDER;
            String model = args.length >= 5 ? args[4] : null;
            runPipeline(sourceRoot, daikonFile, provider, model);
            return;
        }

        Path promptFile = Paths.get(args[0]);
        String provider = args.length >= 2 ? args[1] : OpenAiCompatLlmClient.DEFAULT_PROVIDER;
        String model = args.length >= 3 ? args[2] : null;

        String systemPrompt = loadSystemPrompt();
        String userPrompt = new String(Files.readAllBytes(promptFile), StandardCharsets.UTF_8);
        LlmClient client = new OpenAiCompatLlmClient(provider, model);
        String response = client.chat(systemPrompt, userPrompt);
        System.out.println(response);
    }
}
