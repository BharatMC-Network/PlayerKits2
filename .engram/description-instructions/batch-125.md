# Node Description Batch 126 of 127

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

- "pendingthrow": "PendingThrow" | kind=code-symbol
- "perkcommands": "PerkCommands" | kind=code-symbol
- "perkcooldownmanager": "PerkCooldownManager" | kind=code-symbol
- "permission": "Permission" | kind=code-symbol
- "placeholdercache": "PlaceholderCache" | kind=code-symbol
- "pluginhook": "PluginHook" | kind=code-symbol
- "policemanager": "PoliceManager" | kind=code-symbol
- "profilemanager": "ProfileManager" | kind=code-symbol
- "proxymanager": "ProxyManager" | kind=code-symbol
- "publichome": "PublicHome" | kind=code-symbol
- "pvpitemtype": "PvPItemType" | kind=code-symbol
- "pvpswitcherstate": "PvPSwitcherState" | kind=code-symbol
- "queuedplayer": "QueuedPlayer" | kind=code-symbol
- "queueentry": "QueueEntry" | kind=code-symbol
- "queuemanager": "QueueManager" | kind=code-symbol
- "rankingmanager": "RankingManager" | kind=code-symbol
- "relational": "Relational" | kind=code-symbol
- "rematchmanager": "RematchManager" | kind=code-symbol
- "reportdata": "ReportData" | kind=code-symbol
- "return": "return" | kind=code-symbol
- "roleflag": "RoleFlag" | kind=code-symbol
- "rtpgui": "RtpGui" | kind=code-symbol
- "runnable": "Runnable" | kind=code-symbol
- "savedlocation": "SavedLocation" | kind=code-symbol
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-125.json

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
