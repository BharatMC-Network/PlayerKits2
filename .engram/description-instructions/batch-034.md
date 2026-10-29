# Node Description Batch 35 of 206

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

- "commit:repo:github.com/brdshado/BharatMC@91e6163ad01bf47ad492e6251a6fbf34fed8f838": "91e6163 fix(login): direct intercept LoginPluginResponse and LoginAcknowledged …" | kind=Commit | source=git | neighbors=[BharatMC, a848100 fix(login): add 400ms fail-safe…, EmbeddedAuthChannelInitializer.java, EmbeddedAuthSession.java, b70c954 fix(build): add missing Channel…]
- "commit:repo:github.com/brdshado/BharatMC@c3a9f9e93bae93398d19869651c7f2f8e36b176d": "c3a9f9e fix(telemetry): inject startup tracer and raw console failsafe for Disc…" | kind=Commit | source=git | neighbors=[BharatMC, d14f352 fix(telemetry): relocate Discon…, PlayerTrackingListener.java, BharatLogin.java, d45950e fix(telemetry): make Disconnect…]
- "commit:repo:github.com/brdshado/BharatMC@d14f352a34743b27d1769775e6eaf342a62d5ee3": "d14f352 fix(telemetry): relocate DisconnectEvent to main class and force clean …" | kind=Commit | source=git | neighbors=[c3a9f9e fix(telemetry): inject startup …, BharatMC, d333a52 fix(telemetry): remove redundan…, PlayerTrackingListener.java, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@e58053592fa095ef2dad000756df8c7b3c83f307": "e580535 fix(embedded-auth): directly parse and consume LoginStart packet to pre…" | kind=Commit | source=git | neighbors=[e3d3d1c fix(embedded-auth): drop unmapp…, BharatMC, 81a9df8 clean: remove bloated 1.13 chec…, EmbeddedAuthChannelInitializer.java, EmbeddedAuthSession.java]
- "commit:repo:github.com/brdshado/BharatMC@e973a3680b5f259655404efd71f1036d24a7c662": "e973a36 fix(embedded): gracefully handle unknown packet decoder exceptions for …" | kind=Commit | source=git | neighbors=[e2071f4 fix(fallback): pass through act…, BharatMC, e3d3d1c fix(embedded-auth): drop unmapp…, EmbeddedAuthChannelInitializer.java, EmbeddedAuthSession.java]
- "config_confighandler": "ConfigHandler.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ConfigHandler, FileConfiguration, JavaPlugin, YamlConfiguration]
- "config_pluginconfig_pluginconfig_color": ".color()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L135 | neighbors=[PluginConfig, .lore(), .message(), .rawMessage(), .text()]
- "config_serverdetector": "ServerDetector.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ServerDetector, Logger, ProxyServer, RegisteredServer]
- "config_serverdetector_serverdetector_initialize": ".initialize()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L35 | neighbors=[ServerDetector, .detectCurrentServer(), .loadServerMappingsFromConfig(), .logServerInfo(), .reload()]
- "cosmetics_cosmeticmanager": "CosmeticManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/cosmetics/CosmeticManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, bukkit, CosmeticManager, Player]
- "database_databasemanager_databasemanager_checkpoolstarvation": ".checkPoolStarvation()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L142 | neighbors=[DatabaseManager, .getActiveConnections(), .getAwaitingThreads(), .getMaximumPoolSize(), .getConnection()]
- "database_hikariconnection_hikariconnection": "HikariConnection" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L7 | neighbors=[HikariConnection.java, .disable(), .getHikari(), .HikariConnection(), HikariDataSource]
- "database_redismanager_redismanager_getwithfallback": ".getWithFallback()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L135 | neighbors=[RedisManager, .getGracePeriodServer(), .getPlayerServer(), .isClosed(), .isTotpCodeUsed()]
- "donation_donationmanager": "DonationManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/donation/DonationManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatSync, ComprehensivePlaceholderExpansion, DonationManager, JsonObject]
- "donations_donationmanager_donationmanager": "DonationManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/donations/DonationManager.java:L17 | neighbors=[DonationManager.java, BharatCore, .DonationManager(), .processDonation(), .processDonationFromJson()]
- "economy_economyhook": "EconomyHook.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/economy/EconomyHook.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, CoinFlipPlugin, Economy, EconomyHook, OfflinePlayer]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_alternatecountasitem": ".alternateCountAsItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L132 | neighbors=[InventoryEditActionsEditManager, .getActionSlot(), .getType(), .openInventory(), .clickInventory()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_alternateexecutionbeforegivingitems": ".alternateExecutionBeforeGivingItems()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L120 | neighbors=[InventoryEditActionsEditManager, .getActionSlot(), .getType(), .openInventory(), .clickInventory()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_getactionslot": ".getActionSlot()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L171 | neighbors=[InventoryEditActionsEditManager, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickEditAction(), .clickInventory()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_gettype": ".getType()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L167 | neighbors=[InventoryEditActionsEditManager, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickEditAction(), .clickInventory()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L31 | neighbors=[InventoryEditActionsEditManager, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickInventory(), .editAction()]
- "edit_inventoryeditactionsmanager_inventoryeditactionsmanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L32 | neighbors=[InventoryEditActionsManager, .addAction(), .clickInventory(), .getKitActionsFromType(), .removeAction()]
- "embedded_embeddedauthchannelinitializer_embeddedauthchannelinitializer": "EmbeddedAuthChannelInitializer" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthChannelInitializer.java:L32 | neighbors=[EmbeddedAuthChannelInitializer.java, ChannelInitializer, .EmbeddedAuthChannelInitializer(), .initChannel(), EmbeddedAuthServer]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_cancelauthtimeout": ".cancelAuthTimeout()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L541 | neighbors=[EmbeddedAuthCoordinator, .cleanup(), .cleanupWaiting(), .onPlayReady(), .transitionToWaiting()]
- "embedded_embeddedauthsession_embeddedauthsession_advancestate": ".advanceState()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L412 | neighbors=[EmbeddedAuthSession, .handleFinishedUpdate(), .handleHandshake(), .handleLoginAcknowledged(), .handleLoginPluginResponseDirect()]
- "embedded_embeddedauthsession_embeddedauthsession_enterplay": ".enterPlay()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L722 | neighbors=[EmbeddedAuthSession, .placeBookInHand(), .readVarInt(), .handleFinishedUpdate(), .handleLoginPluginResponseDirect()]
- "embedded_embeddedauthsession_embeddedauthsession_sendconfigurationdata": ".sendConfigurationData()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L640 | neighbors=[EmbeddedAuthSession, .handleKnownPacks(), .handleLoginAcknowledged(), .getCodecResource(), .getTagsResource()]
- "events_playerauthenticatedevent": "PlayerAuthenticatedEvent.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/events/PlayerAuthenticatedEvent.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, Event, PlayerAuthenticatedEvent, HandlerList, Player]
- "gamemode_gamemodecommand_gamemodecommand": "GamemodeCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/GamemodeCommand.java:L18 | neighbors=[GamemodeCommand.java, .gamemode(), .GamemodeCommand(), .getGamemode(), .tabComplete()]
- "gui_basemenu": "BaseMenu.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/BaseMenu.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BMCOrders, BaseMenu, Inventory, InventoryHolder]
- "gui_coinflipholder": "CoinFlipHolder.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, CoinFlipHolder, Inventory, InventoryHolder]
- "gui_guimanager_guimanager_coinflipitem": ".coinFlipItem()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L237 | neighbors=[GuiManager, .head(), .replace(), .openConfirm(), .openMain()]
- "gui_guimanager_guimanager_nameditem": ".namedItem()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L260 | neighbors=[GuiManager, .createAnimationInventory(), .fill(), .openConfirm(), .openMain()]
- "gui_guimanager_guimanager_navigation": ".navigation()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L280 | neighbors=[GuiManager, .isBountyPage(), .openBounties(), .openHistory(), .openHunters()]
- "gui_guimanager_guimanager_safeset": ".safeSet()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L279 | neighbors=[GuiManager, .createAnimationInventory(), .openConfirm(), .openMain(), .updateAnimation()]
- "gui_guimanager_guimanager_wantedlabel": ".wantedLabel()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L315 | neighbors=[GuiManager, .openBedrockSearch(), .openBounties(), .openSearch(), .wantedStars()]
- "gui_invseemenu_invseemenu_load": ".load()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L60 | neighbors=[InvSeeMenu, .InvSeeMenu(), .updateFromOffline(), .updateFromOnline(), .updateAll()]
- "gui_myordersmenu_myordersmenu_rebuild": ".rebuild()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L87 | neighbors=[MyOrdersMenu, .handleClick(), .open(), .addBottomRow(), .buildOrderItem()]
- "gui_namecolormenu_namecolormenu_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/NameColorMenu.java:L63 | neighbors=[NameColorMenu, .hasAnyUnlocks(), .onClick(), .open(), .openBedrockForm()]
- "gui_perksmenu_perksmenu_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PerksMenu.java:L69 | neighbors=[PerksMenu, .hasAnyUnlocks(), .onClick(), .open(), .openBedrockForm()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-034.json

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
