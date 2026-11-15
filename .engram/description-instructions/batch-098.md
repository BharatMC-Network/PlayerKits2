# Node Description Batch 99 of 126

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

- "patch_checkout_wallet_ui_lines": "lines" | kind=code-symbol | source=patch_checkout_wallet_ui.js:L6 | neighbors=[patch_checkout_wallet_ui.js]
- "patch_checkout_wallet_ui_paybtniconsidx": "payBtnIconsIdx" | kind=code-symbol | source=patch_checkout_wallet_ui.js:L30 | neighbors=[patch_checkout_wallet_ui.js]
- "patch_order_controller_checkstartidx": "checkStartIdx" | kind=code-symbol | source=patch_order_controller.js:L11 | neighbors=[patch_order_controller.js]
- "patch_order_controller_content": "content" | kind=code-symbol | source=patch_order_controller.js:L3 | neighbors=[patch_order_controller.js]
- "patch_order_controller_deductstartidx": "deductStartIdx" | kind=code-symbol | source=patch_order_controller.js:L64 | neighbors=[patch_order_controller.js]
- "patch_order_controller_fs": "fs" | kind=code-symbol | source=patch_order_controller.js:L1 | neighbors=[patch_order_controller.js]
- "patch_order_controller_iscrlf": "isCRLF" | kind=code-symbol | source=patch_order_controller.js:L4 | neighbors=[patch_order_controller.js]
- "patch_order_controller_lines": "lines" | kind=code-symbol | source=patch_order_controller.js:L6 | neighbors=[patch_order_controller.js]
- "patch_order_controller_locklineidx": "lockLineIdx" | kind=code-symbol | source=patch_order_controller.js:L123 | neighbors=[patch_order_controller.js]
- "patch_order_controller_refundpvidx": "refundPvIdx" | kind=code-symbol | source=patch_order_controller.js:L174 | neighbors=[patch_order_controller.js]
- "patch_order_controller_topupidx": "topupIdx" | kind=code-symbol | source=patch_order_controller.js:L202 | neighbors=[patch_order_controller.js]
- "patch_order_controller_updatedpvidx": "updatedPvIdx" | kind=code-symbol | source=patch_order_controller.js:L154 | neighbors=[patch_order_controller.js]
- "patch_order_controller_updateresidx": "updateResIdx" | kind=code-symbol | source=patch_order_controller.js:L129 | neighbors=[patch_order_controller.js]
- "patch_order_wallet_security_content": "content" | kind=code-symbol | source=patch_order_wallet_security.js:L3 | neighbors=[patch_order_wallet_security.js]
- "patch_order_wallet_security_fs": "fs" | kind=code-symbol | source=patch_order_wallet_security.js:L1 | neighbors=[patch_order_wallet_security.js]
- "patch_order_wallet_security_iscrlf": "isCRLF" | kind=code-symbol | source=patch_order_wallet_security.js:L4 | neighbors=[patch_order_wallet_security.js]
- "patch_order_wallet_security_lines": "lines" | kind=code-symbol | source=patch_order_wallet_security.js:L6 | neighbors=[patch_order_wallet_security.js]
- "patch_server_content": "content" | kind=code-symbol | source=patch_server.js:L3 | neighbors=[patch_server.js]
- "patch_server_fs": "fs" | kind=code-symbol | source=patch_server.js:L1 | neighbors=[patch_server.js]
- "patch_server_idx": "idx" | kind=code-symbol | source=patch_server.js:L8 | neighbors=[patch_server.js]
- "patch_server_iscrlf": "isCRLF" | kind=code-symbol | source=patch_server.js:L4 | neighbors=[patch_server.js]
- "patch_server_lines": "lines" | kind=code-symbol | source=patch_server.js:L5 | neighbors=[patch_server.js]
- "pinata_pinatamanager_pinatamanager_getconfigmanager": ".getConfigManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L89 | neighbors=[PinataManager]
- "pinata_pinatamanager_pinatamanager_onpinataforcespawn": ".onPinataForceSpawn()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L497 | neighbors=[PinataManager]
- "pinata_pinatamanager_pinatamanager_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L507 | neighbors=[PinataManager]
- "pinata_pinatamanager_pinatamanager_onquestscrolluse": ".onQuestScrollUse()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L455 | neighbors=[PinataManager]
- "pinataconfigmanager": "PinataConfigManager" | kind=code-symbol | neighbors=[PinataManager]
- "pinatamanager": "PinataManager" | kind=code-symbol | neighbors=[BharatSync]
- "placeholder_bountyexpansion_bountyexpansion_bountyexpansion": ".BountyExpansion()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L23 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L32 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L27 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L37 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L42 | neighbors=[BountyExpansion]
- "placeholders_comprehensiveplaceholderexpansion_cacheddata_cacheddata": ".CachedData()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1319 | neighbors=[CachedData]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_clearcache": ".clearCache()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L755 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_clearcacheforplayer": ".clearCacheForPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L746 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion": ".ComprehensivePlaceholderExpansion()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L40 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L56 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L51 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_injectvotepartydata": ".injectVotePartyData()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L770 | neighbors=[ComprehensivePlaceholderExpansion]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-098.json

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
