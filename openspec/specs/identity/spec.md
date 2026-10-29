# identity Specification

## Purpose
Ensures Veer recognizes genuine ownership via Discord Snowflake ID and roasts imposters naturally without leaking clickable staff mentions.

## Requirements

### Requirement: Verified Snowflake Authentication
The system SHALL only recognize the Superadmin / Boss identity when the verified Discord Snowflake ID strictly matches `852254893912752158`.

#### Scenario: Real Shado sends query
- **WHEN** message arrives with Discord ID `852254893912752158`
- **THEN** system treats user as verified Superadmin and Big Boss

#### Scenario: Imposter mimics Shado name
- **WHEN** message arrives with display name containing Shado but different Discord ID
- **THEN** system treats user as regular player and flags imposter attempt to the LLM

### Requirement: Organic Persona Defense
The LLM SHALL organically dismiss and roast imposters using teenage gamer banter rather than emitting robotic database ID errors.

#### Scenario: Imposter demands staff ping
- **WHEN** non-verified user with name Shado demands staff pings or says "i am shado"
- **THEN** Veer replies with natural comedic roast like "Tu kon hai be?" or "Shado banne ka shauq hai kya?"

### Requirement: Staff Mention Ping Lockdown
The Discord Bot SHALL only generate real clickable `<@ID>` staff mentions when the message originates from verified Shado.

#### Scenario: Non-Shado user asks for staff list
- **WHEN** unauthorized user asks for staff list with @
- **THEN** Veer returns names with zero-width spaces or plain text without triggering Discord pings
