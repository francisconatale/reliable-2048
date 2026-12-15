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
