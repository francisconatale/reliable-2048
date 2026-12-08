# ContextBuilder: extracción automática de contexto para OASIs-Lite

`ContextBuilder` resuelve automáticamente el código de un método Java y sus dependencias internas del proyecto (hasta 2 niveles de llamadas) usando `JavaParser` + `JavaSymbolSolver`, para entregar al LLM solo el contexto necesario

## Camino rápido

1. Recibe `<sourceRoot>`, `<className>` y `<methodName>` (por ejemplo, `ar.edu.unrc.game2048.Board` y `repOK`).
2. Parsea los `.java` del proyecto y ubica la implementación del método objetivo.
3. Recorre sus llamadas (`MethodCallExpr`), resuelve a qué métodos del proyecto apuntan y extrae sus cuerpos recursivamente hasta profundidad `2`, evitando ciclos.

## Decisiones clave

| Aspecto | Decisión |
|---------|----------|
| Resolución de símbolos | `JavaParserTypeSolver` + `ReflectionTypeSolver` (sin indexadores externos) |
| Límite de profundidad | `DEFAULT_MAX_DEPTH = 2` para no saturar la ventana del LLM |
| Control de ciclos | `Set<String>` con la firma calificada de cada método visitado |
| Llamadas externas | Se ignoran llamadas de JDK o librerías fuera de `sourceRoot` |
| Ubicación | Módulo aislado en `context-builder/` |

## Próximo paso

Conectar la salida de `ContextBuilder.java` con el **Invariant Parser** de Daikon y `OASIs-Lite`.

## Ejemplo

```bash
cd context-builder
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.ContextBuilder "-Dexec.args=../src/main/java ar.edu.unrc.game2048.Board repOK"
```

Salida resumida (método objetivo + dependencias resueltas):

```text
// === ar.edu.unrc.game2048.Board.repOK() ===
// === ar.edu.unrc.game2048.Score.getScore() ===
// === ar.edu.unrc.game2048.Cell.repOK() ===
// === ar.edu.unrc.game2048.Cell.isEmpty() ===
```
