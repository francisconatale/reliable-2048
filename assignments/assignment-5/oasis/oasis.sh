#!/usr/bin/env bash
set -euo pipefail

DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

if [ $# -lt 2 ]; then
  echo "Uso: ./oasis.sh <Clase> <metodo> [modelo]"
  echo "Ejemplo: ./oasis.sh Board repOK"
  if [ -d "$DIR/prompts-dump" ]; then
    echo ""
    echo "Clases/métodos disponibles en prompts-dump/:"
    find "$DIR/prompts-dump" -name "*.txt" | sed "s|^$DIR/prompts-dump/||; s|\\.txt$||; s|/| |" | sort
  fi
  exit 1
fi

CLASS="$1"
METHOD="$2"
MODEL="${3:-}"
PROMPT_FILE="$DIR/prompts-dump/${CLASS}/${METHOD}.txt"

if [ ! -f "$PROMPT_FILE" ]; then
  echo "No existe $PROMPT_FILE" >&2
  exit 1
fi

if [ -n "$MODEL" ]; then
  exec "$DIR/oasis" eval "$PROMPT_FILE" --model "$MODEL"
else
  exec "$DIR/oasis" eval "$PROMPT_FILE"
fi
