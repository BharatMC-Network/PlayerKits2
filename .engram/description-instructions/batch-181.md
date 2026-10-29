# Node Description Batch 182 of 206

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

- "model_teamrole_fromstring": "fromString()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamRole.java:L23 | neighbors=[TeamRole.java]
- "model_teamrole_getweight": "getWeight()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamRole.java:L15 | neighbors=[TeamRole.java]
- "model_teamrole_isatleast": "isAtLeast()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamRole.java:L19 | neighbors=[TeamRole.java]
- "model_teamrole_teamrole": "TeamRole()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamRole.java:L11 | neighbors=[TeamRole.java]
- "moderation_staffproofcommand_staffproofcommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/moderation/StaffProofCommand.java:L44 | neighbors=[StaffProofCommand]
- "moderation_staffproofcommand_staffproofcommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/moderation/StaffProofCommand.java:L144 | neighbors=[StaffProofCommand]
- "moderation_staffproofcommand_staffproofcommand_staffproofcommand": ".StaffProofCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/moderation/StaffProofCommand.java:L35 | neighbors=[StaffProofCommand]
- "moderationmanager": "ModerationManager" | kind=code-symbol | neighbors=[BharatCore]
- "modestats": "ModeStats" | kind=code-symbol | neighbors=[PlayerProfile]
- "module_module_module_getcooldown": ".getCooldown()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L51 | neighbors=[Module]
- "module_module_module_getmoduletype": ".getModuleType()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L63 | neighbors=[Module]
- "module_module_module_indisabledworld": ".inDisabledWorld()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L39 | neighbors=[Module]
- "module_module_module_module": ".Module()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L24 | neighbors=[Module]
- "module_module_module_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L69 | neighbors=[Module]
- "module_module_module_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L67 | neighbors=[Module]
- "module_module_module_setdisabledworlds": ".setDisabledWorlds()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L31 | neighbors=[Module]
- "module_module_module_trycooldown": ".tryCooldown()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L47 | neighbors=[Module]
- "module_modulemanager_modulemanager_getdisabledworlds": ".getDisabledWorlds()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/ModuleManager.java:L117 | neighbors=[ModuleManager]
- "module_modulemanager_modulemanager_getmodule": ".getModule()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/ModuleManager.java:L96 | neighbors=[ModuleManager]
- "module_modulemanager_modulemanager_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/ModuleManager.java:L113 | neighbors=[ModuleManager]
- "module_moduletype": "ModuleType.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/ModuleType.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…]
- "namecolormanager": "NameColorManager" | kind=code-symbol | neighbors=[BharatCore]
- "network_proxymanager_proxymanager_onpluginmessagereceived": ".onPluginMessageReceived()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/network/ProxyManager.java:L44 | neighbors=[ProxyManager]
- "network_proxymanager_proxymanager_proxymanager": ".ProxyManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/network/ProxyManager.java:L16 | neighbors=[ProxyManager]
- "network_proxymanager_proxymanager_sendtoserver": ".sendToServer()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/network/ProxyManager.java:L27 | neighbors=[ProxyManager]
- "nickmanager": "NickManager" | kind=code-symbol | neighbors=[BharatCore]
- "nightvisionmanager": "NightVisionManager" | kind=code-symbol | neighbors=[BharatCore]
- "node_bharatnode_bharatnode_onserverload": ".onServerLoad()" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L285 | neighbors=[BharatNode]
- "offlineplayerjob": "OfflinePlayerJob" | kind=code-symbol | neighbors=[CommandJobManager]
- "packets_arenaconfirmationpacket_arenaconfirmationpacket_arenaconfirmationpacket": ".ArenaConfirmationPacket()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/ArenaConfirmationPacket.java:L12 | neighbors=[ArenaConfirmationPacket]
- "packets_arenaconfirmationpacket_arenaconfirmationpacket_tojson": ".toJson()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/ArenaConfirmationPacket.java:L19 | neighbors=[ArenaConfirmationPacket]
- "packets_matchrequestpacket_matchrequestpacket_matchrequestpacket": ".MatchRequestPacket()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/MatchRequestPacket.java:L17 | neighbors=[MatchRequestPacket]
- "packets_matchrequestpacket_matchrequestpacket_tojson": ".toJson()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/MatchRequestPacket.java:L28 | neighbors=[MatchRequestPacket]
- "packets_matchresultpacket_matchresultpacket_matchresultpacket": ".MatchResultPacket()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/MatchResultPacket.java:L15 | neighbors=[MatchResultPacket]
- "packets_matchresultpacket_matchresultpacket_tojson": ".toJson()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/packets/MatchResultPacket.java:L24 | neighbors=[MatchResultPacket]
- "party_party_party_addmember": ".addMember()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/Party.java:L26 | neighbors=[Party]
- "party_party_party_getleader": ".getLeader()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/Party.java:L18 | neighbors=[Party]
- "party_party_party_getmembers": ".getMembers()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/Party.java:L22 | neighbors=[Party]
- "party_party_party_party": ".Party()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/Party.java:L12 | neighbors=[Party]
- "party_party_party_removemember": ".removeMember()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/Party.java:L30 | neighbors=[Party]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-181.json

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
