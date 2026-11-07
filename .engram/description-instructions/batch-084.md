# Node Description Batch 85 of 118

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

- "jobs_commandjobmanager_playerdata_playerdata": ".PlayerData()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L925 | neighbors=[PlayerData]
- "jobs_orderinfo_orderinfo_getamount": ".getAmount()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L58 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_getcommands": ".getCommands()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L57 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_getitemsdisplay": ".getItemsDisplay()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L29 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_getorderid": ".getOrderId()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L54 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_getplayername": ".getPlayerName()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L55 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_getserver": ".getServer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L56 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_orderinfo": ".OrderInfo()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L17 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_setamount": ".setAmount()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L59 | neighbors=[OrderInfo]
- "joinstate": "JoinState" | kind=code-symbol | neighbors=[JoinResult]
- "jsonobjectbuilder": "JsonObjectBuilder" | kind=code-symbol | neighbors=[MetricsBase]
- "keyfactory": "KeyFactory" | kind=code-symbol | neighbors=[ECDHKeyManager]
- "keypair": "KeyPair" | kind=code-symbol | neighbors=[ECDHKeyManager]
- "keypairgenerator": "KeyPairGenerator" | kind=code-symbol | neighbors=[ECDHKeyManager]
- "kititembannerdata": "KitItemBannerData" | kind=code-symbol | neighbors=[KitItem]
- "kititembookdata": "KitItemBookData" | kind=code-symbol | neighbors=[KitItem]
- "kititemcustommodelcomponentdata": "KitItemCustomModelComponentData" | kind=code-symbol | neighbors=[KitItem]
- "kititemfireworkdata": "KitItemFireworkData" | kind=code-symbol | neighbors=[KitItem]
- "kititempotiondata": "KitItemPotionData" | kind=code-symbol | neighbors=[KitItem]
- "kititemtrimdata": "KitItemTrimData" | kind=code-symbol | neighbors=[KitItem]
- "kitscanner": "KitScanner" | kind=code-symbol | neighbors=[KitSyncManager]
- "kitsmanager": "KitsManager" | kind=code-symbol | neighbors=[PlayerKits2]
- "kitsyncmanager": "KitSyncManager" | kind=code-symbol | neighbors=[BharatSync]
- "lang_langmanager_langmanager_getallmessages": ".getAllMessages()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L137 | neighbors=[LangManager]
- "lang_langmanager_langmanager_getlanguage": ".getLanguage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L93 | neighbors=[LangManager]
- "lang_langmanager_langmanager_has": ".has()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L130 | neighbors=[LangManager]
- "lang_langmanager_langmanager_str": ".str()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L119 | neighbors=[LangManager]
- "listener_combatlistener_combatlistener_combatlistener": ".CombatListener()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L20 | neighbors=[CombatListener]
- "listener_guilistener_guilistener_guilistener": ".GuiListener()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/GuiListener.java:L15 | neighbors=[GuiListener]
- "listener_guilistener_guilistener_onclick": ".onClick()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/GuiListener.java:L19 | neighbors=[GuiListener]
- "listener_guilistener_guilistener_onclose": ".onClose()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/GuiListener.java:L37 | neighbors=[GuiListener]
- "listener_guilistener_guilistener_ondrag": ".onDrag()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/GuiListener.java:L30 | neighbors=[GuiListener]
- "listener_guilistener_guilistener_oninventorydrag": ".onInventoryDrag()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L54 | neighbors=[GuiListener]
- "listener_playerlistener_playerlistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L18 | neighbors=[PlayerListener]
- "listener_playerlistener_playerlistener_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L28 | neighbors=[PlayerListener]
- "listener_playerlistener_playerlistener_playerlistener": ".PlayerListener()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L14 | neighbors=[PlayerListener]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener_diagnosticdisconnectlistener": ".DiagnosticDisconnectListener()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L11 | neighbors=[DiagnosticDisconnectListener]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener_ondisconnectearly": ".onDisconnectEarly()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L15 | neighbors=[DiagnosticDisconnectListener]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener_ondisconnectlate": ".onDisconnectLate()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L23 | neighbors=[DiagnosticDisconnectListener]
- "listeners_donationwebhooklistener_donationwebhooklistener_donationwebhooklistener": ".DonationWebhookListener()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L17 | neighbors=[DonationWebhookListener]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-084.json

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
