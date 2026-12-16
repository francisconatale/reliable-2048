# Comandos útiles

## Generar prompts (este repo)

```bash
cd assignments/assignment-5/oasis
./oasis generate ../../../src/main/java ../../assignment-4/daikon-invariants/all-splitting/daikon-output.txt --out prompts-dump
```

## Generar prompts (otro programa Java)

```bash
/path/a/oasis/oasis generate /ruta/proyecto/src/main/java /ruta/daikon-output.txt --depth 2 --out /ruta/salida/prompts
```

## Evaluar un prompt

```bash
cd assignments/assignment-5/oasis
export OPENROUTER_API_KEY="..."
./oasis eval prompts-dump/Board/repOK.txt
```

## Atajo compatible

```bash
./oasis.sh Board repOK [modelo]
```
