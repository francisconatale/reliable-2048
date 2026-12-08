package ar.oasis.llm;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

/**
 * Resolves configuration values from process environment variables first,
 * falling back to a local {@code .env} file (current dir or parent dir).
 */
public final class EnvLoader {

    private static Map<String, String> cachedDotEnv;

    private EnvLoader() {
    }

    public static String get(String key) {
        String env = System.getenv(key);
        if (env != null && !env.isEmpty()) {
            return env;
        }
        return loadDotEnv().get(key);
    }

    private static synchronized Map<String, String> loadDotEnv() {
        if (cachedDotEnv != null) {
            return cachedDotEnv;
        }
        Map<String, String> map = new HashMap<>();
        Path[] candidates = { Paths.get(".env"), Paths.get("..", ".env") };
        for (Path candidate : candidates) {
            if (Files.isRegularFile(candidate)) {
                parseFile(candidate, map);
                break;
            }
        }
        cachedDotEnv = map;
        return cachedDotEnv;
    }

    private static void parseFile(Path path, Map<String, String> target) {
        try {
            for (String rawLine : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                String line = rawLine.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                int eq = line.indexOf('=');
                if (eq <= 0) {
                    continue;
                }
                String k = line.substring(0, eq).trim();
                String v = stripQuotes(line.substring(eq + 1).trim());
                target.put(k, v);
            }
        } catch (IOException ignored) {
            // If .env cannot be read, fall back to missing-key error downstream.
        }
    }

    private static String stripQuotes(String value) {
        if (value.length() >= 2
                && ((value.startsWith("\"") && value.endsWith("\""))
                || (value.startsWith("'") && value.endsWith("'")))) {
            return value.substring(1, value.length() - 1);
        }
        return value;
    }
}
