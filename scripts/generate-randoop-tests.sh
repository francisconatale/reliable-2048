#!/usr/bin/env bash
set -euo pipefail

TIME_LIMIT="${1:-30}"
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
cd "$PROJECT_ROOT"

mvn -q compile

CLASSES_FILE="$SCRIPT_DIR/test-classes.txt"
if [ ! -f "$CLASSES_FILE" ]; then
    echo "[ERROR] Missing classes file: $CLASSES_FILE" >&2
    exit 1
fi

CLASSLIST_FILE="$(mktemp)"
trap 'rm -f "$CLASSLIST_FILE"' EXIT

grep -vE '^\s*(#|$)' "$CLASSES_FILE" > "$CLASSLIST_FILE"
if [ ! -s "$CLASSLIST_FILE" ]; then
    echo "[ERROR] No classes defined in $CLASSES_FILE" >&2
    exit 1
fi

java -cp "target/classes:lib/randoop-all-4.3.4.jar" randoop.main.Main gentests \
    --classlist="$CLASSLIST_FILE" \
    --time-limit="$TIME_LIMIT" \
    --maxsize=25 \
    --randomseed=42 \
    --omit-methods='.*ConsoleGameView.*|.*MainCLI.*' \
    --junit-output-dir=src/test/java \
    --junit-package-name=ar.edu.unrc.game2048.randoop.generated
