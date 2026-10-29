# Node Description Batch 183 of 206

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

- "party_partymanager_partymanager_createparty": ".createParty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/PartyManager.java:L16 | neighbors=[PartyManager]
- "party_partymanager_partymanager_joinparty": ".joinParty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/PartyManager.java:L75 | neighbors=[PartyManager]
- "party_partymanager_partymanager_partymanager": ".PartyManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/PartyManager.java:L12 | neighbors=[PartyManager]
- "party_partymanager_partymanager_sendinvite": ".sendInvite()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/PartyManager.java:L51 | neighbors=[PartyManager]
- "partymanager": "PartyManager" | kind=code-symbol | neighbors=[BharatPVP]
- "patterns_gradientpattern_gradientpattern_process": ".process()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/GradientPattern.java:L22 | neighbors=[GradientPattern]
- "patterns_hexutils_hexutils_colorize": ".colorize()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/HexUtils.java:L13 | neighbors=[HexUtils]
- "patterns_hexutils_hexutils_translatehexcolorcodes": ".translateHexColorCodes()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/HexUtils.java:L18 | neighbors=[HexUtils]
- "patterns_pattern_pattern_process": ".process()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/Pattern.java:L15 | neighbors=[Pattern]
- "patterns_rainbowpattern_rainbowpattern_process": ".process()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/RainbowPattern.java:L18 | neighbors=[RainbowPattern]
- "patterns_solidpattern_solidpattern_process": ".process()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/SolidPattern.java:L18 | neighbors=[SolidPattern]
- "pendingchallenge": "PendingChallenge" | kind=code-symbol | neighbors=[PartyCommand]
- "pendingpurchase": "PendingPurchase" | kind=code-symbol | neighbors=[CoinShopMessageListener]
- "pendingthrow": "PendingThrow" | kind=code-symbol | neighbors=[PearlPedalHandler]
- "perkcommands": "PerkCommands" | kind=code-symbol | neighbors=[BharatCore]
- "perkcooldownmanager": "PerkCooldownManager" | kind=code-symbol | neighbors=[BharatCore]
- "pinata_pinatamanager_pinatamanager_getconfigmanager": ".getConfigManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L89 | neighbors=[PinataManager]
- "pinata_pinatamanager_pinatamanager_onpinataforcespawn": ".onPinataForceSpawn()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L497 | neighbors=[PinataManager]
- "pinata_pinatamanager_pinatamanager_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L507 | neighbors=[PinataManager]
- "pinata_pinatamanager_pinatamanager_onquestscrollandwanduse": ".onQuestScrollAndWandUse()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/pinata/PinataManager.java:L282 | neighbors=[PinataManager]
- "pinata_pinatamanager_pinatamanager_onquestscrolluse": ".onQuestScrollUse()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L455 | neighbors=[PinataManager]
- "pinataconfigmanager": "PinataConfigManager" | kind=code-symbol | neighbors=[PinataManager]
- "placeholder_bharatpvpexpansion_bharatpvpexpansion_bharatpvpexpansion": ".BharatPVPExpansion()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/placeholder/BharatPVPExpansion.java:L15 | neighbors=[BharatPVPExpansion]
- "placeholder_bharatpvpexpansion_bharatpvpexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/placeholder/BharatPVPExpansion.java:L19 | neighbors=[BharatPVPExpansion]
- "placeholder_bharatpvpexpansion_bharatpvpexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/placeholder/BharatPVPExpansion.java:L24 | neighbors=[BharatPVPExpansion]
- "placeholder_bharatpvpexpansion_bharatpvpexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/placeholder/BharatPVPExpansion.java:L29 | neighbors=[BharatPVPExpansion]
- "placeholder_bharatpvpexpansion_bharatpvpexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/placeholder/BharatPVPExpansion.java:L34 | neighbors=[BharatPVPExpansion]
- "placeholder_bountyexpansion_bountyexpansion_bountyexpansion": ".BountyExpansion()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L23 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L32 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L27 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L37 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L42 | neighbors=[BountyExpansion]
- "placeholders_comprehensiveplaceholderexpansion_cacheddata_cacheddata": ".CachedData()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1319 | neighbors=[CachedData]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_clearcache": ".clearCache()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L755 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_clearcacheforplayer": ".clearCacheForPlayer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L746 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion": ".ComprehensivePlaceholderExpansion()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L40 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L56 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L51 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_injectvotepartydata": ".injectVotePartyData()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L770 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L66 | neighbors=[ComprehensivePlaceholderExpansion]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-182.json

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
