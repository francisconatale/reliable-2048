package ar.oasis;

import java.util.Arrays;

/**
 * Unified CLI entrypoint for Oasis.
 *
 * <pre>
 *   oasis generate <sourceRoot> <daikonOutputFile> [--depth N] [--out DIR]
 *   oasis eval <promptFile.txt> [--model MODEL]
 * </pre>
 */
public class Main {

    public static void main(String[] args) throws Exception {
        if (args.length == 0 || isHelp(args[0])) {
            printUsage();
            if (args.length == 0) {
                System.exit(1);
            }
            return;
        }

        String command = args[0];
        String[] rest = Arrays.copyOfRange(args, 1, args.length);

        switch (command) {
            case "generate":
                ar.oasis.context.Main.main(rest);
                break;
            case "eval":
                ar.oasis.evaluation.Main.main(rest);
                break;
            default:
                System.err.println("Unknown command: " + command);
                System.err.println();
                printUsage();
                System.exit(1);
        }
    }

    private static boolean isHelp(String arg) {
        return "--help".equals(arg) || "-h".equals(arg) || "help".equals(arg);
    }

    private static void printUsage() {
        System.err.println("Usage: oasis <command> [options]");
        System.err.println();
        System.err.println("Commands:");
        System.err.println("  generate   Generate per-method prompts from Daikon output + Java source");
        System.err.println("  eval       Evaluate a generated prompt with an LLM (OpenRouter)");
        System.err.println();
        System.err.println("Run 'oasis <command> --help' for command-specific help.");
    }
}
