# InvariantParser: extracción de pre y postcondiciones globales de Daikon

`InvariantParser` lee la salida de texto de Daikon y extrae únicamente los puntos globales de cada método (`ENTER` y `EXIT`), descartando invariantes de caminos particulares (`EXIT<línea>`) y bloques de clase/objeto, para alimentar a `ContextBuilder` y `OASIs`.

## Camino rápido

1. Recibe la ruta al archivo de salida de Daikon (por ejemplo, `assignments/assignment-4/daikon-invariants/all-splitting/daikon-output.txt`).
2. Separa los bloques por el delimitador `===...===` y parsea el encabezado `<clase>.<método>(...):::PUNTO`.
3. Filtra con `isGlobalMethodPoint()` para quedarse solo con `ENTER` (precondiciones) y `EXIT` (postcondiciones globales).

## Decisiones clave

| Aspecto | Decisión |
|---------|----------|
| Alcance | Solo puntos globales (`ENTER` y `EXIT` sin número de línea) |
| Descarte | Se omiten `EXIT<línea>` (caminos individuales), `CLASS` y `OBJECT` |
| Compatibilidad | Soporta salidas con y sin splitting (`==>` / `<==>`) |
| Ubicación | [InvariantParser.java](file:///home/francisco/reliable-2048/assignments/assignment-5/oasis/src/main/java/ar/oasis/InvariantParser.java) |

## Ejemplo

```bash
cd assignments/assignment-5/oasis
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.InvariantParser -Dexec.args=../../assignment-4/daikon-invariants/all-splitting/daikon-output.txt
```

Sobre `assignments/assignment-4/daikon-invariants/all-splitting/daikon-output.txt`, reduce **83** secciones totales a **57** puntos globales de método.

## Próximo paso

Conectar `InvariantParser` con `ContextBuilder` para asociar cada par `(clase, método, pre/post)` con su código y dependencias.
