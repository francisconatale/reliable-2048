# Diseño del Generador Basado en Gramáticas

El generador es un parser que lee reglas de producción y las expande de forma recursiva. Cuando le pedimos `size`, le decimos que genere un número entre 1 y 50; después a `board` le decimos que genere una lista de elementos `cell` con la restricción de generar hasta `size`.

Esa restricción es la razón de ser del diseño. Una gramática libre de contexto pura no puede garantizar que la lista coincida con un tamaño elegido al azar sin duplicar reglas para cada número posible, así que resolvemos `size` primero y pasamos ese tope al expandir `board`.

Las reglas quedan separadas del expansor, por lo que cambiar rangos o producciones no obliga a tocar el código del parser. Como el generador solo produce tableros válidos, los casos inválidos los armamos aparte aplicando operadores de mutación (`add`, `modify`, `delete` y `none`) sobre las cadenas ya generadas.
