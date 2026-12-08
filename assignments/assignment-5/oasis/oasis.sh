#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")"

if [ $# -lt 2 ]; then
  echo "Uso: ./oasis.sh <Clase> <metodo> [modelo]"
  echo "Ejemplo: ./oasis.sh Board repOK"
  if [ -d prompts-dump ]; then
    echo ""
    echo "Clases/métodos disponibles en prompts-dump/:"
    find prompts-dump -name "*.txt" | sed 's|^prompts-dump/||; s|\.txt$||; s|/| |' | sort
  fi
  exit 1
fi

CLASS="$1"
METHOD="$2"
MODEL="${3:-}"
PROMPT_FILE="prompts-dump/${CLASS}/${METHOD}.txt"

if [ ! -f "$PROMPT_FILE" ]; then
  echo "No existe $PROMPT_FILE"
  exit 1
fi

MVN_PID=""
TMP_OUT=$(mktemp)

cleanup() {
  if [ -n "$MVN_PID" ] && kill -0 "$MVN_PID" 2>/dev/null; then
    kill "$MVN_PID" 2>/dev/null || true
    wait "$MVN_PID" 2>/dev/null || true
  fi
  rm -f "$TMP_OUT"
  if [ -t 2 ]; then
    printf "\r\033[K" >&2
  fi
}
trap cleanup EXIT INT TERM

if [ -n "$MODEL" ]; then
  mvn -q compile exec:java -Dexec.mainClass=ar.oasis.OasisRunner "-Dexec.args=${PROMPT_FILE} ${MODEL}" >"$TMP_OUT" 2>&1 &
else
  mvn -q compile exec:java -Dexec.mainClass=ar.oasis.OasisRunner "-Dexec.args=${PROMPT_FILE}" >"$TMP_OUT" 2>&1 &
fi
MVN_PID=$!

START_TIME=$(date +%s)
SPINNER='⠋⠙⠹⠸⠼⠴⠦⠧⠇⠏'

if [ -t 2 ]; then
  i=0
  while kill -0 "$MVN_PID" 2>/dev/null; do
    ELAPSED=$(( $(date +%s) - START_TIME ))
    MINS=$(( ELAPSED / 60 ))
    SECS=$(( ELAPSED % 60 ))
    CHAR="${SPINNER:$((i % ${#SPINNER})):1}"
    printf "\r%s Esperando respuesta del LLM... (%02d:%02d)" "$CHAR" "$MINS" "$SECS" >&2
    i=$((i + 1))
    sleep 0.1
  done
  printf "\r\033[K" >&2
fi

set +e
wait "$MVN_PID"
EXIT_CODE=$?
set -e

cat "$TMP_OUT"
exit "$EXIT_CODE"
