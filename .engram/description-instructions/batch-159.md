# Node Description Batch 160 of 206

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

- "listeners_playerjoinlistener_playerjoinlistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/listeners/PlayerJoinListener.java:L17 | neighbors=[PlayerJoinListener]
- "listeners_playerjoinlistener_playerjoinlistener_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L34 | neighbors=[PlayerJoinListener]
- "listeners_playerjoinlistener_playerjoinlistener_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L49 | neighbors=[PlayerJoinListener]
- "listeners_playerjoinlistener_playerjoinlistener_playerjoinlistener": ".PlayerJoinListener()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L28 | neighbors=[PlayerJoinListener]
- "listeners_playerlistener_playerlistener_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L48 | neighbors=[PlayerListener]
- "listeners_playerlistener_playerlistener_closeinventory": ".closeInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L42 | neighbors=[PlayerListener]
- "listeners_playerlistener_playerlistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L24 | neighbors=[PlayerListener]
- "listeners_playerlistener_playerlistener_onleave": ".onLeave()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L37 | neighbors=[PlayerListener]
- "listeners_playerlistener_playerlistener_onplayermove": ".onPlayerMove()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/PlayerListener.java:L26 | neighbors=[PlayerListener]
- "listeners_playerlistener_playerlistener_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/PlayerListener.java:L18 | neighbors=[PlayerListener]
- "listeners_playerlistener_playerlistener_playerlistener": ".PlayerListener()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L20 | neighbors=[PlayerListener]
- "listeners_playertrackinglistener_playertrackinglistener_playertrackinglistener": ".PlayerTrackingListener()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L23 | neighbors=[PlayerTrackingListener]
- "listeners_protectionlistener_protectionlistener_onbreak": ".onBreak()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ProtectionListener.java:L23 | neighbors=[ProtectionListener]
- "listeners_protectionlistener_protectionlistener_onexplode": ".onExplode()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ProtectionListener.java:L80 | neighbors=[ProtectionListener]
- "listeners_protectionlistener_protectionlistener_onmobspawn": ".onMobSpawn()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ProtectionListener.java:L127 | neighbors=[ProtectionListener]
- "listeners_protectionlistener_protectionlistener_onplace": ".onPlace()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ProtectionListener.java:L59 | neighbors=[ProtectionListener]
- "listeners_protectionlistener_protectionlistener_onweather": ".onWeather()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ProtectionListener.java:L120 | neighbors=[ProtectionListener]
- "listeners_protectionlistener_protectionlistener_protectionlistener": ".ProtectionListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ProtectionListener.java:L19 | neighbors=[ProtectionListener]
- "listeners_serverlistlistener_serverlistlistener_onserverlistping": ".onServerListPing()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ServerListListener.java:L27 | neighbors=[ServerListListener]
- "listeners_serverlistlistener_serverlistlistener_serverlistlistener": ".ServerListListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ServerListListener.java:L23 | neighbors=[ServerListListener]
- "listeners_serverswitchlistener_serverswitchlistener_onpluginmessage": ".onPluginMessage()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L64 | neighbors=[ServerSwitchListener]
- "listeners_serverswitchlistener_serverswitchlistener_onserverpostconnect": ".onServerPostConnect()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L24 | neighbors=[ServerSwitchListener]
- "listeners_serverswitchlistener_serverswitchlistener_serverswitchlistener": ".ServerSwitchListener()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L19 | neighbors=[ServerSwitchListener]
- "listeners_syncmessagelistener_syncmessagelistener_onpluginmessagereceived": ".onPluginMessageReceived()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/SyncMessageListener.java:L21 | neighbors=[SyncMessageListener]
- "listeners_syncmessagelistener_syncmessagelistener_syncmessagelistener": ".SyncMessageListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/SyncMessageListener.java:L17 | neighbors=[SyncMessageListener]
- "listeners_teamlistener_teamlistener_onguiclick": ".onGuiClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamListener.java:L114 | neighbors=[TeamListener]
- "listeners_teamlistener_teamlistener_oninventoryclose": ".onInventoryClose()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamListener.java:L594 | neighbors=[TeamListener]
- "listeners_teamlistener_teamlistener_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamListener.java:L39 | neighbors=[TeamListener]
- "listeners_teamlistener_teamlistener_onpvp": ".onPvp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamListener.java:L55 | neighbors=[TeamListener]
- "listeners_teamlistener_teamlistener_teamlistener": ".TeamListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamListener.java:L46 | neighbors=[TeamListener]
- "listeners_teamlistener_teamlistener_validatename": ".validateName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamListener.java:L89 | neighbors=[TeamListener]
- "listeners_teamstatslistener_teamstatslistener_onblockbreak": ".onBlockBreak()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamStatsListener.java:L23 | neighbors=[TeamStatsListener]
- "listeners_teamstatslistener_teamstatslistener_onblockplace": ".onBlockPlace()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamStatsListener.java:L36 | neighbors=[TeamStatsListener]
- "listeners_teamstatslistener_teamstatslistener_onentitydeath": ".onEntityDeath()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamStatsListener.java:L49 | neighbors=[TeamStatsListener]
- "listeners_teamstatslistener_teamstatslistener_teamstatslistener": ".TeamStatsListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamStatsListener.java:L19 | neighbors=[TeamStatsListener]
- "listeners_teleportlistener_teleportlistener_ondamage": ".onDamage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeleportListener.java:L26 | neighbors=[TeleportListener]
- "listeners_teleportlistener_teleportlistener_ondeath": ".onDeath()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeleportListener.java:L84 | neighbors=[TeleportListener]
- "listeners_teleportlistener_teleportlistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeleportListener.java:L62 | neighbors=[TeleportListener]
- "listeners_teleportlistener_teleportlistener_onrespawn": ".onRespawn()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeleportListener.java:L41 | neighbors=[TeleportListener]
- "listeners_teleportlistener_teleportlistener_onteleport": ".onTeleport()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeleportListener.java:L89 | neighbors=[TeleportListener]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-159.json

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
