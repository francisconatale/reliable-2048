#!/usr/bin/env bash
set -euo pipefail

PROFILE="${1:-manual-tests}"
PPT_PATTERN="${2:-^ar\.edu\.unrc\.game2048\.}"
TEST_CLASS="${3:-}"

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
DAIKON_JAR="$PROJECT_ROOT/lib/daikon.jar"
CHICORY_PREMAIN="$PROJECT_ROOT/lib/ChicoryPremain.jar"
OUT_DIR="$PROJECT_ROOT/test-reports/$PROFILE/daikon"

if [ ! -f "$DAIKON_JAR" ] || [ ! -f "$CHICORY_PREMAIN" ]; then
    echo "[ERROR] Missing daikon.jar or ChicoryPremain.jar in $PROJECT_ROOT/lib" >&2
    exit 1
fi

cd "$PROJECT_ROOT"
mkdir -p "$OUT_DIR"

JAVA_BIN="java"
MVN=(mvn)
if [ "$PROFILE" = "evosuite-tests" ] && [[ "$(java -version 2>&1 | head -n 1)" != *'"1.8.'* ]]; then
    JDK8_HOME=$(ls -d /usr/lib/jvm/java-8-* 2>/dev/null | head -n 1 || true)
    if [ -z "$JDK8_HOME" ] || [ ! -x "$JDK8_HOME/bin/java" ]; then
        echo "[ERROR] evosuite-tests requires JDK 8 in /usr/lib/jvm/java-8-*" >&2
        exit 1
    fi
    JAVA_BIN="$JDK8_HOME/bin/java"
    MVN=(env JAVA_HOME="$JDK8_HOME" PATH="$JDK8_HOME/bin:$PATH" mvn)
fi

echo ">> [$PROFILE] Compiling and building test classpath..."
CP_FILE="$OUT_DIR/classpath.txt"
"${MVN[@]}" -q test-compile dependency:build-classpath -Dmdep.outputFile="$CP_FILE" -P "$PROFILE"
TEST_CP="$PROJECT_ROOT/target/test-classes:$PROJECT_ROOT/target/classes:$(cat "$CP_FILE")"

echo ">> [$PROFILE] Discovering test classes..."
SUBDIR=""
case "$PROFILE" in
    manual-tests) SUBDIR="ar/edu/unrc/game2048/manual" ;;
    randoop-tests) SUBDIR="ar/edu/unrc/game2048/randoop" ;;
    evosuite-tests) SUBDIR="ar/edu/unrc/game2048/evosuite" ;;
esac
SEARCH_DIR="$PROJECT_ROOT/target/test-classes${SUBDIR:+/$SUBDIR}"

if [ -n "$TEST_CLASS" ]; then
    TEST_CLASSES=("$TEST_CLASS")
else
    mapfile -t TEST_CLASSES < <(
        find "$SEARCH_DIR" -name '*Test*.class' ! -name '*$*' \
            | sed "s|$PROJECT_ROOT/target/test-classes/||; s|\.class$||; s|/|.|g" \
            | sort
    )
fi

if [ "${#TEST_CLASSES[@]}" -eq 0 ]; then
    echo "[ERROR] No test classes found in target/test-classes for profile $PROFILE" >&2
    exit 1
fi

DTRACE_FILE="$OUT_DIR/daikon.dtrace.gz"
INV_FILE="$OUT_DIR/invariants.inv.gz"
REPORT_FILE="$OUT_DIR/invariants.txt"

echo ">> [$PROFILE] Running Chicory on ${#TEST_CLASSES[@]} test classes (pattern: $PPT_PATTERN)..."
if [ "$PROFILE" = "manual-tests" ]; then
    JUNIT5_JAR="$PROJECT_ROOT/lib/junit-platform-console-standalone-1.9.2.jar"
    if [ ! -f "$JUNIT5_JAR" ]; then
        echo "[ERROR] Missing $JUNIT5_JAR for JUnit 5 tests" >&2
        exit 1
    fi
    "$JAVA_BIN" -cp "$DAIKON_JAR:$JUNIT5_JAR:$TEST_CP" daikon.Chicory \
        --premain="$CHICORY_PREMAIN" \
        --ppt-select-pattern="$PPT_PATTERN" \
        --ppt-omit-pattern='\.(manual|randoop|evosuite)\.' \
        --output-dir="$OUT_DIR" \
        --dtrace-file=daikon.dtrace.gz \
        org.junit.platform.console.ConsoleLauncher \
        --select-package ar.edu.unrc.game2048.manual || true
else
    "$JAVA_BIN" -cp "$DAIKON_JAR:$TEST_CP" daikon.Chicory \
        --premain="$CHICORY_PREMAIN" \
        --ppt-select-pattern="$PPT_PATTERN" \
        --ppt-omit-pattern='\.(manual|randoop|evosuite)\.' \
        --output-dir="$OUT_DIR" \
        --dtrace-file=daikon.dtrace.gz \
        org.junit.runner.JUnitCore "${TEST_CLASSES[@]}" < /dev/null || true
fi

if [ ! -s "$DTRACE_FILE" ]; then
    echo "[ERROR] Chicory did not produce $DTRACE_FILE" >&2
    exit 1
fi

echo ">> [$PROFILE] Running Daikon invariant detector..."
"$JAVA_BIN" -cp "$DAIKON_JAR" daikon.Daikon \
    -o "$INV_FILE" \
    "$DTRACE_FILE" > "$REPORT_FILE"

echo ">> [$PROFILE] Done. Invariants written to $REPORT_FILE"
