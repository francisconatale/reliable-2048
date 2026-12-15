# OASIs — Comandos rápidos

## Regenerar `prompts-dump/` desde Daikon

```bash
cd assignments/assignment-5/oasis
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.context.Main \
  "-Dexec.args=../../../src/main/java ../../assignment-4/daikon-invariants/all-splitting/daikon-output.txt"
```

Con profundidad personalizada (opcional, por defecto `2`):

```bash
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.context.Main \
  "-Dexec.args=../../../src/main/java ../../assignment-4/daikon-invariants/all-splitting/daikon-output.txt 3"
```

## Evaluar un método puntual con OpenRouter

```bash
export OPENROUTER_API_KEY="tu-api-key"
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.evaluation.Main \
  "-Dexec.args=prompts-dump/Board/repOK.txt"
```

Con un modelo específico (opcional):

```bash
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.evaluation.Main \
  "-Dexec.args=prompts-dump/Board/repOK.txt google/gemini-2.5-flash-lite"
```
