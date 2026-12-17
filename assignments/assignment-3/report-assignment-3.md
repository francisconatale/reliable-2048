# Reporte de Análisis de Cobertura y Generación Automática de Pruebas

## 1. Introducción

Este reporte evalúa cuatro enfoques de prueba sobre `game2048`: pruebas manuales (Assignment 1), **Randoop** (Assignment 2), **EvoSuite** (Assignment 3) y un **fuzzer** sobre la interfaz CLI (Assignment 3). Se analizan cobertura, mutación, calidad de los tests y bugs encontrados.

## 2. Herramientas y metodología

| Herramienta | Propósito |
| :--- | :--- |
| **JaCoCo** | Cobertura de instrucciones, ramas y líneas |
| **PITest** | Cobertura de mutación y fuerza de las pruebas |
| **Randoop** | Generación aleatoria dirigida por feedback sobre `Cell` y `Board` |
| **EvoSuite** | Búsqueda evolutiva (algoritmos genéticos) sobre `Cell` y `Board` |
| **fuzzer.py** | Fuzzing de caja negra sobre `MainCLI`, basado en *The Fuzzing Book* |

Cada suite se midió por separado mediante perfiles de Maven (`manual-tests`, `randoop-tests`, `evosuite-tests`) con archivos de datos independientes. Para obtener mediciones válidas, se aisló `jacoco.exec` por perfil y se configuró `separateClassLoader = false` en el scaffolding de EvoSuite (evitando que JaCoCo/PITest midieran 0% por diferencia de classloader).

## 3. Resultados

### 3.1 Pruebas manuales

| JaCoCo | Instrucciones | Ramas | Líneas |
| :--- | ---: | ---: | ---: |
| `ar.edu.unrc.game2048` | 95.6% (1123/1175) | 87.4% (146/167) | 94.5% (208/220) |
| `ar.edu.unrc.game2048.strategy` | 100.0% (371/371) | 100.0% (30/30) | 100.0% (76/76) |
| **Total** | **96.6% (1494/1546)** | **89.3% (176/197)** | **95.9% (284/296)** |

**PITest (11 clases):** 96% líneas (282/294) · 96% mutación (246/255) · 98% fuerza (246/250).

### 3.2 Pruebas generadas con Randoop

| JaCoCo | Instrucciones | Ramas | Líneas |
| :--- | ---: | ---: | ---: |
| `ar.edu.unrc.game2048` | 50.6% (595/1175) | 46.7% (78/167) | 49.1% (108/220) |
| `ar.edu.unrc.game2048.strategy` | 86.8% (322/371) | 80.0% (24/30) | 89.5% (68/76) |
| **Total** | **59.3% (917/1546)** | **51.8% (102/197)** | **59.5% (176/296)** |

**PITest (11 clases):** 59% líneas (174/294) · 42% mutación (108/255) · 76% fuerza (108/143).

### 3.3 Pruebas generadas con EvoSuite

| JaCoCo | Instrucciones | Ramas | Líneas |
| :--- | ---: | ---: | ---: |
| `ar.edu.unrc.game2048` | 82.2% (966/1175) | 80.2% (134/167) | 73.6% (162/220) |
| `ar.edu.unrc.game2048.strategy` | 88.4% (328/371) | 83.3% (25/30) | 86.8% (66/76) |
| **Total** | **83.7% (1294/1546)** | **80.7% (159/197)** | **77.0% (228/296)** |

**PITest (11 clases):** 81% líneas (238/294) · 77% mutación (197/255) · 88% fuerza (197/225).

*Nota:* Tanto Randoop como EvoSuite solo targetearon `Cell` y `Board` (`SEARCH_BUDGET=60`s por clase); la cobertura en `strategy/` y `MainCLI` es indirecta.

### 3.4 Comparación general

| Métrica | Manual | Randoop | EvoSuite |
| :--- | :---: | :---: | :---: |
| Cobertura de líneas (JaCoCo) | 95.9% | 59.5% | 77.0% |
| Cobertura de ramas (JaCoCo) | 89.3% | 51.8% | 80.7% |
| Cobertura de líneas (PIT) | 96% | 59% | 81% |
| Cobertura de mutación (PIT) | 96% | 42% | 77% |
| Fuerza de las pruebas (PIT) | 98% | 76% | 88% |

Las pruebas manuales lideran en todas las métricas por incorporar reglas del dominio y cubrir el flujo end-to-end (`MainCLI` incluido). Entre las automáticas, **EvoSuite superó claramente a Randoop en cobertura y mutación**.

## 4. Análisis cualitativo y comparación: EvoSuite vs. Randoop

Ambas herramientas generan **pruebas de regresión**: capturan el comportamiento observado como válido sin conocer las reglas del juego, por lo que pueden preservar bugs existentes.

- **EvoSuite:** En `Cell` genera tests legibles con `int` directos; en `Board` produce tests largos, frágiles y difíciles de mantener.
- **Randoop:** Genera secuencias más cortas y atómicas (aunque densas en `Board`), y permite conectar `repOK()` vía `@CheckRep` como oráculo durante la generación.

