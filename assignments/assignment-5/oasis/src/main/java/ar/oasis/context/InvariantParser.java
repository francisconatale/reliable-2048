package ar.oasis.context;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parses Daikon text output (including splitting implications {@code ==>} / {@code <==>})
 * into structured {@link ProgramPointInvariants} blocks ready for {@link ContextBuilder}.
 */
public class InvariantParser {

    private static final String SECTION_SEPARATOR =
            "===========================================================================";

    // Matches headers like:
    //   ar.edu.unrc.game2048.Board:::OBJECT
    //   ar.edu.unrc.game2048.Board.repOK():::EXIT
    //   ar.edu.unrc.game2048.Board.move(ar.edu.unrc.game2048.Direction):::EXIT123
    private static final Pattern HEADER_PATTERN =
            Pattern.compile("^([\\w.$]+?)(?:\\.([\\w$<>]+)\\(([^)]*)\\))?:::([A-Z]+\\d*)$");

    public static class ProgramPointInvariants {
        private final String className;
        private final String methodName;
        private final String programPoint;
        private final List<String> invariants;

        public ProgramPointInvariants(
                String className,
                String methodName,
                String programPoint,
                List<String> invariants
        ) {
            this.className = className;
            this.methodName = methodName;
            this.programPoint = programPoint;
            this.invariants = invariants;
        }

        public String getClassName() {
            return className;
        }

        public String getMethodName() {
            return methodName;
        }

        public String getProgramPoint() {
            return programPoint;
        }

        public List<String> getInvariants() {
            return invariants;
        }

        public boolean isMethodPoint() {
            return methodName != null && !methodName.isEmpty();
        }

        /**
         * Global method points are {@code ENTER} or {@code EXIT} without a line-number
         * suffix (e.g., {@code EXIT123} represents a specific return path).
         */
        public boolean isGlobalMethodPoint() {
            return isMethodPoint() && (isEnter() || isExit());
        }

        public boolean isObjectInvariant() {
            return !isMethodPoint() && "OBJECT".equals(programPoint);
        }

        public boolean isEnter() {
            return "ENTER".equals(programPoint);
        }

        public boolean isExit() {
            return "EXIT".equals(programPoint);
        }
    }

    public List<ProgramPointInvariants> parse(Path daikonOutputFile) throws IOException {
        List<String> lines = Files.readAllLines(daikonOutputFile, StandardCharsets.UTF_8);
        List<ProgramPointInvariants> results = new ArrayList<>();

        String currentClass = null;
        String currentMethod = null;
        String currentPoint = null;
        List<String> currentInvariants = new ArrayList<>();
        boolean expectHeader = false;

        for (String rawLine : lines) {
            String line = rawLine.trim();
            if (line.equals(SECTION_SEPARATOR)) {
                flushSection(results, currentClass, currentMethod, currentPoint, currentInvariants);
                currentClass = null;
                currentMethod = null;
                currentPoint = null;
                currentInvariants = new ArrayList<>();
                expectHeader = true;
                continue;
            }

            if (expectHeader) {
                expectHeader = false;
                Matcher matcher = HEADER_PATTERN.matcher(line);
                if (matcher.matches()) {
                    currentClass = matcher.group(1);
                    currentMethod = matcher.group(2);
                    currentPoint = matcher.group(4);
                }
                continue;
            }

            if (currentClass != null && !line.isEmpty()) {
                currentInvariants.add(line);
            }
        }

        flushSection(results, currentClass, currentMethod, currentPoint, currentInvariants);
        return results;
    }

    private static void flushSection(
            List<ProgramPointInvariants> results,
            String className,
            String methodName,
            String programPoint,
            List<String> invariants
    ) {
        if (className == null || invariants.isEmpty()) {
            return;
        }
        results.add(new ProgramPointInvariants(className, methodName, programPoint, invariants));
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: InvariantParser <daikonOutputFile>");
            System.exit(1);
        }
        Path file = Paths.get(args[0]);
        InvariantParser parser = new InvariantParser();
        List<ProgramPointInvariants> sections = parser.parse(file);

        long methodSections = sections.stream().filter(ProgramPointInvariants::isGlobalMethodPoint).count();
        System.out.println("Parsed sections: " + sections.size() + " (global method points: " + methodSections + ")");
        sections.stream()
                .filter(ProgramPointInvariants::isGlobalMethodPoint)
                .forEach(s -> {
                    System.out.println("=== " + s.getClassName() + "." + s.getMethodName()
                            + ":::" + s.getProgramPoint() + " ===");
                    s.getInvariants().forEach(inv -> System.out.println("  " + inv));
                    System.out.println();
                });
    }
}
