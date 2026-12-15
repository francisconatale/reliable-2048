# OASIs (`oasis/`)

Módulo Java 8 que conecta la salida de invariantes de Daikon con un LLM (vía OpenRouter) para detectar **Falsos Positivos (FP)** y **Falsos Negativos (FN)**, entregando únicamente el código del método objetivo y sus dependencias internas.

## Flujo y arquitectura

El pipeline se divide en dos etapas: generación de prompts (`ar.oasis.context`) y evaluación con LLM (`ar.oasis.evaluation`).

```text
Daikon (.txt)
   │
   ▼
InvariantParser ──► PromptGenerator ──► context.Main ──► prompts-dump/<Clase>/<metodo>.txt
                         ▲                                         │
                         │                                         ▼
                     CodeParser                             evaluation.Main ──► OpenRouterClient ──► LLM
             (JavaParser + SymbolSolver)
```

| Paquete | Clase | Responsabilidad |
|---------|-------|-----------------|
| `ar.oasis.context` | `InvariantParser` | Parsea bloques de Daikon (`:::OBJECT`, `:::ENTER`, `:::EXIT`, `:::EXIT<línea>`) en `ProgramPointInvariants` |
| `ar.oasis.context` | `CodeParser` | Extrae el código fuente del método objetivo y sus dependencias internas hasta `DEFAULT_MAX_DEPTH = 2` |
| `ar.oasis.context` | `MethodContext` | Agrupa clase, método, invariantes (`object`, `pre`, `post`) y mapa de código fuente |
| `ar.oasis.context` | `PromptGenerator` | Agrupa los puntos de programa por método, adjunta el contexto de código y formatea el prompt usando una plantilla |
| `ar.oasis.context` | `Main` | Entrypoint CLI: carga `/prompts/user-prompt.txt` y escribe `prompts-dump/<Clase>/<metodo>.txt` |
| `ar.oasis.evaluation` | `OpenRouterClient` | Cliente HTTP Java 8 contra OpenRouter (`/chat/completions`) |
| `ar.oasis.evaluation` | `Main` | Entrypoint CLI: carga `/prompts/system-prompt.txt`, lee un prompt generado y muestra el veredicto |

## Documentación por etapa

1. [01 - Parsear la salida de Daikon (`InvariantParser`)](docs/01-invariant-parser.md)
2. [02 - Extraer código y dependencias (`CodeParser`)](docs/02-code-parser.md)
3. [03 - Armar los contextos y generar `prompts-dump/` (`PromptGenerator` y `context.Main`)](docs/03-prompt-generator.md)

## Uso rápido

### 1. Generar la carpeta `prompts-dump/`

```bash
cd assignments/assignment-5/oasis
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.context.Main \
  "-Dexec.args=../../../src/main/java ../../assignment-4/daikon-invariants/all-splitting/daikon-output.txt"
```

Argumentos de `ar.oasis.context.Main`:
`<sourceRoot> <daikonOutputFile> [maxDepth]` (por defecto `maxDepth = 2`).

### 2. Evaluar un método con el LLM

```bash
export OPENROUTER_API_KEY="tu-api-key"
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.evaluation.Main \
  "-Dexec.args=prompts-dump/Board/repOK.txt"
```

Argumentos de `ar.oasis.evaluation.Main`:
`<promptFile.txt> [model]`.

### Cambiar el modelo de OpenRouter

- **Por variable de entorno:**
  ```bash
  export OASIS_MODEL="google/gemini-2.5-flash-lite"
  ```
- **Por argumento CLI:**
  ```bash
  mvn -q compile exec:java -Dexec.mainClass=ar.oasis.evaluation.Main \
    "-Dexec.args=prompts-dump/Board/repOK.txt google/gemini-2.5-flash-lite"
  ```
- Si no se especifica ninguno, `OpenRouterClient` usa `openrouter/free`.
