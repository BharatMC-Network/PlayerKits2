# Node Description Batch 112 of 115

Engram is running in assistant/skill mode (no API key). You are the host
assistant (Claude Code / Codex / Gemini CLI). Read the prompt below and write
your JSON answer to the answer file.

## Prompt

You are documenting nodes in a knowledge graph.
For each entry below, write ONE concise factual plain-language sentence
describing what it is or does. Use only the provided context.
For a code symbol (kind=code-symbol — a function, class, or constant),
describe what the function/symbol does based on its name, source location
and neighbors — e.g. "Resolves the configured ontology profile from graphify.yaml.".
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "commandmanager": "CommandManager" | kind=code-symbol
- "commandsmanager": "CommandsManager" | kind=code-symbol
- "commandsmanagerregistration": "CommandsManagerRegistration" | kind=code-symbol
- "comparable": "Comparable" | kind=code-symbol
- "constructor": "Constructor" | kind=code-symbol
- "cooldownmanager": "CooldownManager" | kind=code-symbol
- "cooldowntype": "CooldownType" | kind=code-symbol
- "cosmeticmanager": "CosmeticManager" | kind=code-symbol
- "customcommand": "CustomCommand" | kind=code-symbol
- "customcommandhandler": "CustomCommandHandler" | kind=code-symbol
- "customcommandmanager": "CustomCommandManager" | kind=code-symbol
- "customitemservice": "CustomItemService" | kind=code-symbol
- "dailyrewardmanager": "DailyRewardManager" | kind=code-symbol
- "duelmatch": "DuelMatch" | kind=code-symbol
- "duelrequest": "DuelRequest" | kind=code-symbol
- "duelrequestmanager": "DuelRequestManager" | kind=code-symbol
- "event": "Event" | kind=code-symbol
- "expirationtracker": "ExpirationTracker" | kind=code-symbol
- "fastboard": "FastBoard" | kind=code-symbol
- "ffamanager": "FFAManager" | kind=code-symbol
- "firmanager": "FirManager" | kind=code-symbol
- "flightstate": "FlightState" | kind=code-symbol
- "flymanager": "FlyManager" | kind=code-symbol
- "freezemanager": "FreezeManager" | kind=code-symbol
- "gamemode": "GameMode" | kind=code-symbol
- "glowmanager": "GlowManager" | kind=code-symbol
- "godmanager": "GodManager" | kind=code-symbol
- "guiitem": "GuiItem" | kind=code-symbol
- "handlerlist": "HandlerList" | kind=code-symbol
- "headdatabaseapi": "HeadDatabaseAPI" | kind=code-symbol
- "headhook": "HeadHook" | kind=code-symbol
- "homeslot": "HomeSlot" | kind=code-symbol
- "homesmanager": "HomesManager" | kind=code-symbol
- "hooksmanager": "HooksManager" | kind=code-symbol
- "hotbaritem": "HotbarItem" | kind=code-symbol
- "hotbarmanager": "HotbarManager" | kind=code-symbol
- "inventorybuilder": "InventoryBuilder" | kind=code-symbol
- "inventorysnapshot": "InventorySnapshot" | kind=code-symbol
- "jail": "Jail" | kind=code-symbol
- "jailedplayer": "JailedPlayer" | kind=code-symbol

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-111.json

Keep each description factual and concise (one sentence). No markdown, no prose
outside the JSON object. It is acceptable to omit a node if context is
insufficient — but include every node you can ground confidently.

Example answer format:
```json
{
  "node_id_1": "Resolves the configured ontology profile from graphify.yaml.",
  "node_id_2": "Colonel James Barclay, an antagonist in The Crooked Man."
}
```
