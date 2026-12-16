#!/usr/bin/env bash
set -euo pipefail

usage() {
  cat >&2 <<'EOF'
Uso:
  ./run-daikon.sh --project DIR --pkg REGEX --out DIR --cp EXTRA_CP --tests com.pkg.Test1 [com.pkg.Test2 ...]

Genera traza + invariantes Daikon para un proyecto Java (JUnit 4).

Opciones:
  --project DIR   Raíz del proyecto target (donde corre mvn)
  --pkg REGEX     Patrón de clases a instrumentar (ej: '^com\.mi\.paquete\.')
  --out DIR       Carpeta de salida (se crean dtrace + daikon-output.txt)
  --cp EXTRA_CP   Classpath extra (opcional; se suma a classes/test-classes/deps)
  --daikon JAR    Ruta a daikon.jar (default: $DAIKON_JAR o ./lib/daikon.jar)
  --tests ...     Clases de test JUnit4 (al menos una)

Requiere: JDK 11-21 para Daikon, Maven en el proyecto target, tests compilados.
EOF
  exit 2
}

PROJECT="" PKG="" OUT="" EXTRA_CP="" DAIKON_JAR_PATH="${DAIKON_JAR:-}"
TESTS=()
while [ $# -gt 0 ]; do
  case "$1" in
    --project) PROJECT="$2"; shift 2 ;;
    --pkg)     PKG="$2"; shift 2 ;;
    --out)     OUT="$2"; shift 2 ;;
    --cp)      EXTRA_CP="$2"; shift 2 ;;
    --daikon)  DAIKON_JAR_PATH="$2"; shift 2 ;;
    --tests)   shift; while [ $# -gt 0 ] && [[ "$1" != --* ]]; do TESTS+=("$1"); shift; done ;;
    -h|--help) usage ;;
    *) echo "Opción desconocida: $1" >&2; usage ;;
  esac
done

[ -n "$PROJECT" ] && [ -n "$PKG" ] && [ -n "$OUT" ] && [ ${#TESTS[@]} -gt 0 ] || usage

if [ -z "$DAIKON_JAR_PATH" ]; then
  if [ -f "lib/daikon.jar" ]; then DAIKON_JAR_PATH="lib/daikon.jar"
  elif [ -f "$(dirname "$0")/../../lib/daikon.jar" ]; then DAIKON_JAR_PATH="$(cd "$(dirname "$0")/../.." && pwd)/lib/daikon.jar"
  else echo "ERROR: no encuentro daikon.jar (pasá --daikon o DAIKON_JAR)" >&2; exit 1; fi
fi

PROJECT="$(cd "$PROJECT" && pwd)"
OUT="$(mkdir -p "$OUT" && cd "$OUT" && pwd)"
DAIKON_JAR_PATH="$(cd "$(dirname "$DAIKON_JAR_PATH")" && pwd)/$(basename "$DAIKON_JAR_PATH")"

echo "==> Compilando tests en $PROJECT"
(cd "$PROJECT" && mvn -q test-compile)

DEPS_CP=$(cd "$PROJECT" && mvn -q dependency:build-classpath -DincludeScope=test -Dmdep.outputFile=/dev/stdout)
CP="$DAIKON_JAR_PATH:$PROJECT/target/classes:$PROJECT/target/test-classes:$DEPS_CP"
[ -n "$EXTRA_CP" ] && CP="$CP:$EXTRA_CP"

TRACE="$OUT/run.dtrace.gz"
rm -f "$TRACE"

echo "==> Chicory (tests: ${TESTS[*]})"
(cd "$PROJECT" && java -cp "$CP" daikon.Chicory \
  --ppt-select-pattern="$PKG" \
  --output-dir="$OUT" --dtrace-file=run.dtrace.gz \
  org.junit.runner.JUnitCore "${TESTS[@]}") || true

[ -s "$TRACE" ] || { echo "ERROR: no se generó $TRACE" >&2; exit 1; }

echo "==> Daikon"
java -cp "$DAIKON_JAR_PATH" daikon.Daikon \
  --config_option daikon.split.PptSplitter.disable_splitting=true \
  -o "$OUT/run.inv.gz" \
  "$TRACE" > "$OUT/daikon-output.txt"

echo "Listo:"
echo "  $OUT/daikon-output.txt"
echo "  $OUT/run.dtrace.gz"
