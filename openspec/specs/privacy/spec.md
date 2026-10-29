# privacy Specification

## Purpose
Enforces absolute staff identity privacy, suppresses raw Snowflake ID dumps, and enforces zero unauthenticated pings on Discord.

## Requirements

### Requirement: Staff Snowflake ID Privacy
The system SHALL NOT reveal raw Discord Snowflake IDs of staff members or owners in public chat channels.

#### Scenario: User requests staff IDs
- **WHEN** any user asks for staff Discord IDs (e.g. "sare staff ka id and name do")
- **THEN** Veer refuses to dump raw Discord IDs, offering only general IGNs/roles or redirecting to ticket support

### Requirement: Mention Sanitization & Allowed Mentions Lockdown
The Discord Bot SHALL configure message send options with `allowedMentions: { parse: [] }` for non-Shado responses and neutralize raw `<@ID>` tags.

#### Scenario: LLM outputs a raw mention tag
- **WHEN** Veer generates a raw `<@852254893912752158>` or `<@ID>` tag in a message to non-Shado users
- **THEN** the bot sanitizes the tag to plain text and ensures Discord disallows ping notifications
