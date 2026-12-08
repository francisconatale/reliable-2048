# OASIs (`oasis/`)

Módulo Java 8 que conecta la salida de Daikon con un LLM para detectar **Falsos Positivos (FP)** y **Falsos Negativos (FN)** en invariantes, entregando solo el código del método objetivo y sus dependencias internas (hasta 2 niveles).

## Arquitectura y estructura

```text
Daikon -> InvariantParser -> OasisContextPipeline -> OasisRunner -> LLM
                                    |
                             ContextBuilder
                       (JavaParser + SymbolSolver)
```

| Paquete | Clases | Responsabilidad |
|---------|--------|-----------------|
| `ar.oasis.parser` | `InvariantParser` | Parsea `ENTER` y `EXIT` globales de Daikon (descarta `EXIT<línea>`, `CLASS`, `OBJECT`) |
| `ar.oasis.context` | `ContextBuilder` | Resuelve método objetivo + dependencias internas hasta `DEFAULT_MAX_DEPTH = 2` |
| `ar.oasis` | `OasisContextPipeline` | Une invariantes (`PRE`/`POST`) con el contexto de código y genera `prompts-dump/` |
| `ar.oasis.llm` | `LlmClient`, `OpenAiCompatLlmClient` | Interfaz de cliente LLM + implementación HTTP OpenAI-compatible (OpenRouter / NVIDIA) |
| `ar.oasis.llm.payload` | `PayloadStrategy`, `JsonModePayloadStrategy`, `PlainChatPayloadStrategy` | Armado del payload JSON según soporte de parámetros del modelo |
| `ar.oasis` | `OasisRunner` | Envía un prompt de `prompts-dump/` al LLM y pide `{ verdict, reason, counterexample }` |

## Uso rápido

1. **Generar los bundles (`PRE`, `POST` + código) por método:**
   ```bash
   cd assignments/assignment-5/oasis
   mvn -q compile exec:java -Dexec.mainClass=ar.oasis.OasisContextPipeline \
     "-Dexec.args=../../../src/main/java ../../assignment-4/daikon-invariants/all-splitting/daikon-output.txt"
   ```
2. **Evaluar un método con el LLM:**
   ```bash
   export OPENROUTER_API_KEY=...
   mvn -q exec:java -Dexec.mainClass=ar.oasis.OasisRunner \
     "-Dexec.args=prompts-dump/Board/repOK.txt openrouter"
   ```

## Cómo agregar un nuevo modelo o proveedor

- **Cambiar solo el modelo (mismo proveedor OpenRouter/NVIDIA):**
  Pasalo por variable de entorno `OASIS_MODEL` o como tercer argumento de `OasisRunner`:
  ```bash
  export OASIS_MODEL="deepseek/deepseek-chat"
  ```
- **Modelo que no soporta `response_format`:**
  Usá `PlainChatPayloadStrategy` al instanciar `OpenAiCompatLlmClient`:
  ```java
  LlmClient client = new OpenAiCompatLlmClient(provider, model, new PlainChatPayloadStrategy());
  ```
- **Nuevo formato de payload / parámetros propios de un modelo:**
  1. Creá una clase en `ar.oasis.llm.payload` que implemente `PayloadStrategy`.
  2. Pasala al constructor de `OpenAiCompatLlmClient`.
- **Nuevo proveedor (no OpenAI-compatible) o cliente offline/mock:**
  Implementá la interfaz `LlmClient` (`chat(systemPrompt, userPrompt)`) en `ar.oasis.llm`.
