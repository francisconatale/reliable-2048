# 02 — Extraer código y dependencias (`CodeParser`)

`CodeParser` ubica el código fuente de un método Java objetivo y recorre sus llamadas internas dentro del proyecto hasta una profundidad máxima (`DEFAULT_MAX_DEPTH = 2`) usando `JavaParser` y `JavaSymbolSolver`.

## Qué entra y qué sale

| Aspecto | Detalle |
|---------|---------|
| **Entrada** | `className` (ej. `ar.edu.unrc.game2048.Board`) y `methodName` (ej. `repOK`) |
| **Salida** | `Map<String, String>` ordenado (`LinkedHashMap`) de `firmaCalificada -> códigoFuenteSinComentarios` |
| **Clase principal** | `ar.oasis.context.CodeParser` |
| **Configuración** | `sourceRoot` (`Path`), `maxDepth` (`int`), `JavaParser` con `JavaSymbolSolver` |

## Cómo funciona

1. **Indexación inicial (`loadSourceUnits`):** en el primer `buildContext(...)`, recorre recursivamente `sourceRoot` buscando archivos `.java` y los parsea a `CompilationUnit` (se cachean en memoria para no re-parsear en cada método).
2. **Búsqueda del método objetivo (`findMethod`):** localiza la clase por nombre completo o simple y busca la primera `MethodDeclaration` con ese `methodName`.
   - Si no encuentra la clase o el método (por ejemplo, constructores o métodos sintéticos), lanza `IllegalArgumentException`.
3. **Recorrido BFS acotado (`collectMethodAndDependencies`):**
   - Parte del método objetivo en profundidad `0`.
   - Limpia comentarios del AST (`stripComments`) para ahorrar tokens en el prompt.
   - Si `depth < maxDepth`, busca todas las expresiones `MethodCallExpr` dentro del método, las resuelve con `JavaSymbolSolver` y encola únicamente las declaraciones que pertenecen al proyecto (`JavaParserMethodDeclaration`), evitando duplicados con un conjunto `visited`.
   - Las librerías externas y la JDK quedan fuera automáticamente porque no resuelven a `JavaParserMethodDeclaration`.

## Por qué se acota la profundidad

Enviar todo el repositorio al LLM introduce ruido y consume tokens innecesarios. Con `maxDepth = 2` (configurable por el tercer argumento de `ar.oasis.context.Main`), el LLM recibe el método bajo análisis, los helpers que llama directamente y las dependencias de segundo nivel.

## Siguiente etapa

[03 - Armar los contextos y generar `prompts-dump/` (`PromptGenerator` y `context.Main`)](03-prompt-generator.md)
