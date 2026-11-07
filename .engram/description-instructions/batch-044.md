# Node Description Batch 45 of 118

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

- "assets_graceful_server_createhandler": "createHandler()" | kind=code-symbol | source=.agents/skills/node/rules/assets/graceful-server.ts:L11 | neighbors=[graceful-server.ts, main()]
- "assets_graceful_server_main": "main()" | kind=code-symbol | source=.agents/skills/node/rules/assets/graceful-server.ts:L56 | neighbors=[graceful-server.ts, createHandler()]
- "asyncsaver": "AsyncSaver" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync]
- "authcommand": "AuthCommand" | kind=code-symbol | neighbors=[BharatLogin.java, BharatLogin]
- "backendmessagesender": "BackendMessageSender" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync]
- "bharatkeyall": "BharatKeyall" | kind=code-symbol | neighbors=[PlayerJoinListener.java, PlayerJoinListener]
- "bharatloginprovider": "BharatLoginProvider" | kind=code-symbol | neighbors=[BharatLoginAPI, BharatLoginProviderImpl]
- "bharatrtp": "BharatRTP" | kind=code-symbol | neighbors=[PlayerListener.java, PlayerListener]
- "bossbar": "BossBar" | kind=code-symbol | neighbors=[TrackingService.java, TrackingService]
- "bounty_bmcbountyplugin_bmcbountyplugin_registercommands": ".registerCommands()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L100 | neighbors=[BmcBountyPlugin, .onEnable()]
- "bounty_bmcbountyplugin_bmcbountyplugin_registerlisteners": ".registerListeners()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L111 | neighbors=[BmcBountyPlugin, .onEnable()]
- "bounty_bmcbountyplugin_bmcbountyplugin_registerplaceholderapi": ".registerPlaceholderApi()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L117 | neighbors=[BmcBountyPlugin, .onEnable()]
- "broadcast_broadcastmanager_broadcastmanager_broadcastcachedevent": ".broadcastCachedEvent()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L242 | neighbors=[BroadcastManager, .startAutoBroadcast()]
- "broadcast_broadcastmanager_broadcastmanager_broadcastevent": ".broadcastEvent()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L211 | neighbors=[BroadcastManager, .saveEventsToFile()]
- "broadcast_broadcastmanager_broadcastmanager_cleareventcache": ".clearEventCache()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L55 | neighbors=[BroadcastManager, .saveEventsToFile()]
- "broadcast_broadcastmanager_broadcastmanager_syncevent": ".syncEvent()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L44 | neighbors=[BroadcastManager, .saveEventsToFile()]
- "bytetomessagedecoder": "ByteToMessageDecoder" | kind=code-symbol | neighbors=[MinecraftFrameDecoder.java, MinecraftFrameDecoder]
- "cacheddata": "CachedData" | kind=code-symbol | neighbors=[ComprehensivePlaceholderExpansion, PlaceholderManager]
- "channelidentifier": "ChannelIdentifier" | kind=code-symbol | neighbors=[BharatSyncVelocity.java, BharatSyncVelocity]
- "channelinboundhandleradapter": "ChannelInboundHandlerAdapter" | kind=code-symbol | neighbors=[EmbeddedAuthSession.java, EmbeddedAuthSession]
- "channelinitializer": "ChannelInitializer" | kind=code-symbol | neighbors=[EmbeddedAuthChannelInitializer.java, EmbeddedAuthChannelInitializer]
- "cluster_clustercoordinator_clustercoordinator_startheartbeat": ".startHeartbeat()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L89 | neighbors=[ClusterCoordinator, .start()]
- "cluster_clustercoordinator_clustercoordinator_startpubsublistener": ".startPubSubListener()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L112 | neighbors=[ClusterCoordinator, .start()]
- "coinflip_coinflipplugin_coinflipplugin_getscheduler": ".getScheduler()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L138 | neighbors=[CoinFlipPlugin, .onEnable()]
- "coinflip_coinflipplugin_coinflipplugin_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L25 | neighbors=[CoinFlipPlugin, .getScheduler()]
- "coinflipapi": "CoinFlipApi" | kind=code-symbol | neighbors=[CoinFlipPlugin.java, CoinFlipPlugin]
- "coinflipstatus": "CoinFlipStatus" | kind=code-symbol | neighbors=[CoinFlip, CoinFlipManager.java]
- "command_authcommand_authcommand_handledebugtoggle": ".handleDebugToggle()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1087 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforceantivpn": ".handleForceAntiVpn()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L877 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcechangeemail": ".handleForceChangeEmail()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L612 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcedestroysession": ".handleForceDestroySession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L720 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcehistory": ".handleForceHistory()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L733 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcekick": ".handleForceKick()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L769 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcestartsession": ".handleForceStartSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L709 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforceunwhitelist": ".handleForceUnwhitelist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L820 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcevpnwhitelist": ".handleForceVpnWhitelist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L916 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcewhitelist": ".handleForceWhitelist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L786 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcewhitelistinfo": ".handleForceWhitelistInfo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L829 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcewhitelistlist": ".handleForceWhitelistList()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L849 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleinfo": ".handleInfo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L319 | neighbors=[AuthCommand, .execute()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-044.json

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
