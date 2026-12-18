# Detección de tests flaky con Randoop

Para detectar tests flaky con Randoop ejecutamos (durante 60 segundos):

```bash
java -cp "target/classes:lib/randoop-all-4.3.4.jar" randoop.main.Main gentests \
    --classlist=scripts/test-classes.txt \
    --time-limit=60s \
    --npe-on-null-input=EXPECTED \
    --flaky-test-behavior=OUTPUT \
    --null-ratio=0.30 \
    --junit-output-dir=src/test/java \
    --junit-package-name=ar.edu.unrc.game2048.randoop
```

Clases incluidas en `scripts/test-classes.txt`:

```
ar.edu.unrc.game2048.model.Board
ar.edu.unrc.game2048.model.Cell
ar.edu.unrc.game2048.model.Game
```

Con `--flaky-test-behavior=OUTPUT`, Randoop marca en los tests generados los que resultaron flaky (aquellos cuyo comportamiento varía entre ejecuciones); luego `scripts/separate_flaky_tests.py` los extrae a `RegressionTestFlaky.java` y descomenta sus aserciones.

El resultado obtenido al generar tests fue el siguiente,
```
Flaky tests were generated. This means that your program contains
methods that are nondeterministic or depend on non-local state.
The following methods, in decreasing order of likelihood,
are the most likely to be the problem.
  Possibly flaky:  ar.edu.unrc.game2048.model.Board.toString()
  Possibly flaky:  java.lang.String.toUpperCase()
  Possibly flaky:  java.lang.String.toString()
  Possibly flaky:  java.lang.String.toLowerCase()
  Possibly flaky:  java.lang.String.intern()
  Possibly flaky:  java.lang.Short.valueOf(java.lang.String)
  Possibly flaky:  java.lang.Short.decode(java.lang.String)
  Possibly flaky:  java.lang.Long.valueOf(java.lang.String)
  Possibly flaky:  java.lang.Long.getLong(java.lang.String)
  Possibly flaky:  java.lang.Long.decode(java.lang.String)
To prevent the generation of flaky tests, see section 'Randoop generated flaky tests'
 at https://randoop.github.io/randoop/manual/#flaky-tests .

Done looking for flaky methods.

Invalid tests generated: 0
```
Hallazgos:

En este caso Board.toString esta relacionado con un comportamiento no determinista, y el motivo es que Game instancia un Board generado de manera aleatoria

Como no controlamos el determinismo actualmente en la generacion de tests, randoop observa un tablero, genera las aserciones, para lo que vio en ese momento. El problema es que cada vez que se ejecuten los tests, se va a obtenerBoards diferentes

Evidencias:
```
@Test
    public void test3115() throws Throwable {
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        boolean boolean1 = game0.isFull();
        boolean boolean2 = game0.isFull();
        boolean boolean3 = game0.isFull();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        java.lang.String str6 = board5.toString();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
// flaky "1) test3115(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n");
    }
```

