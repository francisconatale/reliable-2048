# Oasis — uso como herramienta

Oasis toma la **salida textual de Daikon** + el **código fuente Java** de un proyecto y genera un prompt por método para evaluar invariantes (FP/FN/OK) con un LLM.

## Orden (todo en un solo lugar)

Estructura recomendada (todo dentro de `oasis/`):

```text
assignments/assignment-5/oasis/
├── target/oasis.jar                 # herramienta
├── run-daikon.sh                    # flujo Daikon genérico (plantilla)
└── runs/
    └── <proyecto>/                  # una carpeta por proyecto/suite
        ├── daikon/
        │   ├── run.dtrace.gz
        │   ├── run.inv.gz
        │   └── daikon-output.txt    <- input para Oasis
        └── prompts/                 <- output de Oasis
            └── <Clase>/<metodo>.txt
```

## Flujo

### 0) Build (una vez)

```bash
cd assignments/assignment-5/oasis
mvn -q -DskipTests package
# -> target/oasis.jar
```

### 1) Daikon (proyecto target) → `daikon-output.txt`

Con el script genérico (JUnit 4 + Maven):

```bash
./assignments/assignment-5/oasis/run-daikon.sh \
  --project /ruta/proyecto \
  --pkg '^com\.mi\.paquete\.' \
  --out assignments/assignment-5/oasis/runs/mi-proyecto/daikon \
  --tests com.mi.paquete.MiTest
```

O manualmente:

```bash
# compilar target
(cd /ruta/proyecto && mvn -q test-compile)

# Chicory (JDK 11-21, daikon.jar)
java -cp "lib/daikon.jar:target/classes:target/test-classes:<deps>" daikon.Chicory \
  --ppt-select-pattern='^com\.mi\.paquete\.' \
  --output-dir=assignments/assignment-5/oasis/runs/mi-proyecto/daikon \
  --dtrace-file=run.dtrace.gz \
  org.junit.runner.JUnitCore com.mi.paquete.MiTest

# Daikon -> texto
java -cp lib/daikon.jar daikon.Daikon \
  --config_option daikon.split.PptSplitter.disable_splitting=true \
  -o assignments/assignment-5/oasis/runs/mi-proyecto/daikon/run.inv.gz \
  assignments/assignment-5/oasis/runs/mi-proyecto/daikon/run.dtrace.gz \
  > assignments/assignment-5/oasis/runs/mi-proyecto/daikon/daikon-output.txt
```

### 2) Oasis generate → prompts

```bash
java -jar assignments/assignment-5/oasis/target/oasis.jar generate \
  /ruta/proyecto/src/main/java \
  assignments/assignment-5/oasis/runs/mi-proyecto/daikon/daikon-output.txt \
  --out assignments/assignment-5/oasis/runs/mi-proyecto/prompts
```

### 3) (Opcional) evaluar un prompt

```bash
export OPENROUTER_API_KEY="..."
java -jar assignments/assignment-5/oasis/target/oasis.jar eval \
  assignments/assignment-5/oasis/runs/mi-proyecto/prompts/MiClase/miMetodo.txt \
  --model google/gemini-2.5-flash-lite
```

## Referencia

```bash
java -jar oasis.jar generate <sourceRoot> <daikonOutputFile> [--depth N] [--out DIR]
java -jar oasis.jar eval <promptFile.txt> [--model MODEL]
```

- `sourceRoot`: raíz de `.java` del proyecto target.
- `daikonOutputFile`: salida textual de Daikon.
- `--depth N`: profundidad de dependencias (default 2).
- `--out DIR`: salida (recomendado: `oasis/runs/<proyecto>/prompts`).
- `OPENROUTER_API_KEY` / `OASIS_MODEL` / `--model` para `eval`.

Notas: solo Java; consume texto de Daikon (`:::ENTER/EXIT/OBJECT`), no `.dtrace`. Si hay sobrecarga ambigua, marcar con `// @oasis-include`. El script `run-daikon.sh` es plantilla (JUnit4+Maven); ajustarlo si el proyecto usa otro runner/build.
