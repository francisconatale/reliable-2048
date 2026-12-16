# Próximos pasos (`oasis/`)

- [ ] **Probar `OasisRunner` con un modelo real:** copiar `.env.example` a `.env`, cargar `OPENROUTER_API_KEY` o `NVIDIA_API_KEY` y correr sobre `prompts-dump/Board/repOK.txt`.
- [ ] **Modo batch:** extender `OasisRunner` para recorrer todo `prompts-dump/` y guardar un resumen de veredictos (`FP`, `FN`, `OK`) por clase y método.
- [ ] **Verificación en Java:** compilar y ejecutar el `counterexample` que devuelve el LLM contra el método real para confirmar automáticamente si el `FP` o `FN` es válido.
- [ ] **Tests offline:** agregar un `ReplayLlmClient` (implementando `LlmClient`) y tests unitarios para `InvariantParser`, `ContextBuilder` y `OasisContextPipeline`.
- [ ] **Modo sandbox (comentarios vs código):** agregar un flag/modo para comparar resultados del LLM usando solo comentarios/Javadoc vs solo código fuente.
- [x] **Selección explícita de constructores/sobrecargas (`CodeParser`):** soportar un marcador (ej. comentario `// @oasis-include` o anotación) para levantar solo el constructor o sobrecarga indicada y evitar ruido cuando una clase tiene múltiples constructores o métodos homónimos.
