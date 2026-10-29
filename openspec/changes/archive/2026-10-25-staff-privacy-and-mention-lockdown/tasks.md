# Tasks: Staff Privacy & Mention Lockdown

- [x] 1. Update `chatbotController.ts`: Add rule prohibiting leaking Discord Snowflake IDs in public chat and forbid raw `<@ID>` tags to regular players.
- [x] 2. Update `messageCreate.ts`: Convert any residual raw `<@ID>` tags into clean text and enforce `allowedMentions: { parse: [], repliedUser: false }` for all non-Shado responses.
- [x] 3. Self-verify build with TypeScript compiler.
- [x] 4. Deploy to production VPS and test live.
- [x] 5. Archive OpenSpec change and update graphify.
