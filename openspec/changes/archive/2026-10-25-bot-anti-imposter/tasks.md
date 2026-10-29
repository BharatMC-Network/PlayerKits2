# Tasks: Bot Identity & Anti-Imposter Intelligence

- [x] 1. Discord Bot (`messageCreate.ts`): Disable staff mention substitution into `<@ID>` for all non-Shado users.
- [x] 2. Discord Bot (`messageCreate.ts`): Sanitize unauthorized mass ping / mention attempts gracefully and pass imposter commands to LLM.
- [x] 3. Chatbot Controller (`chatbotController.ts`): Tighten identity injection and instruct LLM persona to handle imposters with organic funny roasts (e.g. "tu kon hai be?") rather than robotic ID errors.
- [x] 4. Test with simulation script (fake Shado vs real Shado) and TypeScript compile check.
- [x] 5. Run `graphify update .` to keep knowledge graph in sync.
