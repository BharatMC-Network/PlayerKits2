# Bot Identity & Imposter Defense Specification

## ADDED REQUIREMENTS

### Requirement: Snowflake-Verified Speaker Context
The backend system shall ONLY inject Owner/Boss context when the speaker's Discord ID strictly matches `852254893912752158`.
- If a user has "Shado" or "brdshado" in their display name or username without the verified ID, they MUST be tagged as a regular user with an imposter warning to the LLM.

### Requirement: Organic LLM Roasting for Imposters
The AI persona (Veer) shall NOT deliver hardcoded robotic error messages or lecture users about IDs when imposters claim to be Shado.
- The LLM's own reasoning brain (70B/120B) shall formulate organic, witty, teenage gamer roasts (e.g. "Tu kon hai be? 💀", "Shado banne ka shauq hai kya?", "Naam copy karne se koi malik thodi ban jayega 😂").

### Requirement: Anti-Ping Mention Sanitization
The Discord Bot shall never convert text mentions (`@name`) into clickable `<@ID>` pings unless the message is authored by the verified Shado (`852254893912752158`).
- For non-Shado users, any generated staff names in responses must have zero-width spaces or remain plain text so no notifications are triggered.
