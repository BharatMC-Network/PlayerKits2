# Node Description Batch 104 of 206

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

- "model_kitrequirements": "KitRequirements.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitRequirements]
- "model_playerdata": "PlayerData.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, PlayerData]
- "model_playerdata_playerdata_getkitcooldown": ".getKitCooldown()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L79 | neighbors=[PlayerData, .getKit()]
- "model_playerdata_playerdata_getkithasbought": ".getKitHasBought()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L123 | neighbors=[PlayerData, .getKit()]
- "model_playerdata_playerdata_getkitonetime": ".getKitOneTime()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L101 | neighbors=[PlayerData, .getKit()]
- "model_playerdata_playerdata_resetkit": ".resetKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L132 | neighbors=[PlayerData, .getName()]
- "model_playerdata_playerdata_setkitbought": ".setKitBought()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L110 | neighbors=[PlayerData, .getKit()]
- "model_playerdata_playerdata_setkitcooldown": ".setKitCooldown()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L66 | neighbors=[PlayerData, .getKit()]
- "model_playerdata_playerdata_setkitonetime": ".setKitOneTime()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L88 | neighbors=[PlayerData, .getKit()]
- "model_playerdatakit": "PlayerDataKit.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, PlayerDataKit]
- "model_playerprofile_playerprofile_addflytimebank": ".addFlyTimeBank()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L128 | neighbors=[PlayerProfile, .addFlyTimeLimit()]
- "model_playerprofile_playerprofile_addflytimelimit": ".addFlyTimeLimit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L139 | neighbors=[PlayerProfile, .addFlyTimeBank()]
- "model_playerprofile_playerprofile_setflytimebank": ".setFlyTimeBank()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L124 | neighbors=[PlayerProfile, .setFlyTimeLimit()]
- "model_playerprofile_playerprofile_setflytimelimit": ".setFlyTimeLimit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L136 | neighbors=[PlayerProfile, .setFlyTimeBank()]
- "model_team_memberstats": "MemberStats" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L214 | neighbors=[Team.java, .MemberStats()]
- "model_team_team_isadmin": ".isAdmin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L198 | neighbors=[Team, .getRole()]
- "model_team_team_ismoderator": ".isModerator()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L193 | neighbors=[Team, .getRole()]
- "model_teamlevel": "TeamLevel.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, TeamLevel]
- "module_module_module_executeactions": ".executeActions()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L59 | neighbors=[Module, .getPlugin()]
- "module_module_module_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L55 | neighbors=[Module, .getPlugin()]
- "module_modulemanager_modulemanager_registermodule": ".registerModule()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/ModuleManager.java:L100 | neighbors=[ModuleManager, .loadModules()]
- "module_modulemanager_modulemanager_unloadmodules": ".unloadModules()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/ModuleManager.java:L83 | neighbors=[ModuleManager, .loadModules()]
- "movementtracker": "MovementTracker" | kind=code-symbol | neighbors=[BharatRTP.java, BharatRTP]
- "newordermenu": "NewOrderMenu" | kind=code-symbol | neighbors=[ChatInputListener.java, GUIManager]
- "nmsmanager": "NMSManager" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2]
- "node_bharatnode_bharatnode_autoconfigureserver": ".autoConfigureServer()" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L62 | neighbors=[BharatNode, .onEnable()]
- "node_bharatnode_bharatnode_fetchpublicip": ".fetchPublicIp()" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L270 | neighbors=[BharatNode, .loadPluginConfig()]
- "node_bharatnode_bharatnode_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L355 | neighbors=[BharatNode, .loadPluginConfig()]
- "node_bharatnode_bharatnode_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L337 | neighbors=[BharatNode, .sendHeartbeatWithStatus()]
- "node_bharatnode_bharatnode_sendheartbeat": ".sendHeartbeat()" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L293 | neighbors=[BharatNode, .sendHeartbeatWithStatus()]
- "orderdatabase": "OrderDatabase" | kind=code-symbol | neighbors=[BMCOrders.java, BMCOrders]
- "orderlogger": "OrderLogger" | kind=code-symbol | neighbors=[BMCOrders.java, BMCOrders]
- "org": "org" | kind=code-symbol | neighbors=[AntiExploitListener, TeamMenuHolder]
- "party": "Party" | kind=code-symbol | neighbors=[PartyCommand.java, PartyManager]
- "party_party": "Party.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/Party.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Party]
- "party_partymanager_partymanager_disbandparty": ".disbandParty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/PartyManager.java:L33 | neighbors=[PartyManager, .leaveParty()]
- "party_partymanager_partymanager_getparty": ".getParty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/PartyManager.java:L127 | neighbors=[PartyManager, .getPartyLeader()]
- "patterns_gradientpattern": "GradientPattern.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/GradientPattern.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, GradientPattern]
- "patterns_pattern": "Pattern.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/Pattern.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Pattern]
- "patterns_pattern_pattern": "Pattern" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/Pattern.java:L6 | neighbors=[Pattern.java, .process()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-103.json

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
