#!/usr/bin/env bash
set -euo pipefail

TIME_PER_CLASS="${1:-1}"
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
cd "$PROJECT_ROOT"

MVN=(mvn)
JAVA_BIN="java"
if [[ "$(java -version 2>&1 | head -n 1)" != *'"1.8.'* ]]; then
    JDK8_HOME=$(ls -d /usr/lib/jvm/java-8-* 2>/dev/null | head -n 1 || true)
    if [ -z "$JDK8_HOME" ] || [ ! -x "$JDK8_HOME/bin/java" ]; then
        echo "[ERROR] EvoSuite requires JDK 8 in /usr/lib/jvm/java-8-*" >&2
        exit 1
    fi
    JAVA_BIN="$JDK8_HOME/bin/java"
    MVN=(env JAVA_HOME="$JDK8_HOME" PATH="$JDK8_HOME/bin:$PATH" mvn)
fi

EVOSUITE_JAR="${EVOSUITE_JAR:-$HOME/.m2/repository/org/evosuite/evosuite-master/1.0.6/evosuite-master-1.0.6.jar}"
if [ ! -f "$EVOSUITE_JAR" ]; then
    echo "[ERROR] Missing EvoSuite jar: $EVOSUITE_JAR" >&2
    exit 1
fi

CLASSES_FILE="$SCRIPT_DIR/test-classes.txt"
if [ ! -f "$CLASSES_FILE" ]; then
    echo "[ERROR] Missing classes file: $CLASSES_FILE" >&2
    exit 1
fi

mapfile -t CLASSES < <(grep -vE '^\s*(#|$)' "$CLASSES_FILE")
if [ "${#CLASSES[@]}" -eq 0 ]; then
    echo "[ERROR] No classes defined in $CLASSES_FILE" >&2
    exit 1
fi

SEARCH_BUDGET=$((TIME_PER_CLASS * 60))

EVOSUITE_PKG_DIR="src/test/java/ar/edu/unrc/game2048/evosuite"
mkdir -p "$EVOSUITE_PKG_DIR"

"${MVN[@]}" -q compile
for CLASS in "${CLASSES[@]}"; do
    echo "[EvoSuite] Generating tests for $CLASS (budget=${SEARCH_BUDGET}s)..."
    "$JAVA_BIN" -jar "$EVOSUITE_JAR" \
        -class "$CLASS" \
        -projectCP target/classes \
        -Dsearch_budget="$SEARCH_BUDGET" \
        -Dtest_dir=src/test/java \
        -Duse_separate_classloader=false \
        -Dvirtual_net=false
done

find src/test/java/ar/edu/unrc/game2048 -path "$EVOSUITE_PKG_DIR" -prune -o -name "*_ESTest*.java" -type f -print | while read -r file; do
    sed -i 's/^package ar\.edu\.unrc\.game2048\.[^;]*;/package ar.edu.unrc.game2048.evosuite;/' "$file"
    mv "$file" "$EVOSUITE_PKG_DIR/"
done
