# Node Description Batch 29 of 206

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

- "donation_donationmanager_donationmanager": "DonationManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/donation/DonationManager.java:L15 | neighbors=[DonationManager.java, BharatSync, .DonationManager(), .processDonation(), .processDonationFromJson(), .processDonationFromJsonObject()]
- "donations_donationmanager": "DonationManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/donations/DonationManager.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, BharatCore, bukkit, DonationManager, JsonObject, Player]
- "ecdhkeymanager": "ECDHKeyManager" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, MessageRouter.java, MessageRouter, BharatMCSocial.java, BharatMCSocial]
- "economymanager": "EconomyManager" | kind=code-symbol | neighbors=[BharatCore, BmcBountyPlugin.java, BmcBountyPlugin, BountyService.java, BountyService, CoinFlipManager.java]
- "edit_inventoryeditmanager_inventoryeditmanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L345 | neighbors=[InventoryEditManager, .clickCooldown(), .openInventory(), .setAutoArmor(), .setOneTime(), .setPermissionRequired()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_cleanupwaiting": ".cleanupWaiting()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L571 | neighbors=[EmbeddedAuthCoordinator, .cleanup(), .cancelAuthTimeout(), .detachSession(), .releaseAndRedirect(), .transitionToWaiting()]
- "embedded_embeddedauthsession_embeddedauthsession_handleplayrawpacket": ".handlePlayRawPacket()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L251 | neighbors=[EmbeddedAuthSession, .channelRead(), .readVarIntFromBuf(), .triggerDiscordBook(), .triggerTutorialBook(), .triggerWebsiteBook()]
- "error_errorhandler": "ErrorHandler.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ErrorCategory(), ErrorHandler, ErrorSeverity(), ErrorStats, getDescription()]
- "error_errorhandler_errorstats": "ErrorStats" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L184 | neighbors=[ErrorHandler.java, .getCount(), .getLastError(), .getLastErrorTime(), .incrementCount(), .setLastError()]
- "expirationtracker": "ExpirationTracker" | kind=code-symbol | neighbors=[BMCToolsPlugin.java, BMCToolsPlugin, BMCToolsCommand.java, BMCToolsCommand, ExpirationListener.java, ExpirationListener]
- "ffa_ffamanager": "FFAManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/FFAManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, bukkit, FFAManager, Location, Player]
- "gamemode_adventurecommand": "AdventureCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/AdventureCommand.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, DeluxeHubPlugin, GameMode, AdventureCommand, Player]
- "gamemode_creativecommand": "CreativeCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/CreativeCommand.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, DeluxeHubPlugin, GameMode, CreativeCommand, Player]
- "gamemode_gamemodecommand": "GamemodeCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/GamemodeCommand.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, DeluxeHubPlugin, GameMode, GamemodeCommand, Player]
- "gamemode_spectatorcommand": "SpectatorCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/SpectatorCommand.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, DeluxeHubPlugin, GameMode, SpectatorCommand, Player]
- "gamemode_survivalcommand": "SurvivalCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/SurvivalCommand.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, DeluxeHubPlugin, GameMode, SurvivalCommand, Player]
- "gui_freezemenu": "FreezeMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/FreezeMenu.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, bukkit, FreezeMenu, Inventory, Material]
- "gui_guimanager_guimanager_openbedrockmain": ".openBedrockMain()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L336 | neighbors=[GuiManager, .openBounties(), .openHistory(), .openHunters(), .openStats(), .openMain()]
- "gui_guimanager_guimanager_openstats": ".openStats()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L193 | neighbors=[GuiManager, .handleClick(), .openBedrockMain(), .decorate(), .openBedrockStats(), .sound()]
- "gui_guimanager_guimanager_reopenpaged": ".reopenPaged()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L255 | neighbors=[GuiManager, .handleClick(), .openBounties(), .openHistory(), .openHunters(), .openNewestBounties()]
- "gui_newordermenu_newordermenu_rebuild": ".rebuild()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L100 | neighbors=[NewOrderMenu, .handleClick(), .open(), .makeButton(), .makeGlass(), .setAmount()]
- "gui_rtpgui_rtpgui_openbedrocksection": ".openBedrockSection()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L146 | neighbors=[RtpGui, .open(), .openConfirmationGui(), .playSound(), .processBedrockTeleport(), .openQueueGui()]
- "handlerlist": "HandlerList" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, PlayerAuthenticatedEvent.java, PlayerAuthenticatedEvent, BlackMarketGUI.java, ModuleManager.java, VoteModule.java]
- "head_basehead_basehead": "BaseHead" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/BaseHead.java:L22 | neighbors=[BaseHead.java, .getHead(), .onEnable(), HeadHook, ItemStack, PluginHook]
- "hooks_bmcplaceholderexpansion": "BMCPlaceholderExpansion.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/BMCPlaceholderExpansion.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, BharatCore, Cache, BMCPlaceholderExpansion, OfflinePlayer, PlaceholderExpansion]
- "hooks_papishardsexpansion": "PAPIShardsExpansion.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShardsExpansion.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, PAPIShardsExpansion, OfflinePlayer, PlaceholderExpansion, PlayerProfile]
- "hooks_papishortexpansion": "PAPIShortExpansion.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShortExpansion.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, PAPIShortExpansion, OfflinePlayer, PlaceholderExpansion, YamlConfiguration]
- "hooks_vaulteconomyprovider": "VaultEconomyProvider.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, Economy, VaultEconomyProvider, OfflinePlayer]
- "hotbar_hotbaritem_hotbaritem_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L116 | neighbors=[HotbarItem, .getHotbarManager(), .getItem(), .getPlugin(), .getSlot(), .isHotbarItem()]
- "hotbarmanager": "HotbarManager" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, DeluxeHubCommand.java, HotbarItem, CustomItem.java, ModuleManager.java, PvPMode.java]
- "hunterstats": "HunterStats" | kind=code-symbol | neighbors=[BountyCommand.java, DatabaseManager.java, GuiManager.java, BountyExpansion.java, BountyExpansion, BountyService.java]
- "impl_crackedcommand": "CrackedCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/CrackedCommand.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, f18bed0 feat(ticketing): unified multi-…, BaseAuthCommand, BharatLogin, CrackedCommand, Player]
- "impl_glistcommand_glistcommand": "GlistCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/GlistCommand.java:L16 | neighbors=[GlistCommand.java, BharatLogin, .execute(), .GlistCommand(), .hasPermission(), SimpleCommand]
- "impl_premiumcommand": "PremiumCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/PremiumCommand.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, f18bed0 feat(ticketing): unified multi-…, BaseAuthCommand, BharatLogin, PremiumCommand, Player]
- "impl_unregistercommand": "UnregisterCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/UnregisterCommand.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, f18bed0 feat(ticketing): unified multi-…, BaseAuthCommand, BharatLogin, UnregisterCommand, Player]
- "integration_anticheatmanager": "AnticheatManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/integration/AnticheatManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, bukkit, AnticheatManager, Listener, Player]
- "integration_placeholderhook": "PlaceholderHook.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/integration/PlaceholderHook.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, PlaceholderHook, OfflinePlayer, PlaceholderExpansion, PlayerProfile]
- "integrations_kitintegrationmanager": "KitIntegrationManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatSync, KitIntegrationManager, KitResult, Logger, Player]
- "internal_kitposition_kitposition": "KitPosition" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitPosition.java:L3 | neighbors=[KitPosition.java, .getInventoryName(), .getSlot(), .KitPosition(), .setInventoryName(), .setSlot()]
- "internal_kitvariable_kitvariable": "KitVariable" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitVariable.java:L3 | neighbors=[KitVariable.java, .getValue(), .getVariable(), .KitVariable(), .setValue(), .setVariable()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-028.json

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
