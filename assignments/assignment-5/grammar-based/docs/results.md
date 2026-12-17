# Cómo leer los resultados

El reporte lo arma `ExecutionReporter` ([reporter.py](reporter.py)) y tiene dos partes: un resumen general arriba y, si algo salió mal, el detalle de cada corrida que no pasó.

## 1. Resumen

```text
=== Execution Summary ===
Total runs: 100
Pass:       95
Fail:       3
Unresolved: 2
```

- **Total runs**: cuántas corridas se ejecutaron en total.
- **Pass**: el programa terminó bien con ese input.
- **Fail**: el programa falló (por ejemplo, salió con un código de error distinto de cero o tiró una excepción).
- **Unresolved**: no se pudo determinar si pasó o falló (por ejemplo, un timeout o un error inesperado al ejecutar).

Si `Fail` y `Unresolved` dan `0`, el reporte termina acá.

## 2. Detalle de errores

Solo aparece cuando hay al menos una corrida en `fail` o `unresolved`. Muestra cada caso uno por uno:

```text
--- Run #12 [FAIL] ---
Size: 4
Board: 0,2,0,4,...
Exit code: 1
Error: ...
Stderr:
...
Stdout:
...
```

Qué mirar en cada campo:

- **`Run #<index> [<STATUS>]`**: el número de corrida y si fue `FAIL` o `UNRESOLVED`.
- **`Size` y `Board`**: el input exacto que se generó para esa corrida. Con esto podés reproducir el fallo a mano.
- **`Exit code`**: el código de salida del proceso (si llegó a devolver uno).
- **`Error`**: mensaje de error capturado por el runner (si hubo).
- **`Stderr` / `Stdout`**: lo que imprimió el programa antes de cortar (solo se muestran si no están vacíos).

## 3. Fase de juego (play)

Cuando el tablero generado es aceptado (`PASS`), `main.py` lo juega con movimientos
aleatorios (`A/S/W/D` + `q`) generados por el `RandomFuzzer` del assignment 3
(`assignments/assignment-3/scripts/fuzzer.py`, cargado desde `player.py`).
El resultado queda en `play_status` y el reporte agrega:

```text
=== Play Summary (valid boards played with the fuzzer) ===
Games played: 7
Pass:         7
Fail:         0
Unresolved:   0
```

Una partida es `FAIL` si el exit code es distinto de 0 o hay algo en stderr (se ignoran
los banners `Picked up ...` de la JVM); `UNRESOLVED` si hay timeout. Los fallos aparecen
en el detalle como `[PLAY FAIL]` con el tablero y la secuencia de movimientos.

```bash
python main.py 50 10               # n iteraciones, timeout
python main.py 50 --no-play        # sin fase de juego
python main.py 50 --ea --min-moves 20 --max-moves 200   # JVM con -ea
```

## 4. Opciones para dirigir la búsqueda

```bash
python main.py 500 --ea --max-size 6 --max-mutations 1 --min-moves 100 --max-moves 400
```

| Opción | Efecto |
|---|---|
| `--min-size` / `--max-size` | Rango del lado del tablero (default 1 a 50). Tableros chicos llegan a game over. |
| `--max-mutations` | Máximo de mutaciones por tablero (default 3). Con `0` todos los tableros son válidos. |
| `--show-rejections` | Lista en el log los tableros rechazados por el parser. |

El reporte separa los `Fail` en **rechazos esperados** (`IllegalArgumentException` lanzada por
`BoardParser`/`Cell` ante un tablero inválido) y **fallos inesperados** (cualquier otra excepción
o exit code distinto de 0). El log detallado solo muestra los inesperados y los fallos de juego.
