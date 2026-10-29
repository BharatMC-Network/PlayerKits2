# Node Description Batch 66 of 206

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

- "module_module_module_getplugin": ".getPlugin()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L35 | neighbors=[Module, .executeActions(), .getConfig()]
- "module_modulemanager_modulemanager_loadmodules": ".loadModules()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/ModuleManager.java:L32 | neighbors=[ModuleManager, .registerModule(), .unloadModules()]
- "modulemanager": "ModuleManager" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, DeluxeHubPlugin, DeluxeHubCommand.java]
- "mysqlconnection": "MySQLConnection" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2, PlayerDataManager.java]
- "node_bharatnode_bharatnode_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L39 | neighbors=[BharatNode, .autoConfigureServer(), .loadPluginConfig()]
- "node_bharatnode_bharatnode_sendheartbeatwithstatus": ".sendHeartbeatWithStatus()" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L297 | neighbors=[BharatNode, .onDisable(), .sendHeartbeat()]
- "packets_arenaconfirmationpacket": "ArenaConfirmationPacket.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/ArenaConfirmationPacket.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, JsonObject, ArenaConfirmationPacket]
- "packets_arenaconfirmationpacket_arenaconfirmationpacket": "ArenaConfirmationPacket" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/ArenaConfirmationPacket.java:L5 | neighbors=[ArenaConfirmationPacket.java, .ArenaConfirmationPacket(), .toJson()]
- "packets_matchrequestpacket": "MatchRequestPacket.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/MatchRequestPacket.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, JsonObject, MatchRequestPacket]
- "packets_matchrequestpacket_matchrequestpacket": "MatchRequestPacket" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/MatchRequestPacket.java:L6 | neighbors=[MatchRequestPacket.java, .MatchRequestPacket(), .toJson()]
- "packets_matchresultpacket": "MatchResultPacket.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/MatchResultPacket.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, JsonObject, MatchResultPacket]
- "packets_matchresultpacket_matchresultpacket": "MatchResultPacket" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/MatchResultPacket.java:L6 | neighbors=[MatchResultPacket.java, .MatchResultPacket(), .toJson()]
- "papercommandmanager": "PaperCommandManager" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, DeluxeHubPlugin, CustomCommandHandler.java]
- "party_partymanager_partymanager_getpartyleader": ".getPartyLeader()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/PartyManager.java:L47 | neighbors=[PartyManager, .getParty(), .leaveParty()]
- "party_partymanager_partymanager_leaveparty": ".leaveParty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/PartyManager.java:L143 | neighbors=[PartyManager, .disbandParty(), .getPartyLeader()]
- "patterns_gradientpattern_gradientpattern": "GradientPattern" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/GradientPattern.java:L11 | neighbors=[GradientPattern.java, Pattern, .process()]
- "patterns_rainbowpattern_rainbowpattern": "RainbowPattern" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/RainbowPattern.java:L7 | neighbors=[RainbowPattern.java, Pattern, .process()]
- "patterns_solidpattern_solidpattern": "SolidPattern" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/SolidPattern.java:L7 | neighbors=[SolidPattern.java, Pattern, .process()]
- "pinata_pinataconfigmanager_pinataconfigmanager_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L49 | neighbors=[PinataConfigManager, .getConfig(), .toggleEnabled()]
- "pinata_pinataconfigmanager_pinataconfigmanager_pinataconfigmanager": ".PinataConfigManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L20 | neighbors=[PinataConfigManager, .reloadConfig(), .saveDefaultConfig()]
- "pinata_pinataconfigmanager_pinataconfigmanager_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L26 | neighbors=[PinataConfigManager, .getConfig(), .PinataConfigManager()]
- "pinata_pinataconfigmanager_pinataconfigmanager_setpos1": ".setPos1()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L72 | neighbors=[PinataConfigManager, .getConfig(), .saveConfig()]
- "pinata_pinataconfigmanager_pinataconfigmanager_setpos2": ".setPos2()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L80 | neighbors=[PinataConfigManager, .getConfig(), .saveConfig()]
- "pinata_pinataconfigmanager_pinataconfigmanager_setradius": ".setRadius()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L63 | neighbors=[PinataConfigManager, .getConfig(), .saveConfig()]
- "pinata_pinatamanager_pinatamanager_createquestscroll": ".createQuestScroll()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L107 | neighbors=[PinataManager, .precacheItems(), .processHit()]
- "pinata_pinatamanager_pinatamanager_findsafespawn": ".findSafeSpawn()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L198 | neighbors=[PinataManager, .spawnPinata(), .startBoundaryCheck()]
- "pinata_pinatamanager_pinatamanager_pinatamanager": ".PinataManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L48 | neighbors=[PinataManager, .precacheItems(), .startBoundaryCheck()]
- "pinata_pinatamanager_pinatamanager_precacheitems": ".precacheItems()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L93 | neighbors=[PinataManager, .PinataManager(), .createQuestScroll()]
- "pinata_pinatamanager_pinatamanager_spawnpinata": ".spawnPinata()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L122 | neighbors=[PinataManager, .despawnPinata(), .findSafeSpawn()]
- "pinata_pinatamanager_pinatamanager_startboundarycheck": ".startBoundaryCheck()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L58 | neighbors=[PinataManager, .PinataManager(), .findSafeSpawn()]
- "placeholder_bountyexpansion_bountyexpansion_onplaceholderrequest": ".onPlaceholderRequest()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L47 | neighbors=[BountyExpansion, .rank(), .targetName()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_formatcoins": ".formatCoins()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L436 | neighbors=[ComprehensivePlaceholderExpansion, .getPlayerBalance(), .getTopCoinHolder()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getmonthlydonator": ".getMonthlyDonator()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1175 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder(), .triggerBackgroundMonthlyDonatorsRefres…]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_gettopdonator": ".getTopDonator()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1078 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder(), .triggerBackgroundLeaderboardDonatorsRe…]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getvotepartyprogressbar": ".getVotePartyProgressBar()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L864 | neighbors=[ComprehensivePlaceholderExpansion, .getVotePartyStatus(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundleaderboardcoinsrefresh": ".triggerBackgroundLeaderboardCoinsRefresh()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1033 | neighbors=[ComprehensivePlaceholderExpansion, .getTopCoinHolder(), .syncNpcs()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundleaderboarddonatorsrefresh": ".triggerBackgroundLeaderboardDonatorsRefresh()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1127 | neighbors=[ComprehensivePlaceholderExpansion, .getTopDonator(), .syncNpcs()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundleaderboardvotersrefresh": ".triggerBackgroundLeaderboardVotersRefresh()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L943 | neighbors=[ComprehensivePlaceholderExpansion, .getTopVoter(), .syncNpcs()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundmonthlydonatorsrefresh": ".triggerBackgroundMonthlyDonatorsRefresh()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1224 | neighbors=[ComprehensivePlaceholderExpansion, .getMonthlyDonator(), .syncNpcs()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundvotepartyrefresh": ".triggerBackgroundVotePartyRefresh()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L807 | neighbors=[ComprehensivePlaceholderExpansion, .getVotePartyStatus(), .invalidateVotePartyCache()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-065.json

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
