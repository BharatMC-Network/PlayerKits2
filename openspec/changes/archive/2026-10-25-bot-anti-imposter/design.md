# Design: Bot Identity & Imposter Defense

## Architecture Overview
The vulnerability stemmed from treating Discord Display Name as an identity cue inside the LLM prompt. By decoupling Display Name from Authority, we allow the 70B/120B model to reason about who is speaking without being spoofed.

1. **Frontend / Discord Bot Layer (`messageCreate.ts`)**:
   - Outbound mentions converted to `<@ID>` only when `isFromShado === true`.
   - Non-Shado messages have `@` escaped with zero-width space `\u200B` to prevent Discord mention triggers.

2. **Backend Controller Layer (`chatbotController.ts`)**:
   - `userRoleContext` checks `activeDiscordId === '852254893912752158'`.
   - Any username matching `shado` / `brdshado` without this ID receives an imposter warning tag.
   - Persona instructions in `SYSTEM_PROMPT` guide the model to roast organically using gamer humor instead of robotic template responses.
