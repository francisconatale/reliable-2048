# OASIs (`oasis/`)

Módulo Java 8 que conecta la salida de invariantes de Daikon con un LLM (vía OpenRouter) para detectar **Falsos Positivos (FP)** y **Falsos Negativos (FN)**, entregando únicamente el código del método objetivo y sus dependencias internas.

## Flujo y arquitectura

El pipeline se divide en dos etapas: generación de prompts (`ar.oasis.context`) y evaluación con LLM (`ar.oasis.evaluation`).

```text
Daikon (.txt)
   │
   ▼
InvariantParser ──► PromptGenerator ──► oasis generate ──► prompts-dump/<Clase>/<metodo>.txt
                         ▲                                         │
                         │                                         ▼
                     CodeParser                               oasis eval ──► OpenRouterClient ──► LLM
             (JavaParser + SymbolSolver)
```

| Paquete | Clase | Responsabilidad |
|---------|-------|-----------------|
| `ar.oasis.context` | `InvariantParser` | Parsea bloques de Daikon (`:::OBJECT`, `:::ENTER`, `:::EXIT`, `:::EXIT<línea>`) en `ProgramPointInvariants` |
| `ar.oasis.context` | `CodeParser` | Extrae el código fuente del método objetivo y sus dependencias internas hasta `DEFAULT_MAX_DEPTH = 2` |
| `ar.oasis.context` | `MethodContext` | Agrupa clase, método, invariantes (`object`, `pre`, `post`) y mapa de código fuente |
| `ar.oasis.context` | `PromptGenerator` | Agrupa los puntos de programa por método, adjunta el contexto de código y formatea el prompt usando una plantilla |
| `ar.oasis` | `Main` | CLI unificada: `generate` / `eval` |
| `ar.oasis.context` | `Main` | Genera `prompts-dump/<Clase>/<metodo>.txt` (o el dir indicado por `--out`) |
| `ar.oasis.evaluation` | `OpenRouterClient` | Cliente HTTP Java 8 contra OpenRouter (`/chat/completions`) |
| `ar.oasis.evaluation` | `Main` | Evalúa un prompt generado y muestra el veredicto |

## Documentación por etapa

1. [01 - Parsear la salida de Daikon (`InvariantParser`)](docs/01-invariant-parser.md)
2. [02 - Extraer código y dependencias (`CodeParser`)](docs/02-code-parser.md)
3. [03 - Armar los contextos y generar `prompts-dump/` (`PromptGenerator` y `context.Main`)](docs/03-prompt-generator.md)

## Uso como herramienta (cualquier programa Java)

El CLI recibe rutas, así que podés apuntarlo a otro proyecto sin modificar Oasis.

### 0. Construir / ejecutar

```bash
cd assignments/assignment-5/oasis
./oasis --help          # construye target/oasis.jar en la primera corrida
```

También podés usar el jar directo: `java -jar target/oasis.jar ...`

### 1. Generar prompts (Daikon + source -> prompts)

```bash
./oasis generate <sourceRoot> <daikonOutputFile> [--depth N] [--out DIR]
```

Ejemplo (este repo):

```bash
./oasis generate ../../../src/main/java ../../assignment-4/daikon-invariants/all-splitting/daikon-output.txt --out prompts-dump
```

Ejemplo (otro proyecto):

```bash
./oasis generate /ruta/otro-proyecto/src/main/java /ruta/daikon-output.txt --depth 2 --out /ruta/salida/prompts
```

Argumentos:
- `sourceRoot`: raíz de fuentes Java del programa target.
- `daikonOutputFile`: salida textual de Daikon (`.txt`).
- `--depth N` / `-d N`: profundidad de dependencias (default: `2`).
- `--out DIR` / `-o DIR`: directorio de salida (default: `prompts-dump`).

### 2. Evaluar un prompt con el LLM

```bash
export OPENROUTER_API_KEY="tu-api-key"
./oasis eval prompts-dump/Board/repOK.txt
```

Opcionalmente con modelo:

```bash
./oasis eval prompts-dump/Board/repOK.txt --model google/gemini-2.5-flash-lite
# o
OASIS_MODEL=google/gemini-2.5-flash-lite ./oasis eval prompts-dump/Board/repOK.txt
```

Atajo compatible (solo este repo/layout de `prompts-dump/`):

```bash
./oasis.sh Board repOK [modelo]
```
