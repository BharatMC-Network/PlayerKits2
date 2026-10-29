# Node Description Batch 156 of 206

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

- "kits_kitintegrationmanager_kitresult_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L60 | neighbors=[KitResult]
- "kits_kitintegrationmanager_kitresult_issuccess": ".isSuccess()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L58 | neighbors=[KitResult]
- "kits_kitintegrationmanager_kitresult_kitresult": ".KitResult()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L48 | neighbors=[KitResult]
- "kits_kitintegrationmanager_kitresult_shouldfallback": ".shouldFallback()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L59 | neighbors=[KitResult]
- "kits_kitmanager_kitmanager_getkits": ".getKits()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L46 | neighbors=[KitManager]
- "kits_kitmanager_kitmanager_serializeitems": ".serializeItems()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L281 | neighbors=[KitManager]
- "kitscanner": "KitScanner" | kind=code-symbol | neighbors=[KitSyncManager]
- "kitsmanager": "KitsManager" | kind=code-symbol | neighbors=[PlayerKits2]
- "kitsyncmanager": "KitSyncManager" | kind=code-symbol | neighbors=[BharatSync]
- "knockbackmanager": "KnockbackManager" | kind=code-symbol | neighbors=[BharatPVP]
- "landshelper": "LandsHelper" | kind=code-symbol | neighbors=[FlyManager]
- "landsintegration": "LandsIntegration" | kind=code-symbol | neighbors=[LandsIntegrationHandler]
- "landsintegrationhandler": "LandsIntegrationHandler" | kind=code-symbol | neighbors=[LandsIntegrationManager]
- "lang_langmanager_langmanager_getallmessages": ".getAllMessages()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L137 | neighbors=[LangManager]
- "lang_langmanager_langmanager_getlanguage": ".getLanguage()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L93 | neighbors=[LangManager]
- "lang_langmanager_langmanager_has": ".has()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L130 | neighbors=[LangManager]
- "lang_langmanager_langmanager_str": ".str()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L119 | neighbors=[LangManager]
- "leaderboardentry": "LeaderboardEntry" | kind=code-symbol | neighbors=[BharatPVPExpansion]
- "leaderboardmanager": "LeaderboardManager" | kind=code-symbol | neighbors=[BharatPVP]
- "listener_combatlistener_combatlistener_combatlistener": ".CombatListener()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L20 | neighbors=[CombatListener]
- "listener_guilistener_guilistener_guilistener": ".GuiListener()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L26 | neighbors=[GuiListener]
- "listener_guilistener_guilistener_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/GuiListener.java:L19 | neighbors=[GuiListener]
- "listener_guilistener_guilistener_onclose": ".onClose()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/GuiListener.java:L37 | neighbors=[GuiListener]
- "listener_guilistener_guilistener_ondrag": ".onDrag()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/GuiListener.java:L30 | neighbors=[GuiListener]
- "listener_guilistener_guilistener_oninventorydrag": ".onInventoryDrag()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L54 | neighbors=[GuiListener]
- "listener_playerlistener_playerlistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L18 | neighbors=[PlayerListener]
- "listener_playerlistener_playerlistener_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L28 | neighbors=[PlayerListener]
- "listener_playerlistener_playerlistener_playerlistener": ".PlayerListener()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L14 | neighbors=[PlayerListener]
- "listeners_afkwandlistener_afkwandlistener_afkwandlistener": ".AFKWandListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AFKWandListener.java:L16 | neighbors=[AFKWandListener]
- "listeners_afkwandlistener_afkwandlistener_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AFKWandListener.java:L20 | neighbors=[AFKWandListener]
- "listeners_antiexploitlistener_antiexploitlistener_antiexploitlistener": ".AntiExploitListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L53 | neighbors=[AntiExploitListener]
- "listeners_antiexploitlistener_antiexploitlistener_onblockplace": ".onBlockPlace()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L339 | neighbors=[AntiExploitListener]
- "listeners_antiexploitlistener_antiexploitlistener_onplayerkick": ".onPlayerKick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L539 | neighbors=[AntiExploitListener]
- "listeners_antiexploitlistener_antiexploitlistener_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L525 | neighbors=[AntiExploitListener]
- "listeners_arenaadminlistener_arenaadminlistener_onclick": ".onClick()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ArenaAdminListener.java:L11 | neighbors=[ArenaAdminListener]
- "listeners_bungeechannellistener_bungeechannellistener_addpendingteleport": ".addPendingTeleport()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/BungeeChannelListener.java:L28 | neighbors=[BungeeChannelListener]
- "listeners_bungeechannellistener_bungeechannellistener_bungeechannellistener": ".BungeeChannelListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/BungeeChannelListener.java:L23 | neighbors=[BungeeChannelListener]
- "listeners_bungeechannellistener_bungeechannellistener_connectother": ".connectOther()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/BungeeChannelListener.java:L32 | neighbors=[BungeeChannelListener]
- "listeners_bungeechannellistener_bungeechannellistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/BungeeChannelListener.java:L51 | neighbors=[BungeeChannelListener]
- "listeners_chatinputlistener_chatinputlistener_chatinputlistener": ".ChatInputListener()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/listeners/ChatInputListener.java:L16 | neighbors=[ChatInputListener]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-155.json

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
