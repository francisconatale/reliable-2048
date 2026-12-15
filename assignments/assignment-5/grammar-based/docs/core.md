# Cómo funciona `GrammarGenerator`

`GrammarGenerator` ([generator.py](generator.py)) agarra una gramática y la expande en texto. Soporta dos cosas: reglas BNF y generadores procedurales para cuando una lista fija no alcanza.

## Cómo escribir reglas

En el diccionario `grammar`, cada `<símbolo>` puede ser una **lista** o un **diccionario**. Si metés otra cosa, tira `TypeError` apenas intenta expandirla.

### Reglas BNF (listas)

Son las comunes: una lista de strings. `expand` elige una al azar y va reemplazando cada `<no-terminal>` que encuentra.

```python
grammar = {
    "<start>": ["<saludo> <quien>"],
    "<saludo>": ["hola", "buenas", "<quien>"],
    "<quien>": ["mundo"],  # lista de 1 elemento = constante
}
```

Esto podria devolver "hola" | "buenas" | "quien" seguido de un "mundo"

### Generadores (diccionarios)

Cuando necesitás algo dinámico (un número en un rango, una lista de N elementos, etc.), usás un `dict` con la clave `"generator"`.

Ya vienen dos incluidos:

- **`integer`**: tira un entero aleatorio entre `min` y `max`.
  ```python
  "<cantidad>": {"generator": "integer", "min": 1, "max": 5}
  ```
- **`list`**: repite `"element"` `count` veces y lo une con `"separator"` (si no ponés separador, usa `","`). Lo bueno es que `count` puede ser un número fijo o una función que lea lo que ya se generó antes:
  ```python
  "<items>": {
      "generator": "list",
      "count": lambda resueltos: resueltos["<cantidad>"],
      "element": "<item>",
      "separator": " ",
  }
  ```

## Agregar generadores propios

Si necesitás un generador nuevo, armás una función con esta pinta:

```python
def mi_generador(rule, resolved_symbols, expand_symbol) -> str:
    ...
```

Y agregas en `GrammarGenerator` o después con `register`:

```python
gen = GrammarGenerator(grammar, generators={"mio": mi_generador})
# o
gen.register("mio", mi_generador)
```

## Por qué está hecho así

- **Tipos explícitos en `expand`**: en vez de asumir que "todo lo que no es lista es un generador", `expand` chequea `list` y `dict` por separado y falla rápido con `TypeError` si alguien pasa cualquier otra cosa.
- **`integer` se guarda como `int`**: cuando corre el generador `"integer"`, el resultado se guarda como `int` en `_resolved_symbols` (no como `str`). Así, si otra regla depende de ese número (como el `count` de una lista), lo usa directo sin tener que andar haciendo `int(...)`.
- **Estado limpio en cada `generate()`**: cada vez que llamás a `generate(symbol)`, se borra `_resolved_symbols` para que una corrida no contamine la siguiente.
