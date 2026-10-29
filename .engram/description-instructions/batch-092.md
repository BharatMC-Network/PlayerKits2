# Node Description Batch 93 of 206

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

- "kits_kitmanager_kitmanager_loadkits": ".loadKits()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L23 | neighbors=[KitManager, .KitManager()]
- "kits_playerkits2hook_playerkits2hook_getkitnames": ".getKitNames()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/PlayerKits2Hook.java:L98 | neighbors=[PlayerKits2Hook, .isEnabled()]
- "kits_playerkits2hook_playerkits2hook_givekit": ".giveKit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/PlayerKits2Hook.java:L77 | neighbors=[PlayerKits2Hook, .isEnabled()]
- "kits_playerkits2hook_playerkits2hook_playerkits2hook": ".PlayerKits2Hook()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/PlayerKits2Hook.java:L32 | neighbors=[PlayerKits2Hook, .initialize()]
- "kitsconfigmanager": "KitsConfigManager" | kind=code-symbol | neighbors=[ConfigsManager, MigrationManager.java]
- "lang_langmanager_langmanager_exportresource": ".exportResource()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L167 | neighbors=[LangManager, .load()]
- "lang_langmanager_langmanager_flatten": ".flatten()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L151 | neighbors=[LangManager, .load()]
- "lang_langmanager_langmanager_get": ".get()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L101 | neighbors=[LangManager, .leg()]
- "lang_langmanager_langmanager_langmanager": ".LangManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L38 | neighbors=[LangManager, .resolveLang()]
- "lang_langmanager_langmanager_raw": ".raw()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L111 | neighbors=[LangManager, .leg()]
- "lang_langmanager_langmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L83 | neighbors=[LangManager, .load()]
- "listener_combatlistener_combatlistener_asplayer": ".asPlayer()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L59 | neighbors=[CombatListener, .onDamage()]
- "listener_combatlistener_combatlistener_ondeath": ".onDeath()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L34 | neighbors=[CombatListener, .key()]
- "listener_guilistener_guilistener_handleconfirmclick": ".handleConfirmClick()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L108 | neighbors=[GuiListener, .onInventoryClick()]
- "listener_guilistener_guilistener_handlemainclick": ".handleMainClick()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L61 | neighbors=[GuiListener, .onInventoryClick()]
- "listeners_antiexploitlistener_antiexploitlistener_onasynctabcomplete": ".onAsyncTabComplete()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L157 | neighbors=[AntiExploitListener, .isGlobalEnabled()]
- "listeners_antiexploitlistener_antiexploitlistener_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L175 | neighbors=[AntiExploitListener, .isGlobalEnabled()]
- "listeners_chatinputlistener_chatinputlistener_onchat": ".onChat()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/listeners/ChatInputListener.java:L20 | neighbors=[ChatInputListener, .parseNumber()]
- "listeners_chatinputlistener_chatinputlistener_parsenumber": ".parseNumber()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/listeners/ChatInputListener.java:L78 | neighbors=[ChatInputListener, .onChat()]
- "listeners_chatlistener_applyemojistostring": "applyEmojisToString()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L404 | neighbors=[ChatListener.java, .onAsyncChat()]
- "listeners_chatlistener_chatlistener_applyemojistostring": ".applyEmojisToString()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L409 | neighbors=[ChatListener, .onAsyncChat()]
- "listeners_chatlistener_chatlistener_applyitemlink": ".applyItemLink()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L275 | neighbors=[ChatListener, .onAsyncChat()]
- "listeners_combatlistener_combatlistener_oncombatdamage": ".onCombatDamage()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L75 | neighbors=[CombatListener, .updateHealthTint()]
- "listeners_combatlistener_combatlistener_onheal": ".onHeal()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L88 | neighbors=[CombatListener, .updateHealthTint()]
- "listeners_combatlistener_combatlistener_onmove": ".onMove()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L100 | neighbors=[CombatListener, .isPvpAllowedAt()]
- "listeners_combatlistener_combatlistener_onteleport": ".onTeleport()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L162 | neighbors=[CombatListener, .isPvpAllowedAt()]
- "listeners_donationwebhooklistener_donationwebhooklistener_onservercommand": ".onServerCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L25 | neighbors=[DonationWebhookListener, .processDonationWebhook()]
- "listeners_donationwebhooklistener_donationwebhooklistener_processdonationwebhook": ".processDonationWebhook()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L47 | neighbors=[DonationWebhookListener, .onServerCommand()]
- "listeners_guilistener_guilistener_getguititle": ".getGuiTitle()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/GuiListener.java:L48 | neighbors=[GuiListener, .onInventoryClick()]
- "listeners_guilistener_guilistener_handleconfirmguiclick": ".handleConfirmGuiClick()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/GuiListener.java:L177 | neighbors=[GuiListener, .onInventoryClick()]
- "listeners_guilistener_guilistener_handlequeueguiclick": ".handleQueueGuiClick()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/GuiListener.java:L143 | neighbors=[GuiListener, .onInventoryClick()]
- "listeners_guilistener_guilistener_handlertpguiclick": ".handleRtpGuiClick()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/GuiListener.java:L54 | neighbors=[GuiListener, .onInventoryClick()]
- "listeners_joinleavelistener_joinleavelistener_checkplayerpermissionorgroup": ".checkPlayerPermissionOrGroup()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L513 | neighbors=[JoinLeaveListener, .getGroupMessage()]
- "listeners_joinleavelistener_joinleavelistener_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L301 | neighbors=[JoinLeaveListener, .getGroupMessage()]
- "listeners_joinleavelistener_joinleavelistener_sendheadwelcome": ".sendHeadWelcome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L369 | neighbors=[JoinLeaveListener, .onJoin()]
- "listeners_joinleavelistener_joinleavelistener_updatetabname": ".updateTabName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L461 | neighbors=[JoinLeaveListener, .onJoin()]
- "listeners_killeffectlistener_killeffectlistener_applykilleffect": ".applyKillEffect()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KillEffectListener.java:L50 | neighbors=[KillEffectListener, .onDeath()]
- "listeners_killeffectlistener_killeffectlistener_getkillmessage": ".getKillMessage()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KillEffectListener.java:L40 | neighbors=[KillEffectListener, .onDeath()]
- "listeners_kiteditorlistener_kiteditorlistener_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KitEditorListener.java:L21 | neighbors=[KitEditorListener, .saveKit()]
- "listeners_kiteditorlistener_kiteditorlistener_savekit": ".saveKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KitEditorListener.java:L33 | neighbors=[KitEditorListener, .onInteract()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-092.json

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
