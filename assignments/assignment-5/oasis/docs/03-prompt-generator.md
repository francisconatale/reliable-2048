# 03 — Armar los contextos y generar `prompts-dump/` (`PromptGenerator` y `context.Main`)

Esta etapa une los invariantes parseados por `InvariantParser` con el código extraído por `CodeParser`, rellena la plantilla de prompt y escribe en disco un archivo `.txt` por cada método en `prompts-dump/<Clase>/<metodo>.txt`.

## Responsabilidades separadas

| Componente | Rol |
|------------|-----|
| `ar.oasis.context.Main` | Entrypoint CLI: parsea argumentos, configura `JavaParser` + `JavaSymbolSolver`, carga `/prompts/user-prompt.txt` en memoria, invoca a `PromptGenerator` y escribe `prompts-dump/` |
| `ar.oasis.context.PromptGenerator` | Orquesta el armado de `MethodContext` (`buildContexts`) y formatea cada contexto contra el `template` inyectado (`formatPrompt`) |
| `ar.oasis.context.MethodContext` | Contenedor de datos por método (`className`, `methodName`, `objectInvariants`, `preInvariants`, `postInvariants`, `codeContext`) |

## Cómo se construyen los prompts

1. **Carga única de la plantilla (`Main.loadUserPromptTemplate`):** `Main` lee `/prompts/user-prompt.txt` desde el classpath una sola vez y pasa el `String` inmutable al constructor de `PromptGenerator`.
2. **Parseo y agrupación (`PromptGenerator.buildContexts`):**
   - Llama a `invariantParser.parse(daikonOutputFile)` para obtener `allProgramPoints` (todos los puntos de todas las clases y métodos del archivo).
   - `extractObjectInvariantsByClass` extrae los invariantes `:::OBJECT` indexados por clase.
   - `groupInvariantsByMethod` filtra solo puntos globales (`isGlobalMethodPoint()`), crea un `MethodContext` por cada `clase.metodo`, le copia los invariantes de objeto de su clase y separa `ENTER` (`preInvariants`) de `EXIT` (`postInvariants`).
   - `attachCodeContext` llama a `codeParser.buildContext(className, methodName)` por cada contexto; si el método no corresponde a una `MethodDeclaration` (ej. constructores o sintéticos), captura `IllegalArgumentException` y deja el código vacío.
3. **Formateo (`PromptGenerator.formatPrompt`):** reemplaza los placeholders sobre el `template` inmutable en memoria (sin volver a leer disco y sin mutar la plantilla original):
   - `{{METHOD_SIGNATURE}}`
   - `{{JAVA_SOURCE_CODE}}`
   - `{{OBJECT_INVARIANTS}}`
   - `{{PRE_INVARIANTS}}`
   - `{{POST_INVARIANTS}}`
   - `{{TEST_RESULTS}}`, `{{MUTATION_RESULTS}}`, `{{METHOD_SPECIFICATION}}` (actualmente `(not available)`)
4. **Escritura en disco (`Main.writePromptsToDisk`):** omite los contextos cuyo `codeContext` esté vacío y escribe el resto en `prompts-dump/<SimpleClassName>/<methodName>.txt`.

## Ejecución

```bash
cd assignments/assignment-5/oasis
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.context.Main \
  "-Dexec.args=../../../src/main/java ../../assignment-4/daikon-invariants/all-splitting/daikon-output.txt"
```
