# Node Description Batch 17 of 206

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

- "commands_filtercommand_filtercommand": "FilterCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FilterCommand.java:L14 | neighbors=[FilterCommand.java, BharatCore, .addWhitelist(), .addWord(), .FilterCommand(), .listWhitelist()]
- "commands_friendcommand_friendcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L26 | neighbors=[FriendCommand, .handleAccept(), .handleAdd(), .handleDeny(), .handleList(), .handleOnline()]
- "commands_homescommands_homescommands": "HomesCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/HomesCommands.java:L14 | neighbors=[HomesCommands.java, BharatCore, .delHome(), .home(), .homes(), .HomesCommands()]
- "commands_jailcommands_jailcommands": "JailCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/JailCommands.java:L15 | neighbors=[JailCommands.java, BharatCore, .createJail(), .jailCommand(), .JailCommands(), .jailMenu()]
- "commands_messagecommands_messagecommands": "MessageCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MessageCommands.java:L20 | neighbors=[MessageCommands.java, BharatCore, .ignore(), .message(), .MessageCommands(), .msgToggle()]
- "commands_staffproofcommand": "StaffProofCommand.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/StaffProofCommand.java:L1 | neighbors=[BharatSync, ChatColor, CommandExecutor, StaffProofCommand, HttpClient, JsonObject]
- "commands_teleportcommands": "TeleportCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeleportCommands.java:L1 | neighbors=[BharatCore, TeleportCommands, Location, Player, SavedLocation, 166e706 Fix missing listener block for …]
- "commands_worldcommands": "WorldCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L1 | neighbors=[BharatCore, bukkit, WorldCommands, Player, World, WorldManager]
- "commit:repo:github.com/brdshado/BharatMC@101d30fe56ba630211eb5c3f6874960b7b005b0e": "101d30f Optimize reflection, fix concurrency starvation, and recursive CTE limi…" | kind=Commit | source=git | neighbors=[BharatMC, 417f204 Fix NoClassDefFoundError by rem…, DatabaseManager.java, LoginCommand.java, RegisterCommand.java, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@57f7de0f9de9a0a98b85968a3c45a42909f580b4": "57f7de0 Phase 2A: BharatMCSocial - Lettuce Redis client, grp:velocity consumer,…" | kind=Commit | source=git | neighbors=[BharatMC, 2a26f59 chore(submodule): update bmc po…, SocialConfig.java, SocialEventEnvelope.java, SocialRedisManager.java, SocialStreamConsumer.java]
- "commit:repo:github.com/brdshado/BharatMC@912c1f1726371c0ac750a4959feb05ec36779e92": "912c1f1 fix(login): link official geyser/floodgate api and fix cracked player l…" | kind=Commit | source=git | neighbors=[48af006 Update bmc submodule reference, build.gradle, BharatMC, BaseAuthCommand.java, b987de9 update(bmc): sync latest live t…, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@e8bab6a7f6d4dfe97e7674f3f812a9ece0a93de4": "e8bab6a Update AuthUtils for multiple JPremium SHA256 formats" | kind=Commit | source=git | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatLoginProviderImpl.java, build.gradle, BharatMC, AuthCommand.java, c8edcde Fix VoteReminder async and use …]
- "commonconfig": "CommonConfig" | kind=code-symbol | neighbors=[DataFolderConfigManager.java, InventoryConfigManager.java, InventoryConfigManager, KitsConfigManager.java, MainConfigManager.java, MainConfigManager]
- "config_configmanager_configmanager_getverificationconfig": ".getVerificationConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L801 | neighbors=[ConfigManager, .getVerificationCodeExpirationMinutes(), .getVerificationCodeLength(), .loadVerificationConfig(), .getVerificationMaxAttempts(), .getVerificationReminderInterval()]
- "config_configmanager_configmanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L94 | neighbors=[ConfigManager, .autoMerge(), .checkConfigVersion(), .copyDefaultConfigFromResources(), .loadCoinsConfig(), .loadConfigFile()]
- "config_pluginconfig": "PluginConfig.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, ChatColor, PluginConfig, DecimalFormat, FileConfiguration]
- "configs_inventoryconfigmanager": "InventoryConfigManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, CommonConfig, InventoryConfigManager, FileConfiguration, ItemKitInventory, KitInventory]
- "configs_messagesconfigmanager_messagesconfigmanager": "MessagesConfigManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L13 | neighbors=[MessagesConfigManager.java, CommonConfig, .checkUpdate(), .configure(), .getConfig(), .MessagesConfigManager()]
- "configs_playersconfigmanager_playersconfigmanager": "PlayersConfigManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L16 | neighbors=[PlayersConfigManager.java, .createFiles(), .loadConfig(), .loadConfigs(), .PlayersConfigManager(), .resetKitForAllPlayers()]
- "database_mysqlconnection": "MySQLConnection.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, BukkitRunnable, MySQLConnection, FileConfiguration, MessagesManager]
- "dependencies_metrics_metrics": "Metrics" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L64 | neighbors=[Metrics.java, .addCustomChart(), .appendPlatformData(), .appendServiceData(), .getPlayerAmount(), .Metrics()]
- "economy": "Economy" | kind=code-symbol | neighbors=[BMCOrders.java, BMCOrders, EconomyHook.java, EconomyHook, VaultEconomyProvider.java, VaultEconomyProvider]
- "edit_inventoryeditdisplaymanager_inventoryeditdisplaymanager": "InventoryEditDisplayManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditDisplayManager.java:L22 | neighbors=[InventoryEditDisplayManager.java, .clickInventory(), .getKitActionsFromType(), .getKitDisplayItemFromType(), .InventoryEditDisplayManager(), .openInventory()]
- "edit_inventoryeditrequirementsmanager_inventoryeditrequirementsmanager": "InventoryEditRequirementsManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditRequirementsManager.java:L19 | neighbors=[InventoryEditRequirementsManager.java, .clickInventory(), .clickPrice(), .InventoryEditRequirementsManager(), .openInventory(), .setOneTimeRequirements()]
- "equipmentslot": "EquipmentSlot" | kind=code-symbol | neighbors=[HotbarItem.java, ExpirationListener.java, PearlPedalHandler.java, FlightState, PendingThrow, PlayerInteractionListener.java]
- "ffa_ffamanager_ffamanager": "FFAManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/FFAManager.java:L11 | neighbors=[FFAManager.java, BharatPVP, .FFAManager(), .getStreak(), .handleDeath(), .handleJoin()]
- "gui_bountymenuholder_bountymenuholder": "BountyMenuHolder" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L6 | neighbors=[BountyMenuHolder.java, .BountyMenuHolder(), .getInventory(), .page(), .setInventory(), .type()]
- "gui_guimanager_guimanager_decorate": ".decorate()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L267 | neighbors=[GuiManager, .material(), .openAdmin(), .openBounties(), .openHistory(), .openHunters()]
- "gui_guimanager_guimanager_openhunters": ".openHunters()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L132 | neighbors=[GuiManager, .handleClick(), .openBedrockHunters(), .openBedrockMain(), .contentSlots(), .decorate()]
- "gui_guimanager_guimanager_openmain": ".openMain()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L37 | neighbors=[GuiManager, .handleClick(), .coinFlipItem(), .decorate(), .namedItem(), .openBedrockMain()]
- "gui_guimanager_guimanager_sound": ".sound()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L330 | neighbors=[GuiManager, .handleClick(), .openAdmin(), .openBounties(), .openHistory(), .openHunters()]
- "head_basehead": "BaseHead.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/BaseHead.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, DeluxeHubPlugin, BaseHead, ItemStack, Material]
- "head_databasehead_databasehead": "DatabaseHead" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/DatabaseHead.java:L11 | neighbors=[DatabaseHead.java, DeluxeHubPlugin, .getHead(), .onDatabaseLoad(), .onEnable(), HeadDatabaseAPI]
- "hooks_bharatcorehook": "BharatCoreHook.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BharatSync, bukkit, BharatCoreHook, ItemStack, Material]
- "hooks_papishardsexpansion_papishardsexpansion": "PAPIShardsExpansion" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShardsExpansion.java:L9 | neighbors=[PAPIShardsExpansion.java, BharatCore, .getAuthor(), .getIdentifier(), .getVersion(), .onRequest()]
- "hotbar_hotbaritem_hotbaritem_gethotbarmanager": ".getHotbarManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L53 | neighbors=[HotbarItem, .hotbarItemInteract(), .hotbarPlayerJoin(), .hotbarPlayerQuit(), .hotbarPlayerRespawn(), .hotbarWorldChange()]
- "http_bmccoinapiclient": "BMCCoinApiClient.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, ApiException, ConfigManager, Gson, BMCCoinApiClient]
- "integration_placeholderhook_placeholderhook": "PlaceholderHook" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/integration/PlaceholderHook.java:L9 | neighbors=[PlaceholderHook.java, BharatPVP, .getAuthor(), .getIdentifier(), .getVersion(), .onRequest()]
- "item_kititemfireworkdata_kititemfireworkdata": "KitItemFireworkData" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L6 | neighbors=[KitItemFireworkData.java, .clone(), .getFireworkPower(), .getFireworkRocketEffects(), .getFireworkStarEffect(), .KitItemFireworkData()]
- "item_kititemskulldata_kititemskulldata": "KitItemSkullData" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L3 | neighbors=[KitItemSkullData.java, .clone(), .getId(), .getOwner(), .getTexture(), .KitItemSkullData()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-016.json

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
