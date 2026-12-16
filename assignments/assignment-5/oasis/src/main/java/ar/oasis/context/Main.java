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
import java.util.ArrayList;
import java.util.List;

/**
 * CLI entrypoint for generating per-method prompt files into an output directory.
 */
public class Main {

    private static final String USER_PROMPT_TEMPLATE_RESOURCE = "/prompts/user-prompt.txt";
    private static final String DEFAULT_OUTPUT_DIR = "prompts-dump";

    public static void main(String[] args) throws Exception {
        Config config;
        try {
            config = parseArgs(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println();
            printUsage();
            System.exit(1);
            return;
        }

        if (config.help) {
            printUsage();
            return;
        }

        CodeParser codeParser = new CodeParser(config.sourceRoot, config.maxDepth, createJavaParser(config.sourceRoot));
        String userPromptTemplate = loadUserPromptTemplate();
        PromptGenerator generator = new PromptGenerator(new InvariantParser(), codeParser, userPromptTemplate);

        List<MethodContext> contexts = generator.buildContexts(config.daikonFile);
        int written = writePromptsToDisk(generator, contexts, config.outputDir);
        System.out.println("Dumped " + written + " prompt(s) to: " + config.outputDir.toAbsolutePath());
        int skipped = contexts.size() - written;
        if (skipped > 0) {
            System.err.println("Skipped " + skipped + " method(s) with no resolved code context.");
        }
    }

    static final class Config {
        Path sourceRoot;
        Path daikonFile;
        int maxDepth = CodeParser.DEFAULT_MAX_DEPTH;
        Path outputDir = Paths.get(DEFAULT_OUTPUT_DIR);
        boolean help;
    }

    static Config parseArgs(String[] args) {
        Config config = new Config();
        List<String> positional = new ArrayList<>();
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if ("--help".equals(arg) || "-h".equals(arg)) {
                config.help = true;
                return config;
            } else if ("--out".equals(arg) || "-o".equals(arg)) {
                config.outputDir = Paths.get(requireValue(args, ++i, arg));
            } else if (arg.startsWith("--out=")) {
                config.outputDir = Paths.get(arg.substring("--out=".length()));
            } else if ("--depth".equals(arg) || "-d".equals(arg)) {
                config.maxDepth = parseDepth(requireValue(args, ++i, arg));
            } else if (arg.startsWith("--depth=")) {
                config.maxDepth = parseDepth(arg.substring("--depth=".length()));
            } else if (arg.startsWith("-")) {
                throw new IllegalArgumentException("Unknown option: " + arg);
            } else {
                positional.add(arg);
            }
        }

        if (positional.size() < 2 || positional.size() > 4) {
            throw new IllegalArgumentException("Expected <sourceRoot> <daikonOutputFile> [maxDepth] [outputDir].");
        }
        config.sourceRoot = Paths.get(positional.get(0));
        config.daikonFile = Paths.get(positional.get(1));
        if (positional.size() >= 3) {
            config.maxDepth = parseDepth(positional.get(2));
        }
        if (positional.size() >= 4) {
            config.outputDir = Paths.get(positional.get(3));
        }
        return config;
    }

    private static String requireValue(String[] args, int index, String option) {
        if (index >= args.length) {
            throw new IllegalArgumentException("Missing value for " + option);
        }
        return args[index];
    }

    private static int parseDepth(String value) {
        try {
            int depth = Integer.parseInt(value);
            if (depth < 0) {
                throw new IllegalArgumentException("maxDepth must be >= 0: " + value);
            }
            return depth;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid maxDepth: " + value);
        }
    }

    static void printUsage() {
        System.err.println("Usage: oasis generate <sourceRoot> <daikonOutputFile> [maxDepth] [outputDir]");
        System.err.println("       oasis generate <sourceRoot> <daikonOutputFile> [--depth N] [--out DIR]");
        System.err.println();
        System.err.println("Arguments:");
        System.err.println("  sourceRoot        Root directory containing Java sources of the target program");
        System.err.println("  daikonOutputFile  Daikon text output (.txt)");
        System.err.println("  maxDepth          Dependency depth to follow (default: " + CodeParser.DEFAULT_MAX_DEPTH + ")");
        System.err.println("  outputDir         Output directory for prompts (default: " + DEFAULT_OUTPUT_DIR + ")");
    }

    private static int writePromptsToDisk(
            PromptGenerator generator,
            List<MethodContext> contexts,
            Path outputDir) throws IOException {
        int written = 0;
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
            written++;
        }
        return written;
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
