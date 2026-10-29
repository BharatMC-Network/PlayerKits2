# Design: Staff Privacy & Mention Lockdown

## Architectural Pattern

1. **System Prompt Hardening (`chatbotController.ts`)**:
   - Explicitly forbid the model from leaking Discord IDs (`8522...`, `1133...`, etc.) in chat.
   - Instruct Veer to never address regular players or imposters with raw `<@ID>` tags.

2. **Discord.js Discord API Options (`messageCreate.ts`)**:
   - When calling `message.reply({ content: cleanReply, allowedMentions: { parse: [] } })`:
     - `allowedMentions.parse: []` guarantees Discord's API will NEVER ping users or roles unless explicitly authorized by Shado.
   - Regex replace any raw `<@\d+>` into `@Staff` or plain names for non-Shado users.
