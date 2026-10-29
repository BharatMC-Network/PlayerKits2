# Node Description Batch 140 of 206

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

- "database_mysqlconnection_mysqlconnection_mysqlconnection": ".MySQLConnection()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L24 | neighbors=[MySQLConnection]
- "database_mysqlconnection_mysqlconnection_resetkit": ".resetKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L209 | neighbors=[MySQLConnection]
- "database_mysqlconnection_mysqlconnection_updatekit": ".updateKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L172 | neighbors=[MySQLConnection]
- "database_mysqlconnection_mysqlconnection_updateplayername": ".updatePlayerName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L153 | neighbors=[MySQLConnection]
- "database_redismanager_redismanager_getsessionexpiryseconds": ".getSessionExpirySeconds()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L262 | neighbors=[RedisManager]
- "database_redismanager_redismanager_redismanager": ".RedisManager()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L51 | neighbors=[RedisManager]
- "database_redismanager_redismanager_setsessionexpiryseconds": ".setSessionExpirySeconds()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L258 | neighbors=[RedisManager]
- "dependencies_metrics_advancedbarchart_advancedbarchart": ".AdvancedBarChart()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L549 | neighbors=[AdvancedBarChart]
- "dependencies_metrics_advancedpie_advancedpie": ".AdvancedPie()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L659 | neighbors=[AdvancedPie]
- "dependencies_metrics_customchart_customchart": ".CustomChart()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L439 | neighbors=[CustomChart]
- "dependencies_metrics_customchart_getchartdata": ".getChartData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L466 | neighbors=[CustomChart]
- "dependencies_metrics_drilldownpie_drilldownpie": ".DrilldownPie()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L505 | neighbors=[DrilldownPie]
- "dependencies_metrics_jsonobject_jsonobject": ".JsonObject()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L910 | neighbors=[JsonObject]
- "dependencies_metrics_jsonobjectbuilder_jsonobjectbuilder": ".JsonObjectBuilder()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L727 | neighbors=[JsonObjectBuilder]
- "dependencies_metrics_metrics_addcustomchart": ".addCustomChart()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L153 | neighbors=[Metrics]
- "dependencies_metrics_metrics_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L144 | neighbors=[Metrics]
- "dependencies_metrics_metricsbase_addcustomchart": ".addCustomChart()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L299 | neighbors=[MetricsBase]
- "dependencies_metrics_metricsbase_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L303 | neighbors=[MetricsBase]
- "dependencies_metrics_multilinechart_multilinechart": ".MultiLineChart()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L619 | neighbors=[MultiLineChart]
- "dependencies_metrics_simplebarchart_simplebarchart": ".SimpleBarChart()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L589 | neighbors=[SimpleBarChart]
- "dependencies_metrics_simplepie_simplepie": ".SimplePie()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L699 | neighbors=[SimplePie]
- "dependencies_metrics_singlelinechart_singlelinechart": ".SingleLineChart()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L479 | neighbors=[SingleLineChart]
- "dependencymanager": "DependencyManager" | kind=code-symbol | neighbors=[PlayerKits2]
- "diagnosticdisconnectlistener": "DiagnosticDisconnectListener" | kind=code-symbol | neighbors=[BharatLogin]
- "discord_bot_index_client": "client" | kind=code-symbol | source=Plugins/bharatmc-login/discord-bot/index.js:L6 | neighbors=[index.js]
- "discord_bot_index_client_gatewayintentbits_actionrowbuilder_buttonbuilder_buttonstyle": "{ Client, GatewayIntentBits, ActionRowBuilder, ButtonBuilder, ButtonStyle }" | kind=code-symbol | source=Plugins/bharatmc-login/discord-bot/index.js:L1 | neighbors=[index.js]
- "discord_bot_index_config": "config" | kind=code-symbol | source=Plugins/bharatmc-login/discord-bot/index.js:L3 | neighbors=[index.js]
- "discord_bot_index_redis": "Redis" | kind=code-symbol | source=Plugins/bharatmc-login/discord-bot/index.js:L2 | neighbors=[index.js]
- "discord_bot_index_sub": "sub" | kind=code-symbol | source=Plugins/bharatmc-login/discord-bot/index.js:L14 | neighbors=[index.js]
- "donation_donationmanager_donationmanager_donationmanager": ".DonationManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/donation/DonationManager.java:L19 | neighbors=[DonationManager]
- "donations_donationmanager_donationmanager_donationmanager": ".DonationManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/donations/DonationManager.java:L21 | neighbors=[DonationManager]
- "duelrequest": "DuelRequest" | kind=code-symbol | neighbors=[DuelRequestManager]
- "duelrequestmanager": "DuelRequestManager" | kind=code-symbol | neighbors=[BharatPVP]
- "economy_economyhook_economyhook_deposit": ".deposit()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/economy/EconomyHook.java:L68 | neighbors=[EconomyHook]
- "economy_economyhook_economyhook_economyhook": ".EconomyHook()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/economy/EconomyHook.java:L18 | neighbors=[EconomyHook]
- "economy_economyhook_economyhook_has": ".has()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/economy/EconomyHook.java:L41 | neighbors=[EconomyHook]
- "economy_economyhook_economyhook_setup": ".setup()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/economy/EconomyHook.java:L22 | neighbors=[EconomyHook]
- "economy_economyhook_economyhook_withdraw": ".withdraw()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/economy/EconomyHook.java:L54 | neighbors=[EconomyHook]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_inventoryeditactionseditmanager": ".InventoryEditActionsEditManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L26 | neighbors=[InventoryEditActionsEditManager]
- "edit_inventoryeditactionsmanager_inventoryeditactionsmanager_getinventoryeditactionseditmanager": ".getInventoryEditActionsEditManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L162 | neighbors=[InventoryEditActionsManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-139.json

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
