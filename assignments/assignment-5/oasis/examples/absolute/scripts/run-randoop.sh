#!/usr/bin/env bash
set -euo pipefail

TIME_LIMIT="${1:-5}"
DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
EXAMPLE_ROOT="$(cd "$DIR/.." && pwd)"
PROJECT_ROOT="$(cd "$EXAMPLE_ROOT/../../../../.." && pwd)"
RANDOOP_JAR="$PROJECT_ROOT/lib/randoop-all-4.3.4.jar"
DAIKON_JAR="$PROJECT_ROOT/lib/daikon.jar"
CHICORY_PREMAIN="$PROJECT_ROOT/lib/ChicoryPremain.jar"

OUT_CLASSES="$EXAMPLE_ROOT/out/classes"
RANDOOP_SRC="$EXAMPLE_ROOT/tests"
RANDOOP_OUT="$EXAMPLE_ROOT/out/randoop"

mkdir -p "$OUT_CLASSES" "$RANDOOP_SRC" "$RANDOOP_OUT"

echo ">> Compiling Absolute.java..."
javac -g -d "$OUT_CLASSES" "$EXAMPLE_ROOT/src/absolute/Absolute.java"

echo ">> Generating Randoop tests (${TIME_LIMIT}s)..."
java -cp "$OUT_CLASSES:$RANDOOP_JAR" randoop.main.Main gentests \
    --testclass=absolute.Absolute \
    --time-limit="$TIME_LIMIT" \
    --randomseed=42 \
    --junit-output-dir="$RANDOOP_SRC" \
    --junit-package-name=randoop

echo ">> Compiling generated Randoop tests..."
javac -g -cp "$OUT_CLASSES:$RANDOOP_JAR" -d "$OUT_CLASSES" "$RANDOOP_SRC"/randoop/*.java

echo ">> Running Chicory on Randoop tests..."
java -cp "$DAIKON_JAR:$OUT_CLASSES:$RANDOOP_JAR" daikon.Chicory \
    --premain="$CHICORY_PREMAIN" \
    --ppt-select-pattern='^absolute\.Absolute' \
    --ppt-omit-pattern='^randoop\.' \
    --output-dir="$RANDOOP_OUT" \
    --dtrace-file=daikon.dtrace.gz \
    org.junit.runner.JUnitCore randoop.RegressionTest < /dev/null || true

if [ ! -s "$RANDOOP_OUT/daikon.dtrace.gz" ]; then
    echo "[ERROR] Chicory did not produce $RANDOOP_OUT/daikon.dtrace.gz" >&2
    exit 1
fi

echo ">> Running Daikon..."
java -cp "$DAIKON_JAR" daikon.Daikon \
    -o "$RANDOOP_OUT/invariants.inv.gz" \
    "$RANDOOP_OUT/daikon.dtrace.gz" > "$RANDOOP_OUT/invariants.txt"

echo ">> Done. Invariants written to $RANDOOP_OUT/invariants.txt"
