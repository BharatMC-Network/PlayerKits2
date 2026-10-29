# Proposal: Bot Identity Security & Anti-Imposter Intelligence

## Why
A fake user with display name `! Shado` (username `.brdshado`, Discord ID `1416367408670838814`) attempted to impersonate Shado in public Discord chat.
Due to:
1. The backend injecting the Discord Display Name (`! Shado`) directly into the LLM prompt without verifying Snowflake ID (`852254893912752158`), the 70B/120B LLM was tricked into believing the imposter was the real owner Shado.
2. The user bypassed regex staff ping limits by asking for "lists with @" (`sare staff helper to owner with @`), and the Discord bot code converted text names to real `<@ID>` pings on behalf of an unauthorized user.
3. Veer lacked persona awareness regarding imposters and fake copies trying to act like the boss.

## What Changes
1. **Discord Bot (`messageCreate.ts`)**:
   - Prevent staff mention conversion (`<@ID>`) for anyone who is NOT the verified Shado (`852254893912752158`). Non-Shado users will never cause staff pings even if they ask for lists or format mentions.
   - Inject Snowflake ID context and clear speaker verification into backend requests.
2. **Backend Chatbot Controller (`chatbotController.ts`)**:
   - Strictly verify `activeDiscordId === '852254893912752158'` before injecting the Boss/Owner context.
   - If an unauthorized user has "Shado" in their name or claims to be Shado, instruct the LLM persona naturally: do NOT output hardcoded error lines or mention IDs mechanically; instead let the AI roasting/gamer brain roast them organically ("tu kon hai be?", "Shado banne ka shauq hai kya?", "naam copy karne se malik thodi ban jayega").
3. **Knowledge Graph**: Update graphify knowledge graph upon completion.
