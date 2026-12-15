# 01 — Parsear la salida de Daikon (`InvariantParser`)

`InvariantParser` transforma el archivo de texto plano generado por Daikon en una lista estructurada de bloques `ProgramPointInvariants`, donde cada bloque representa un punto de programa (`OBJECT`, `ENTER`, `EXIT` o `EXIT<línea>`) con sus invariantes asociados.

## Qué entra y qué sale

| Aspecto | Detalle |
|---------|---------|
| **Entrada** | Ruta (`Path`) a un archivo `.txt` de salida de Daikon |
| **Salida** | `List<ProgramPointInvariants>` con todos los puntos de programa del archivo (todas las clases y métodos) |
| **Clase principal** | `ar.oasis.context.InvariantParser` |

## Cómo funciona

1. **Detección de bloques:** recorre el archivo línea por línea buscando el separador estándar de Daikon (`===========================================================================`).
2. **Parseo de encabezados:** la línea inmediatamente posterior al separador se valida contra `HEADER_PATTERN` para extraer:
   - `className` (ej. `ar.edu.unrc.game2048.Board`)
   - `methodName` (opcional; ausente en puntos `:::OBJECT`)
   - `programPoint` (ej. `OBJECT`, `ENTER`, `EXIT`, `EXIT123`)
3. **Recolección de invariantes:** las líneas no vacías hasta el siguiente separador se acumulan como `invariants` del bloque actual. Si un bloque no tiene clase o no tiene invariantes, se descarta.

## Clasificación de puntos (`ProgramPointInvariants`)

`ProgramPointInvariants` expone predicados para que el consumidor filtre sin acoplarse al formato de texto de Daikon:

| Método | Qué detecta | Uso en el pipeline |
|--------|-------------|--------------------|
| `isObjectInvariant()` | `!isMethodPoint() && "OBJECT".equals(programPoint)` | Invariantes de clase (`{{OBJECT_INVARIANTS}}`) |
| `isEnter()` | `"ENTER".equals(programPoint)` | Precondiciones (`{{PRE_INVARIANTS}}`) |
| `isExit()` | `"EXIT".equals(programPoint)` | Postcondiciones (`{{POST_INVARIANTS}}`) |
| `isGlobalMethodPoint()` | `isMethodPoint() && (isEnter() || isExit())` | Filtra puntos globales de método; descarta salidas por línea (`EXIT123`) |

## Ejecución aislada (opcional)

`InvariantParser` incluye su propio `main` para inspeccionar qué puntos globales extrae de un archivo de Daikon:

```bash
cd assignments/assignment-5/oasis
mvn -q compile exec:java -Dexec.mainClass=ar.oasis.context.InvariantParser \
  "-Dexec.args=../../assignment-4/daikon-invariants/all-splitting/daikon-output.txt"
```

## Siguiente etapa

[02 - Extraer código y dependencias (`CodeParser`)](02-code-parser.md)
