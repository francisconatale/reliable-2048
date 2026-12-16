# Daikon & OASIS Workflow

End-to-end pipeline to generate tests, infer invariants with Chicory + Daikon, and evaluate them for False Positives / False Negatives with OASIS.

## Prerequisites

- `lib/daikon.jar` and `lib/ChicoryPremain.jar`
- `lib/oasis.jar`
- `lib/junit-platform-console-standalone-1.9.2.jar` (for `manual-tests` / JUnit 5)
- `OPENROUTER_API_KEY` environment variable (only required for `oasis eval`)

## Step-by-step Flow

All commands below assume you are in `scripts/`.

### 1. Generate Tests (optional if already generated)

- **Randoop** (uses classes in `scripts/test-classes.txt`):
  ```bash
  ./generate-randoop-tests.sh
  ```
- **EvoSuite** (requires JDK 8):
  ```bash
  ./generate-evosuite-tests.sh
  ```

### 2. Generate Trace (Chicory) + Invariants (Daikon)

Run `run-daikon.sh <profile> [class-regex]`:

- **Single class (recommended for readable output)**:
  ```bash
  ./run-daikon.sh randoop-tests '^ar\.edu\.unrc\.game2048\.model\.Board$'
  ```
- **All production classes (`model`, `controller`, `view`, `MainCLI`)**:
  ```bash
  ./run-daikon.sh randoop-tests
  ```

Supported profiles: `manual-tests`, `randoop-tests`, `evosuite-tests`.

Outputs in `../test-reports/<profile>/daikon/`:
- `daikon.dtrace.gz` (Chicory execution trace)
- `invariants.inv.gz` (Daikon binary invariants)
- `invariants.txt` (human-readable invariants)

### 3. Generate OASIS Prompts

```bash
java -jar ../lib/oasis.jar generate \
  ../src/main/java \
  ../test-reports/randoop-tests/daikon/invariants.txt \
  --out ../test-reports/randoop-tests/daikon/oasis-prompts
```

This creates one prompt `.txt` per method under `oasis-prompts/<ClassName>/`.

### 4. Evaluate with OASIS (`eval`)

```bash
export OPENROUTER_API_KEY="sk-or-..."
java -jar ../lib/oasis.jar eval \
  ../test-reports/randoop-tests/daikon/oasis-prompts/Board/setCell.txt
```

Optional: set `OASIS_MODEL` (defaults to `openrouter/free`) or pass `--model <model>`.
