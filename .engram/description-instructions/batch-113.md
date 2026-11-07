# Node Description Batch 114 of 118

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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "blackmarketmanager": "BlackMarketManager" | kind=code-symbol
- "blockface": "BlockFace" | kind=code-symbol
- "bmcorders": "BMCOrders" | kind=code-symbol
- "bmctoolsplugin": "BMCToolsPlugin" | kind=code-symbol
- "bountyentry": "BountyEntry" | kind=code-symbol
- "bountymanager": "BountyManager" | kind=code-symbol
- "bukkitcommandactor": "BukkitCommandActor" | kind=code-symbol
- "bungeechannellistener": "BungeeChannelListener" | kind=code-symbol
- "cacheentry": "CacheEntry" | kind=code-symbol
- "cachemanager": "CacheManager" | kind=code-symbol
- "camerapath": "CameraPath" | kind=code-symbol
- "chatcolormanager": "ChatColorManager" | kind=code-symbol
- "clickaction": "ClickAction" | kind=code-symbol
- "coinshopcategory": "CoinShopCategory" | kind=code-symbol
- "coinshopitem": "CoinShopItem" | kind=code-symbol
- "coinshopmanager": "CoinShopManager" | kind=code-symbol
- "coinshopmessagelistener": "CoinShopMessageListener" | kind=code-symbol
- "combatmanager": "CombatManager" | kind=code-symbol
- "combattagmanager": "CombatTagManager" | kind=code-symbol
- "commandguardmanager": "CommandGuardManager" | kind=code-symbol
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
- "docref_rfc_5903": "RFC-5903" | kind=entity | source=test_kdf.js:L6
- "duelmatch": "DuelMatch" | kind=code-symbol
- "duelrequest": "DuelRequest" | kind=code-symbol
- "duelrequestmanager": "DuelRequestManager" | kind=code-symbol
- "event": "Event" | kind=code-symbol
- "expirationtracker": "ExpirationTracker" | kind=code-symbol
- "fastboard": "FastBoard" | kind=code-symbol

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-113.json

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
