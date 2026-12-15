package ar.oasis.context;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.symbolsolver.JavaSymbolSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.CombinedTypeSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.JavaParserTypeSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.ReflectionTypeSolver;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * CLI entrypoint for generating per-method prompt files into {@code prompts-dump/}.
 */
public class Main {

    private static final String USER_PROMPT_TEMPLATE_RESOURCE = "/prompts/user-prompt.txt";

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Usage: Main <sourceRoot> <daikonOutputFile> [maxDepth]");
            System.exit(1);
        }
        Path sourceRoot = Paths.get(args[0]);
        Path daikonFile = Paths.get(args[1]);
        int maxDepth = args.length >= 3 ? Integer.parseInt(args[2]) : CodeParser.DEFAULT_MAX_DEPTH;

        CodeParser codeParser = new CodeParser(sourceRoot, maxDepth, createJavaParser(sourceRoot));
        String userPromptTemplate = loadUserPromptTemplate();
        PromptGenerator generator = new PromptGenerator(new InvariantParser(), codeParser, userPromptTemplate);

        Path outputDir = Paths.get("prompts-dump");
        List<MethodContext> contexts = generator.buildContexts(daikonFile);
        writePromptsToDisk(generator, contexts, outputDir);
        System.out.println("Dumped prompts to: " + outputDir.toAbsolutePath());
    }

    private static void writePromptsToDisk(
            PromptGenerator generator,
            List<MethodContext> contexts,
            Path outputDir) throws IOException {
        for (MethodContext context : contexts) {
            if (context.getCodeContext().isEmpty()) {
                continue;
            }
            Path classDir = outputDir.resolve(simpleClassName(context.getClassName()));
            Files.createDirectories(classDir);

            String prompt = generator.formatPrompt(context);
            Files.write(
                    classDir.resolve(context.getMethodName() + ".txt"),
                    prompt.getBytes(StandardCharsets.UTF_8));
        }
    }

    private static String simpleClassName(String fullClassName) {
        int lastDot = fullClassName.lastIndexOf('.');
        return lastDot >= 0 ? fullClassName.substring(lastDot + 1) : fullClassName;
    }

    private static String loadUserPromptTemplate() throws IOException {
        try (InputStream in = Main.class.getResourceAsStream(USER_PROMPT_TEMPLATE_RESOURCE)) {
            if (in == null) {
                throw new IllegalStateException("Missing user prompt template resource: " + USER_PROMPT_TEMPLATE_RESOURCE);
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = in.read(buf)) != -1) {
                out.write(buf, 0, n);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    private static JavaParser createJavaParser(Path sourceRoot) {
        CombinedTypeSolver typeSolver = new CombinedTypeSolver(
                new ReflectionTypeSolver(),
                new JavaParserTypeSolver(sourceRoot.toAbsolutePath().normalize())
        );
        ParserConfiguration config = new ParserConfiguration()
                .setSymbolResolver(new JavaSymbolSolver(typeSolver));
        return new JavaParser(config);
    }
}
