# Node Description Batch 110 of 206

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

- "service_coinflipmanager_coinflipmanager_replace": ".replace()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L439 | neighbors=[CoinFlipManager, .finish()]
- "service_coinflipmanager_coinflipmanager_writeflip": ".writeFlip()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L426 | neighbors=[CoinFlipManager, .saveActiveFlips()]
- "service_coinflipmanager_joinresult_failed": ".failed()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L485 | neighbors=[.reserveForJoin(), JoinResult]
- "service_coinflipmanager_joinresult_insufficientfunds": ".insufficientFunds()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L481 | neighbors=[.reserveForJoin(), JoinResult]
- "service_coinflipmanager_joinresult_joined": ".joined()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L469 | neighbors=[.reserveForJoin(), JoinResult]
- "service_coinflipmanager_joinresult_oncooldown": ".onCooldown()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L489 | neighbors=[.reserveForJoin(), JoinResult]
- "service_coinflipmanager_joinresult_owncoinflip": ".ownCoinFlip()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L477 | neighbors=[.reserveForJoin(), JoinResult]
- "service_coinflipmanager_joinresult_unavailable": ".unavailable()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L473 | neighbors=[.reserveForJoin(), JoinResult]
- "service_trackingservice_trackingservice_removebar": ".removeBar()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L85 | neighbors=[TrackingService, .tick()]
- "service_trackingservice_trackingservice_start": ".start()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L29 | neighbors=[TrackingService, .stop()]
- "service_trackingservice_trackingservice_stop": ".stop()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L34 | neighbors=[TrackingService, .start()]
- "service_trackingservice_trackingservice_tick": ".tick()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L52 | neighbors=[TrackingService, .removeBar()]
- "settings": "Settings" | kind=code-symbol | neighbors=[ConfigManager, BountyService.java]
- "shardshopmanager": "ShardShopManager" | kind=code-symbol | neighbors=[BharatCore, ShardShopMenu.java]
- "slimeloader": "SlimeLoader" | kind=code-symbol | neighbors=[MapManager.java, MapManager]
- "slimeplugin": "SlimePlugin" | kind=code-symbol | neighbors=[MapManager.java, MapManager]
- "slimeworld": "SlimeWorld" | kind=code-symbol | neighbors=[MapManager.java, MapManager]
- "social_bharatmcsocial_bharatmcsocial_onproxyinitialize": ".onProxyInitialize()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L83 | neighbors=[BharatMCSocial, .registerCommands()]
- "social_bharatmcsocial_bharatmcsocial_registercommands": ".registerCommands()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L186 | neighbors=[BharatMCSocial, .onProxyInitialize()]
- "socialstreamconsumer": "SocialStreamConsumer" | kind=code-symbol | neighbors=[BharatMCSocial.java, BharatMCSocial]
- "socialwebsocketclient": "SocialWebSocketClient" | kind=code-symbol | neighbors=[BharatMCSocial.java, BharatMCSocial]
- "spectate_spectatemanager_spectatemanager_cleanupmatchspectators": ".cleanupMatchSpectators()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/spectate/SpectateManager.java:L66 | neighbors=[SpectateManager, .stopSpectating()]
- "spectate_spectatemanager_spectatemanager_stopspectating": ".stopSpectating()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/spectate/SpectateManager.java:L51 | neighbors=[SpectateManager, .cleanupMatchSpectators()]
- "spectatemanager": "SpectateManager" | kind=code-symbol | neighbors=[BharatCore, BharatPVP]
- "status": "Status" | kind=code-symbol | neighbors=[PlayerResolution, Order]
- "status_pluginstatus": "PluginStatus.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, PluginStatus]
- "storage_orderdatabase_orderdatabase_close": ".close()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L254 | neighbors=[OrderDatabase, .initializeConnection()]
- "storage_orderdatabase_orderdatabase_deleteorder": ".deleteOrder()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L195 | neighbors=[OrderDatabase, .getConnection()]
- "storage_orderdatabase_orderdatabase_loadallactive": ".loadAllActive()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L206 | neighbors=[OrderDatabase, .loadWithQuery()]
- "storage_orderdatabase_orderdatabase_saveorder": ".saveOrder()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L134 | neighbors=[OrderDatabase, .getConnection()]
- "storage_orderdatabase_orderdatabase_updateorder": ".updateOrder()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L181 | neighbors=[OrderDatabase, .getConnection()]
- "store_storemessagemanager_storemessagemanager_getprefix": ".getPrefix()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreMessageManager.java:L39 | neighbors=[StoreMessageManager, .send()]
- "store_storemessagemanager_storemessagemanager_getstringlist": ".getStringList()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreMessageManager.java:L47 | neighbors=[StoreMessageManager, .send()]
- "store_storemessagemanager_storemessagemanager_load": ".load()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreMessageManager.java:L31 | neighbors=[StoreMessageManager, .StoreMessageManager()]
- "store_storemessagemanager_storemessagemanager_sendformattedline": ".sendFormattedLine()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreMessageManager.java:L70 | neighbors=[StoreMessageManager, .send()]
- "store_storemessagemanager_storemessagemanager_storemessagemanager": ".StoreMessageManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreMessageManager.java:L26 | neighbors=[StoreMessageManager, .load()]
- "store_storemodule_storemodule_handleadminmodify": ".handleAdminModify()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L285 | neighbors=[StoreModule, .onCommand()]
- "store_storemodule_storemodule_handlepay": ".handlePay()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L191 | neighbors=[StoreModule, .onCommand()]
- "store_storemodule_storemodule_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L71 | neighbors=[StoreModule, .handlePinata()]
- "store_storemodule_storemodule_reload": ".reload()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L39 | neighbors=[StoreModule, .StoreModule()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-109.json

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
