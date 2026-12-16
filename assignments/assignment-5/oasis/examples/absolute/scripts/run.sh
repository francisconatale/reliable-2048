#!/usr/bin/env bash
set -euo pipefail

DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
EXAMPLE_ROOT="$(cd "$DIR/.." && pwd)"
PROJECT_ROOT="$(cd "$EXAMPLE_ROOT/../../../../.." && pwd)"
DAIKON_JAR="$PROJECT_ROOT/lib/daikon.jar"
CHICORY_PREMAIN="$PROJECT_ROOT/lib/ChicoryPremain.jar"
OUT_DIR="$EXAMPLE_ROOT/out/direct"

mkdir -p "$OUT_DIR"

echo ">> Compiling Absolute.java..."
javac -g -d "$OUT_DIR" "$EXAMPLE_ROOT/src/absolute/Absolute.java"

echo ">> Running Chicory..."
java -cp "$DAIKON_JAR:$OUT_DIR" daikon.Chicory \
    --premain="$CHICORY_PREMAIN" \
    --ppt-select-pattern='^absolute\.Absolute' \
    --output-dir="$OUT_DIR" \
    --dtrace-file=daikon.dtrace.gz \
    absolute.Absolute

echo ">> Running Daikon..."
java -cp "$DAIKON_JAR" daikon.Daikon \
    -o "$OUT_DIR/invariants.inv.gz" \
    "$OUT_DIR/daikon.dtrace.gz" > "$OUT_DIR/invariants.txt"

echo ">> Done. Invariants written to $OUT_DIR/invariants.txt"
