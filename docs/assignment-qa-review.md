# Assignment Q&A Review

## Assignment 3: Automated Test Generation and Fuzzing

### 1. EvoSuite: Inputs y Test Oracles
**Pregunta:** *What kinds of inputs did EvoSuite generate? Are the test oracles (assertions) meaningful, or are they mostly regression assertions?*

**Respuesta:**
EvoSuite evita aserciones redundantes mediante *mutation analysis*, pero sufre del *oracle problem*: al no conocer la especificación real, genera **regression assertions** que congelan el comportamiento actual (incluso si tiene bugs). Por eso no son significativos respecto a la especificación de negocio, aunque sí tienen valor para detectar regresiones y cuentan con un oráculo implícito de robustez (excepciones no esperadas como `NullPointerException`).

---

### 2. EvoSuite: Fragilidad y Legibilidad
**Pregunta:** *Are there any tests that seem fragile or hard to understand?*

**Respuesta:**
Los tests son difíciles de entender porque priorizan cobertura y *mutation score* por sobre la legibilidad humana. Además, son más frágiles ante mantenimiento que los tests manuales: aunque una refactorización pura que preserve la API pública no debería romperlos, en la práctica suelen acoplarse a detalles incidentales (orden, `toString()`, *scaffolding* de entorno o firmas) que se rompen fácil al modificar el código.

---

### 3. Fuzzing vs. EvoSuite y Randoop (Reflexión)
**Pregunta:** *How does the fuzzer compare to EvoSuite and Randoop as a bug-finding technique? Which technique was most effective for this program, and why?*

**Respuesta:**
No hay una única técnica ganadora; se complementan porque atacan problemas distintos:
- **Tests manuales:** Validan la lógica de negocio contra la especificación (oráculo de especificación).
- **EvoSuite / Randoop:** Sirven como red de regresión para verificar que el comportamiento se mantenga entre versiones. Aunque no detectan errores silenciosos de negocio, sí pueden detectar bugs existentes mediante oráculos implícitos (excepciones no capturadas, violaciones de contratos como `equals`/`hashCode`, o `AssertionError`s).
- **Fuzzer + `repOK()`:** Combina generación de entradas *black-box* (desde afuera por CLI) con un oráculo *white-box/grey-box* (`repOK()` adentro). Sin `repOK()`, el fuzzer solo detecta crashes; con `repOK()`, cualquier estado interno inválido falla al instante.

---

## Preguntas Pendientes (Assignment 4: Daikon)

1. **Evaluación de invariantes:**
   - *Is it correct? Is it useful? Is it already expressed elsewhere? Is it too strong?*
   - ¿Cómo distinguís un invariante genuino y útil de un *false invariant* (espurio o demasiado fuerte)?
   - *Does broadening the trace eliminate spurious invariants? Does it reveal new, genuine ones?*

2. **Daikon vs. `repOK()`:**
   - *Which invariants from `repOK()` did Daikon also infer?*
   - *Which did Daikon miss, and why? (Think about what kinds of properties Daikon's template library can and cannot express.)*
   - *Did Daikon infer any invariant that you had not included in `repOK()` but that seems correct and useful?*

3. **Comparación final de oráculos:**
   - *Which approach produced the most useful oracles for this particular program? Justify your answer.*
