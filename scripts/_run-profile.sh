#!/usr/bin/env bash
set -euo pipefail

PROFILE="${1:?Usage: _run-profile.sh <profile> [--only-tests|--only-mutation]}"
MODE="${2:-all}"
SUFFIX="${PROFILE%-tests}"

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"
REPORT_DIR="$PROJECT_ROOT/test-reports/$PROFILE"
RESOURCES_DIR="$REPORT_DIR/resources"
cd "$PROJECT_ROOT"
mkdir -p "$RESOURCES_DIR"

write_redirect_html() {
    local out_file="$1"
    local title="$2"
    local target="$3"
    cat > "$out_file" <<EOF
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta http-equiv="refresh" content="0; url=${target}">
  <title>${title}</title>
</head>
<body>
  <p>Redirecting to <a href="${target}">${title}</a>...</p>
</body>
</html>
EOF
}

MVN=(mvn)
if [ "$PROFILE" = "evosuite-tests" ] && [[ "$(java -version 2>&1 | head -n 1)" != *'"1.8.'* ]]; then
    JDK8_HOME=$(ls -d /usr/lib/jvm/java-8-* 2>/dev/null | head -n 1 || true)
    if [ -z "$JDK8_HOME" ] || [ ! -x "$JDK8_HOME/bin/java" ]; then
        echo "[ERROR] evosuite-tests requires JDK 8 in /usr/lib/jvm/java-8-*" >&2
        exit 1
    fi
    MVN=(env JAVA_HOME="$JDK8_HOME" PATH="$JDK8_HOME/bin:$PATH" mvn)
fi

if [ "$MODE" != "--only-mutation" ]; then
    echo ">> [$PROFILE] Running tests + JaCoCo..."
    rm -rf target/surefire-reports "target/site/jacoco-${SUFFIX}"
    "${MVN[@]}" test jacoco:report -P "$PROFILE" 2>&1 | tee "$RESOURCES_DIR/tests-execution.log"

    if [ -d "target/surefire-reports" ]; then
        rm -rf "$RESOURCES_DIR/surefire-reports"
        cp -r target/surefire-reports "$RESOURCES_DIR/surefire-reports"
    fi
    if [ -d "target/site/jacoco-${SUFFIX}" ]; then
        rm -rf "$RESOURCES_DIR/jacoco"
        cp -r "target/site/jacoco-${SUFFIX}" "$RESOURCES_DIR/jacoco"
        write_redirect_html "$REPORT_DIR/jacoco.html" "JaCoCo Report - $PROFILE" "resources/jacoco/index.html"
    fi
fi

if [ "$MODE" != "--only-tests" ]; then
    echo ">> [$PROFILE] Running PITest mutation coverage..."
    rm -rf "target/pit-reports-${SUFFIX}"
    "${MVN[@]}" pitest:mutationCoverage -P "$PROFILE" 2>&1 | tee "$RESOURCES_DIR/mutation-execution.log"

    if [ -d "target/pit-reports-${SUFFIX}" ]; then
        rm -rf "$RESOURCES_DIR/pit-reports"
        cp -r "target/pit-reports-${SUFFIX}" "$RESOURCES_DIR/pit-reports"
        write_redirect_html "$REPORT_DIR/pit.html" "PITest Report - $PROFILE" "resources/pit-reports/index.html"
    fi
fi

echo ">> [$PROFILE] Done. Reports in test-reports/$PROFILE/"
