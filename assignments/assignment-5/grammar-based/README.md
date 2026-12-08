# Grammar-Based Test Generator for 2048

Generador basado en gramáticas para fuzzing y testing de tableros del juego 2048.

## Requisitos

- Python >= 3.13
- [uv](https://docs.astral.sh/uv/) (recomendado) o `venv` estándar de Python

## Setup del Entorno

### Con `uv` (Recomendado)

El entorno y sus dependencias de desarrollo (`pytest`, `ruff`) se sincronizan automáticamente:

```bash
cd assignments/assignment-5/grammar-based
uv sync
```

Para activar el entorno virtual en tu shell:
```bash
source .venv/bin/activate
```

O podés ejecutar cualquier comando directamente a través de `uv run`:
```bash
uv run python main.py [n]
```

### Con `venv` estándar (Alternativa)

```bash
cd assignments/assignment-5/grammar-based
python3 -m venv .venv
source .venv/bin/activate
pip install -e ".[dev]"
```

## Uso

Generar 1 tablero (por defecto):
```bash
uv run python main.py
```

Generar $N$ tableros:
```bash
uv run python main.py 5
```

## Testing y Calidad de Código

Ejecutar tests unitarios:
```bash
uv run pytest
```

Ejecutar linter / formateador:
```bash
uv run ruff check .
```

## Integración con Reliable 2048

El formato de salida es:
```text
<size> <cell_0>,<cell_1>,...,<cell_(size*size-1)>
```

Por ejemplo, para inicializar el juego CLI en Java con un tablero generado:
```bash
mvn exec:java -Dexec.mainClass="ar.edu.unrc.game2048.MainCLI" -Dexec.args='4 "[0,0,0,0,0,2,0,0,0,0,0,0,2,0,0,2]"'
```

---

## Respuesta al Ejercicio (Assignment 5)

### a. Inicialización por string, Grammar-Based Fuzzer y Arnés

1. **Funcionalidad de tablero inicial por string (`MainCLI`):**
   `ar.edu.unrc.game2048.MainCLI` acepta el tamaño del tablero y una cadena con el estado inicial (por ejemplo `"[0,0,0,0,4,2,0,0,0,0,0,0,2,2,2,2]"`), permitiendo iniciar partidas deterministas desde CLI.
2. **Grammar-Based Fuzzer:**
   Definido en `grammar.py` y `generator.py` (`GrammarGenerator`), expande símbolos no terminales de la gramática de tableros (`generate` / `expand` / `expand_production`) para producir tableros válidos de distintos tamaños y configuraciones.
3. **Arnés de fuzzing:**
   Implementado en `main.py` (`main` + `run_java`), genera $N$ tableros con `GrammarGenerator`, invoca `MainCLI` sobre cada uno y registra los resultados mediante `reporter.py`.
4. **Errores encontrados y corregidos:**
   *(Completar con los hallazgos y fixes obtenidos al ejecutar la campaña de fuzzing sobre tableros válidos).*

### b. Mutador básico y Fuzzing de tableros inválidos

1. **Mutador básico:**
   Implementado en `mutator.py` (`Mutator.mutate`), aplica operadores de mutación (`add`, `modify`, `delete`, `none`) sobre los tableros generados por el fuzzer para construir entradas inválidas (longitudes incorrectas, valores fuera de dominio o formatos corruptos).
2. **Arnés y verificación de rechazo sin crash:**
   El arnés en `main.py` ejecuta `MainCLI` con las cadenas mutadas para verificar que la implementación rechaza los tableros inválidos de forma controlada (sin excepciones no capturadas ni crashes).
3. **Errores encontrados y corregidos:**
   *(Completar con los hallazgos y fixes obtenidos al ejecutar la campaña de fuzzing sobre tableros inválidos).*
