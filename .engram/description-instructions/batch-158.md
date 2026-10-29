# Node Description Batch 159 of 206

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

- "listeners_jaillistener_jaillistener_ondrop": ".onDrop()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L73 | neighbors=[JailListener]
- "listeners_jaillistener_jaillistener_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L130 | neighbors=[JailListener]
- "listeners_jaillistener_jaillistener_onpickup": ".onPickup()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L80 | neighbors=[JailListener]
- "listeners_jaillistener_jaillistener_onteleport": ".onTeleport()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L48 | neighbors=[JailListener]
- "listeners_jaillistener_jaillistener_onvehicleenter": ".onVehicleEnter()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L89 | neighbors=[JailListener]
- "listeners_joinleavelistener_joinleavelistener_joinleavelistener": ".JoinLeaveListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L31 | neighbors=[JoinLeaveListener]
- "listeners_joinleavelistener_joinleavelistener_onasyncprelogin": ".onAsyncPreLogin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L35 | neighbors=[JoinLeaveListener]
- "listeners_joinleavelistener_joinleavelistener_onworldchange": ".onWorldChange()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L443 | neighbors=[JoinLeaveListener]
- "listeners_killeffectlistener_killeffectlistener_killeffectlistener": ".KillEffectListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KillEffectListener.java:L14 | neighbors=[KillEffectListener]
- "listeners_kiteditorlistener_kiteditorlistener_kiteditorlistener": ".KitEditorListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KitEditorListener.java:L17 | neighbors=[KitEditorListener]
- "listeners_knockbacklistener_knockbacklistener_knockbacklistener": ".KnockbackListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KnockbackListener.java:L14 | neighbors=[KnockbackListener]
- "listeners_knockbacklistener_knockbacklistener_oncombat": ".onCombat()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KnockbackListener.java:L18 | neighbors=[KnockbackListener]
- "listeners_menulistener_menulistener_menulistener": ".MenuListener()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/listeners/MenuListener.java:L18 | neighbors=[MenuListener]
- "listeners_menulistener_menulistener_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/MenuListener.java:L13 | neighbors=[MenuListener]
- "listeners_menulistener_menulistener_onclose": ".onClose()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/MenuListener.java:L44 | neighbors=[MenuListener]
- "listeners_menulistener_menulistener_ondrag": ".onDrag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/MenuListener.java:L29 | neighbors=[MenuListener]
- "listeners_menulistener_menulistener_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/listeners/MenuListener.java:L22 | neighbors=[MenuListener]
- "listeners_menulistener_menulistener_oninventorydrag": ".onInventoryDrag()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/listeners/MenuListener.java:L46 | neighbors=[MenuListener]
- "listeners_menulistener_menulistener_onplayerinteract": ".onPlayerInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/MenuListener.java:L63 | neighbors=[MenuListener]
- "listeners_nicklistener_nicklistener_nicklistener": ".NickListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/NickListener.java:L13 | neighbors=[NickListener]
- "listeners_nicklistener_nicklistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/NickListener.java:L17 | neighbors=[NickListener]
- "listeners_nicklistener_nicklistener_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/NickListener.java:L27 | neighbors=[NickListener]
- "listeners_otherlistener_otherlistener_fireworkdamage": ".fireworkDamage()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/OtherListener.java:L12 | neighbors=[OtherListener]
- "listeners_pearlcooldownlistener_pearlcooldownlistener_onpearlthrow": ".onPearlThrow()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PearlCooldownListener.java:L28 | neighbors=[PearlCooldownListener]
- "listeners_pearlcooldownlistener_pearlcooldownlistener_pearlcooldownlistener": ".PearlCooldownListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PearlCooldownListener.java:L24 | neighbors=[PearlCooldownListener]
- "listeners_pearlpedalhandler_flightstate_flightstate": ".FlightState()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L519 | neighbors=[FlightState]
- "listeners_pearlpedalhandler_pearlpedalhandler_pearlpedalhandler": ".PearlPedalHandler()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L70 | neighbors=[PearlPedalHandler]
- "listeners_pearlpedalhandler_pendingthrow_pendingthrow": ".PendingThrow()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L503 | neighbors=[PendingThrow]
- "listeners_pearlpedalhandler_useresult_useresult": ".UseResult()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L482 | neighbors=[UseResult]
- "listeners_pearlprotectionlistener_pearlprotectionlistener_onpearl": ".onPearl()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PearlProtectionListener.java:L20 | neighbors=[PearlProtectionListener]
- "listeners_pearlprotectionlistener_pearlprotectionlistener_pearlprotectionlistener": ".PearlProtectionListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PearlProtectionListener.java:L16 | neighbors=[PearlProtectionListener]
- "listeners_playerconnectionlistener_playerconnectionlistener_ondisconnect": ".onDisconnect()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/listeners/PlayerConnectionListener.java:L137 | neighbors=[PlayerConnectionListener]
- "listeners_playerconnectionlistener_playerconnectionlistener_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerConnectionListener.java:L146 | neighbors=[PlayerConnectionListener]
- "listeners_playerconnectionlistener_playerconnectionlistener_onpostlogin": ".onPostLogin()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/listeners/PlayerConnectionListener.java:L60 | neighbors=[PlayerConnectionListener]
- "listeners_playerconnectionlistener_playerconnectionlistener_onprelogin": ".onPreLogin()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerConnectionListener.java:L18 | neighbors=[PlayerConnectionListener]
- "listeners_playerconnectionlistener_playerconnectionlistener_onserverswitch": ".onServerSwitch()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/listeners/PlayerConnectionListener.java:L126 | neighbors=[PlayerConnectionListener]
- "listeners_playerconnectionlistener_playerconnectionlistener_playerconnectionlistener": ".PlayerConnectionListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerConnectionListener.java:L14 | neighbors=[PlayerConnectionListener]
- "listeners_playerinteractionlistener_playerinteractionlistener_onrightclickplayer": ".onRightClickPlayer()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerInteractionListener.java:L19 | neighbors=[PlayerInteractionListener]
- "listeners_playerinteractionlistener_playerinteractionlistener_playerinteractionlistener": ".PlayerInteractionListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerInteractionListener.java:L15 | neighbors=[PlayerInteractionListener]
- "listeners_playerjoinlistener_playerjoinlistener_isapicallallowed": ".isApiCallAllowed()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L72 | neighbors=[PlayerJoinListener]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-158.json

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
