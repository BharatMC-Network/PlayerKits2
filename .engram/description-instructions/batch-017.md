# Node Description Batch 18 of 118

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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "api_coinflipapi_coinflipapi": "CoinFlipApi" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/api/CoinFlipApi.java:L10 | neighbors=[CoinFlipApi.java, .CoinFlipApi(), .getActiveCoinFlips(), .getCoinFlip(), CoinFlipManager]
- "channel": "Channel" | kind=code-symbol | neighbors=[EmbeddedAuthChannelInitializer.java, EmbeddedAuthServer.java, EmbeddedAuthServer, EmbeddedAuthSession.java, EmbeddedAuthSession]
- "color": "Color" | kind=code-symbol | neighbors=[KitItemManager.java, AuthScene, GenerateDiagnosticImage.java, MapPalette.java, OtherUtils.java]
- "command_bountycommand_bountycommand_use": ".use()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L207 | neighbors=[BountyCommand, .add(), .onCommand(), .search(), .track()]
- "command_usercommandrouter": "UserCommandRouter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L1 | neighbors=[BharatLogin, UserCommandRouter, SimpleCommand, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "commands_bmccommand_bmccommand_notifyplayercoinchange": ".notifyPlayerCoinChange()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L988 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins(), .createPlaceholders(), .parseBalanceFromResponse()]
- "commands_bmccommand_bmccommand_updateplayerdataandtab": ".updatePlayerDataAndTab()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1609 | neighbors=[BMCCommand, .handleGiveCoins(), .handlePayCommand(), .handleTakeCoins(), .clearAllPlaceholderCaches()]
- "commands_mailcommand_mailcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L23 | neighbors=[MailCommand, .handleClear(), .handleInbox(), .handleSend(), .sendHelp()]
- "commands_votecommand_votecommand": "VoteCommand" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/VoteCommand.java:L17 | neighbors=[VoteCommand.java, BharatSync, CommandExecutor, .onCommand(), .VoteCommand()]
- "commit:repo:github.com/brdshado/BharatMC@17b125fb7f68631df3be432b1119abd83823f615": "17b125f feat: timezone from config, 5s heartbeat, session DB persistence, per-p…" | kind=Commit | source=git | neighbors=[BharatMC, 80ab7ec Fix debug mode parsing for bool…, 4b8bdbb Fix: Add active players to anal…, PlayerTrackingListener.java, ServerAnalyticsTask.java]
- "commit:repo:github.com/brdshado/BharatMC@404265d7013e2e3c1958b0a92b2a961ce83f9502": "404265d feat(diagnostics): add DiagnosticDisconnectListener and activate Phase …" | kind=Commit | source=git | neighbors=[BharatMC, 419b270 fix(login): pause 24h cracked s…, 5287c3b fix(telemetry): re-add Disconne…, DiagnosticDisconnectListener.java, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@41123c8a9addcb0dcf97a09c4577544e6bedee05": "41123c8 fix(embedded): fix LoginStart buffer offset and write via full channel …" | kind=Commit | source=git | neighbors=[BharatMC, b70c954 fix(build): add missing Channel…, 44ad086 fix(core): remove terrain wait …, EmbeddedAuthChannelInitializer.java, EmbeddedAuthSession.java]
- "commit:repo:github.com/brdshado/BharatMC@417f204887fcd39c22ff779f4bdc7b230d1825b8": "417f204 Fix NoClassDefFoundError by removing dependency on missing Velocity Fal…" | kind=Commit | source=git | neighbors=[101d30f Optimize reflection, fix concur…, BharatMC, 6efc66f chore(bmc): update bmc pointer …, BharatLogin.java, RedirectUtil.java]
- "commit:repo:github.com/brdshado/BharatMC@419b270c73aacb50fdcea3b09ac86df5d2b45797": "419b270 fix(login): pause 24h cracked session while online, trigger countdown o…" | kind=Commit | source=git | neighbors=[404265d feat(diagnostics): add Diagnost…, BharatMC, 2be366c feat(login): handle force_logou…, RedisManager.java, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@51b5c068ff82d59a349724f56f217c9af421737d": "51b5c06 feat(social): bridge in-game /msg and /r to web chat even when recipien…" | kind=Commit | source=git | neighbors=[BharatMC, 5da1835 chore(submodule): update bmc po…, ECDHKeyManager.java, MessageRouter.java, cf927e4 docs(rules): document separate …]
- "commit:repo:github.com/brdshado/BharatMC@5287c3b8c22dc6af94fbaaf47b289acfecfa94ec": "5287c3b fix(telemetry): re-add DisconnectEvent listener in PlayerTrackingListen…" | kind=Commit | source=git | neighbors=[BharatMC, 404265d feat(diagnostics): add Diagnost…, d333a52 fix(telemetry): remove redundan…, PlayerTrackingListener.java, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@81a9df8d3c61b98c0bbf62b41337f77641b225ee": "81a9df8 clean: remove bloated 1.13 check, forbidden passwords, extra commands a…" | kind=Commit | source=git | neighbors=[BharatMC, 67962b1 clean: completely purge present…, e580535 fix(embedded-auth): directly pa…, EmbeddedAuthSession.java, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@8ca08e3b855ed5be2d0a318fcac3adf08d9e66ac": "8ca08e3 fix(compatibility): use reflection for DisconnectEvent optional getters" | kind=Commit | source=git | neighbors=[88d8c4f build: upgrade CI runner and bu…, BharatMC, c6913ab fix(login): remove waiting limb…, PlayerTrackingListener.java, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@91e6163ad01bf47ad492e6251a6fbf34fed8f838": "91e6163 fix(login): direct intercept LoginPluginResponse and LoginAcknowledged …" | kind=Commit | source=git | neighbors=[BharatMC, a848100 fix(login): add 400ms fail-safe…, b70c954 fix(build): add missing Channel…, EmbeddedAuthChannelInitializer.java, EmbeddedAuthSession.java]
- "commit:repo:github.com/brdshado/BharatMC@c3a9f9e93bae93398d19869651c7f2f8e36b176d": "c3a9f9e fix(telemetry): inject startup tracer and raw console failsafe for Disc…" | kind=Commit | source=git | neighbors=[BharatMC, d14f352 fix(telemetry): relocate Discon…, d45950e fix(telemetry): make Disconnect…, PlayerTrackingListener.java, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@c4b99a3aa030accb69c02b897cff78e7a80651d5": "c4b99a3 fix(login): guard isVpnWhitelisted against closed HikariCP pool during …" | kind=Commit | source=git | neighbors=[4dabe73 ci: update BharatMCSocial build…, AntiVpnManager.java, BharatMC, f95cf5d feat(social): shared redis conn…, DatabaseManager.java]
- "commit:repo:github.com/brdshado/BharatMC@cfd4cbcadc05aea93f8568541fd33f1122ceeda7": "cfd4cbc chore(BharatMC V5.0): automated sync updates on 2026-11-03 20:56:40" | kind=Commit | source=git | neighbors=[2411bf3 chore: update bmc submodule poi…, BharatMC, LinkCommand.java, 769161e chore: update bmc submodule poi…, SocialStreamConsumer.java]
- "commit:repo:github.com/brdshado/BharatMC@d14f352a34743b27d1769775e6eaf342a62d5ee3": "d14f352 fix(telemetry): relocate DisconnectEvent to main class and force clean …" | kind=Commit | source=git | neighbors=[c3a9f9e fix(telemetry): inject startup …, BharatMC, d333a52 fix(telemetry): remove redundan…, PlayerTrackingListener.java, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@e58053592fa095ef2dad000756df8c7b3c83f307": "e580535 fix(embedded-auth): directly parse and consume LoginStart packet to pre…" | kind=Commit | source=git | neighbors=[e3d3d1c fix(embedded-auth): drop unmapp…, BharatMC, 81a9df8 clean: remove bloated 1.13 chec…, EmbeddedAuthChannelInitializer.java, EmbeddedAuthSession.java]
- "commit:repo:github.com/brdshado/BharatMC@e973a3680b5f259655404efd71f1036d24a7c662": "e973a36 fix(embedded): gracefully handle unknown packet decoder exceptions for …" | kind=Commit | source=git | neighbors=[e2071f4 fix(fallback): pass through act…, BharatMC, e3d3d1c fix(embedded-auth): drop unmapp…, EmbeddedAuthChannelInitializer.java, EmbeddedAuthSession.java]
- "commit:repo:github.com/brdshado/BharatMC@f0bd1f37e23061cbf7a50097bfab22d60959ab01": "f0bd1f3 chore: organize root scripts into scripts/temp and update BharatCore su…" | kind=Commit | source=git | neighbors=[BharatMC, c1c35a8 feat(core): implement hierarchi…, EmbeddedAuthSession.java, BharatLogin.java, f95cf5d feat(social): shared redis conn…]
- "config_pluginconfig_pluginconfig_color": ".color()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L135 | neighbors=[PluginConfig, .lore(), .message(), .rawMessage(), .text()]
- "config_serverdetector_serverdetector_initialize": ".initialize()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L35 | neighbors=[ServerDetector, .detectCurrentServer(), .loadServerMappingsFromConfig(), .logServerInfo(), .reload()]
- "config_socialconfig": "SocialConfig.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, SocialConfig, Logger, 57f7de0 Phase 2A: BharatMCSocial - Lett…, e77f6ba Permanent backup of BharatMC V5…]
- "configs_datafolderconfigmanager": "DataFolderConfigManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommonConfig, DataFolderConfigManager, PlayerKits2, e77f6ba Permanent backup of BharatMC V5…]
- "database_databasemanager_databasemanager_checkpoolstarvation": ".checkPoolStarvation()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L142 | neighbors=[DatabaseManager, .getActiveConnections(), .getAwaitingThreads(), .getMaximumPoolSize(), .getConnection()]
- "database_hikariconnection": "HikariConnection.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, HikariConnection, FileConfiguration, HikariDataSource, e77f6ba Permanent backup of BharatMC V5…]
- "database_hikariconnection_hikariconnection": "HikariConnection" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L7 | neighbors=[HikariConnection.java, .disable(), .getHikari(), .HikariConnection(), HikariDataSource]
- "database_redismanager_redismanager_getwithfallback": ".getWithFallback()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L132 | neighbors=[RedisManager, .getGracePeriodServer(), .getPlayerServer(), .isClosed(), .isTotpCodeUsed()]
- "economy": "Economy" | kind=code-symbol | neighbors=[EconomyHook.java, EconomyHook, DependencyManager.java, DependencyManager, KitsManager.java]
- "economymanager": "EconomyManager" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, BmcBountyPlugin, BountyService.java, BountyService, CoinFlipManager.java]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_alternatecountasitem": ".alternateCountAsItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L132 | neighbors=[InventoryEditActionsEditManager, .getActionSlot(), .getType(), .openInventory(), .clickInventory()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_alternateexecutionbeforegivingitems": ".alternateExecutionBeforeGivingItems()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L120 | neighbors=[InventoryEditActionsEditManager, .getActionSlot(), .getType(), .openInventory(), .clickInventory()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_getactionslot": ".getActionSlot()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L171 | neighbors=[InventoryEditActionsEditManager, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickEditAction(), .clickInventory()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_gettype": ".getType()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L167 | neighbors=[InventoryEditActionsEditManager, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickEditAction(), .clickInventory()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-017.json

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
