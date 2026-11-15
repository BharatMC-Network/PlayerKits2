# Node Description Batch 128 of 130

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

- "landsintegration": "LandsIntegration" | kind=code-symbol
- "landsintegrationhandler": "LandsIntegrationHandler" | kind=code-symbol
- "leaderboardentry": "LeaderboardEntry" | kind=code-symbol
- "leaderboardmanager": "LeaderboardManager" | kind=code-symbol
- "lobbyhotbarmanager": "LobbyHotbarManager" | kind=code-symbol
- "luckpermshook": "LuckPermsHook" | kind=code-symbol
- "malwarescannermanager": "MalwareScannerManager" | kind=code-symbol
- "mapmanager": "MapManager" | kind=code-symbol
- "matchmakingmanager": "MatchmakingManager" | kind=code-symbol
- "memberstats": "MemberStats" | kind=code-symbol
- "messageutil": "MessageUtil" | kind=code-symbol
- "messaging": "messaging" | kind=code-symbol
- "migrationfunction": "MigrationFunction" | kind=code-symbol
- "milestonetier": "MilestoneTier" | kind=code-symbol
- "moderationmanager": "ModerationManager" | kind=code-symbol
- "modestats": "ModeStats" | kind=code-symbol
- "module": "Module" | kind=code-symbol
- "modulemanager": "ModuleManager" | kind=code-symbol
- "moduletype": "ModuleType" | kind=code-symbol
- "movementtracker": "MovementTracker" | kind=code-symbol
- "namecolormanager": "NameColorManager" | kind=code-symbol
- "newordermenu": "NewOrderMenu" | kind=code-symbol
- "nickmanager": "NickManager" | kind=code-symbol
- "nightvisionmanager": "NightVisionManager" | kind=code-symbol
- "order": "Order" | kind=code-symbol
- "orderdatabase": "OrderDatabase" | kind=code-symbol
- "orderlogger": "OrderLogger" | kind=code-symbol
- "ordermanager": "OrderManager" | kind=code-symbol
- "org": "org" | kind=code-symbol
- "papercommandmanager": "PaperCommandManager" | kind=code-symbol
- "party": "Party" | kind=code-symbol
- "partymanager": "PartyManager" | kind=code-symbol
- "pendingchallenge": "PendingChallenge" | kind=code-symbol
- "pendingpurchase": "PendingPurchase" | kind=code-symbol
- "pendingthrow": "PendingThrow" | kind=code-symbol
- "perkcommands": "PerkCommands" | kind=code-symbol
- "perkcooldownmanager": "PerkCooldownManager" | kind=code-symbol
- "permission": "Permission" | kind=code-symbol
- "placeholdercache": "PlaceholderCache" | kind=code-symbol
- "pluginhook": "PluginHook" | kind=code-symbol

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: d:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-127.json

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
