# Node Description Batch 117 of 118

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

- "scoreboard": "Scoreboard" | kind=code-symbol
- "serverkitdata": "ServerKitData" | kind=code-symbol
- "shardshopmanager": "ShardShopManager" | kind=code-symbol
- "shardsmanager": "ShardsManager" | kind=code-symbol
- "shopitem": "ShopItem" | kind=code-symbol
- "slimeloader": "SlimeLoader" | kind=code-symbol
- "slimeplugin": "SlimePlugin" | kind=code-symbol
- "slimeworld": "SlimeWorld" | kind=code-symbol
- "socialmanager": "SocialManager" | kind=code-symbol
- "spamentry": "SpamEntry" | kind=code-symbol
- "spectatedata": "SpectateData" | kind=code-symbol
- "spectatemanager": "SpectateManager" | kind=code-symbol
- "staffmanager": "StaffManager" | kind=code-symbol
- "status": "Status" | kind=code-symbol
- "storecommandmanager": "StoreCommandManager" | kind=code-symbol
- "storemessagemanager": "StoreMessageManager" | kind=code-symbol
- "storemodule": "StoreModule" | kind=code-symbol
- "table": "Table" | kind=code-symbol
- "tagsmanager": "TagsManager" | kind=code-symbol
- "team": "Team" | kind=code-symbol
- "teamlevel": "TeamLevel" | kind=code-symbol
- "teammanager": "TeamManager" | kind=code-symbol
- "teamrole": "TeamRole" | kind=code-symbol
- "teleportmanager": "TeleportManager" | kind=code-symbol
- "thememanager": "ThemeManager" | kind=code-symbol
- "ticklistener": "TickListener" | kind=code-symbol
- "tickmanager": "TickManager" | kind=code-symbol
- "tierprogress": "TierProgress" | kind=code-symbol
- "tierstate": "TierState" | kind=code-symbol
- "timestamp": "Timestamp" | kind=code-symbol
- "tpamanager": "TpaManager" | kind=code-symbol
- "tparequest": "TpaRequest" | kind=code-symbol
- "versionmigration": "VersionMigration" | kind=code-symbol
- "visualmanager": "VisualManager" | kind=code-symbol
- "votemodule": "VoteModule" | kind=code-symbol
- "wandmanager": "WandManager" | kind=code-symbol
- "warpsmanager": "WarpsManager" | kind=code-symbol
- "warrantmanager": "WarrantManager" | kind=code-symbol
- "websocket": "WebSocket" | kind=code-symbol
- "worldguardhook": "WorldGuardHook" | kind=code-symbol

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-116.json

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
