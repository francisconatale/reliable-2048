# OASIs — Comandos rápidos

## Evaluar un método puntual

```bash
cd assignments/assignment-5/oasis
./oasis.sh Board repOK
```

Con un modelo específico (opcional):

```bash
./oasis.sh Board repOK google/gemini-2.5-flash-lite
```

Listar clases y métodos disponibles:

```bash
./oasis.sh
```

## Regenerar `prompts-dump/` desde Daikon

```bash
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.OasisContextPipeline \
  "-Dexec.args=../../../src/main/java ../../assignment-4/daikon-invariants/all-splitting/daikon-output.txt"
```