| Aspecto | Randoop | EvoSuite |
| :--- | :--- | :--- |
| Estrategia | Exploración aleatoria dirigida por feedback | Algoritmo genético (búsqueda evolutiva) |
| Objetivo | Secuencias válidas y diversas | Maximizar cobertura de ramas |
| Oráculo | Regresión + `equals`/`hashCode` + `@CheckRep` (`repOK()`) | Regresión (comportamiento observado) |
| Cobertura / Mutación | 59.5% líneas / 42% mutación | 77.0% líneas / 77% mutación |
| Legibilidad | Alta en `Cell`, media en `Board` | Alta en `Cell`, baja en `Board` |
| Fortaleza | Detectar violaciones de invariantes y contratos | Maximizar cobertura rápidamente con poca configuración |
| Debilidad | Menor cobertura con budget corto | Tests frágiles en clases complejas; sensible al `SEARCH_BUDGET` |

## 5. Hallazgos — bugs encontrados por técnica

### Randoop (7 bugs, todos corregidos en Assignment 2/3)

| # | Bug | Input mínimo reproducible |
| :-: | :--- | :--- |
| 1 | `Cell`: aceptaba valores que no eran potencia de 2 | `new Cell(10)` → `repOK() == false` |
| 2 | `Cell.canMergeWith` / `mergeWith`: `NullPointerException` | `cell.canMergeWith(null)` |
| 3 | `Board`: `hashCode()` hasheaba la instancia `Score` en vez de `score.getScore()` | Dos `Board` con igual puntaje: `a.equals(b)` pero distinto `hashCode()` |
| 4 | `Board(Board other)`: `NullPointerException` | `new Board(null)` |
| 5 | `Board.move(direction)`: `NullPointerException` con `moveProvider` público en `null` | `board.moveProvider = null; board.move(Direction.UP);` |
| 6 | `Board.move(direction)`: `NullPointerException` con `direction == null` | `board.move(null)` |
| 7 | `Board`: suite flaky por `Random` sin semilla | Cualquier secuencia con `new Board(int, boolean)` |

### EvoSuite
- **Puntuaciones negativas:** `setScore` permite valores menores a cero.
- **Posiciones inválidas:** algunas operaciones aceptan índices fuera de rango sin validación propia (más allá de la excepción nativa del array).

### Fuzzer
- **0 bugs encontrados** (20/20 `PASS` tanto en corrida básica como con `-ea` + `assert repOK()`).

## 6. El fuzzer

`fuzzer.py` implementa el patrón de *The Fuzzing Book* con `CLIRunner` y `RandomFuzzer`:

- **`RandomFuzzer.fuzz()`:** genera entre 10 y 50 teclas de movimiento aleatorias y equiprobables (`a`, `s`, `w`, `d`), una por línea, terminando en `q\n`.
- **`CLIRunner.run()`:** envía el input por `stdin` a `MainCLI` (con `-ea` en la variante potenciada, timeout 10s) y clasifica en `PASS`, `FAIL` (exit code ≠ 0 o `stderr` no vacío) o `UNRESOLVED` (timeout).

| Corrida (20 trials) | PASS | FAIL | UNRESOLVED |
| :--- | :---: | :---: | :---: |
| Básica (sin `-ea`) | 20/20 | 0 | 0 |
| Con `-ea` + `assert repOK()` tras cada `move()` | 20/20 | 0 | 0 |

A diferencia de Randoop y EvoSuite, el fuzzer es **caja negra pura** sobre el CLI: genera menos variantes por segundo y con un alfabeto válido (`a`/`s`/`w`/`d`/`q`) no prueba inputs malformados. Que no haya encontrado fallas confirma de forma independiente que `repOK()` de `Board` se sostiene end-to-end tras los fixes previos.

## 7. Reflexión final: ¿qué técnica fue más efectiva?

Cada técnica cumplió un rol complementario:
- **Pruebas manuales:** la base más sólida en cobertura (95.9%) y mutación (96%), por verificar reglas del dominio.
- **EvoSuite:** la mejor para cerrar huecos de cobertura rápidamente (77.0% líneas, 77% mutación), aunque con tests poco legibles en `Board`.
- **Fuzzing:** útil como validación barata end-to-end del flujo CLI, pero con menor poder de detección que las herramientas unitarias guiadas por invariantes.
- **Randoop:** **la más efectiva en relación al esfuerzo para encontrar bugs reales** en este proyecto (7 bugs no triviales de invariantes, `null`-safety y contratos `equals`/`hashCode` gracias a `@CheckRep` y `repOK()`).

Ninguna técnica automática reemplaza el criterio humano: sin oráculos explícitos del dominio (`repOK()`) o revisión manual, tanto Randoop como EvoSuite pueden consolidar comportamiento erróneo como si fuera válido.
