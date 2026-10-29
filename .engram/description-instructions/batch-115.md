# Node Description Batch 116 of 206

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

- "world_buildmode_buildmode_removeplayer": ".removePlayer()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/BuildMode.java:L124 | neighbors=[BuildMode, .PlayerQuit()]
- "world_lobbyspawn_lobbyspawn_getlocation": ".getLocation()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/LobbySpawn.java:L39 | neighbors=[LobbySpawn, .onPlayerRespawn()]
- "world_lobbyspawn_lobbyspawn_onplayerrespawn": ".onPlayerRespawn()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/LobbySpawn.java:L63 | neighbors=[LobbySpawn, .getLocation()]
- "world_worldprotect_worldprotect_onarmorstandinteract": ".onArmorStandInteract()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L163 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onblockbreak": ".onBlockBreak()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L178 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onblockinteract": ".onBlockInteract()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L216 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onblockplace": ".onBlockPlace()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L190 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onboatinteract": ".onBoatInteract()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L555 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onentityinteract": ".onEntityInteract()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L512 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onfirespread": ".onFireSpread()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L256 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onitemframedamage": ".onItemFrameDamage()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L527 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onminecartinteraction": ".onMinecartInteraction()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L604 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onminecartplacement": ".onMinecartPlacement()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L623 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onplayerboatinteraction": ".onPlayerBoatInteraction()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L571 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onplayerdropevent": ".onPlayerDropEvent()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L294 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onplayerpickupevent": ".onPlayerPickupEvent()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L315 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onsignchange": ".onSignChange()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L154 | neighbors=[WorldProtect, .canBypass()]
- "world_worldprotect_worldprotect_onvehiclebreak": ".onVehicleBreak()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L586 | neighbors=[WorldProtect, .canBypass()]
- "zonemanager": "ZoneManager" | kind=code-symbol | neighbors=[BharatRTP.java, BharatRTP]
- "zoneportalmanager": "ZonePortalManager" | kind=code-symbol | neighbors=[BharatRTP.java, BharatRTP]
- "action_action_action_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/Action.java:L10 | neighbors=[Action]
- "action_action_action_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/Action.java:L8 | neighbors=[Action]
- "action_actionmanager_actionmanager_executeactions": ".executeActions()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/ActionManager.java:L46 | neighbors=[ActionManager]
- "actionbar_actionbarapi_actionbarapi_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/libs/actionbar/ActionBarAPI.java:L21 | neighbors=[ActionBarAPI]
- "actions_actionbaraction_actionbaraction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ActionbarAction.java:L16 | neighbors=[ActionbarAction]
- "actions_actionbaraction_actionbaraction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ActionbarAction.java:L11 | neighbors=[ActionbarAction]
- "actions_broadcastmessageaction_broadcastmessageaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/BroadcastMessageAction.java:L16 | neighbors=[BroadcastMessageAction]
- "actions_broadcastmessageaction_broadcastmessageaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/BroadcastMessageAction.java:L11 | neighbors=[BroadcastMessageAction]
- "actions_closeinventoryaction_closeinventoryaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/CloseInventoryAction.java:L14 | neighbors=[CloseInventoryAction]
- "actions_closeinventoryaction_closeinventoryaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/CloseInventoryAction.java:L9 | neighbors=[CloseInventoryAction]
- "actions_commandaction_commandaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/CommandAction.java:L14 | neighbors=[CommandAction]
- "actions_commandaction_commandaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/CommandAction.java:L9 | neighbors=[CommandAction]
- "actions_consolecommandaction_consolecommandaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ConsoleCommandAction.java:L15 | neighbors=[ConsoleCommandAction]
- "actions_consolecommandaction_consolecommandaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ConsoleCommandAction.java:L10 | neighbors=[ConsoleCommandAction]
- "actions_gamemodeaction_gamemodeaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/GamemodeAction.java:L16 | neighbors=[GamemodeAction]
- "actions_gamemodeaction_gamemodeaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/GamemodeAction.java:L11 | neighbors=[GamemodeAction]
- "actions_menuaction_menuaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/MenuAction.java:L15 | neighbors=[MenuAction]
- "actions_menuaction_menuaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/MenuAction.java:L10 | neighbors=[MenuAction]
- "actions_messageaction_messageaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/MessageAction.java:L15 | neighbors=[MessageAction]
- "actions_messageaction_messageaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/MessageAction.java:L10 | neighbors=[MessageAction]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-115.json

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
