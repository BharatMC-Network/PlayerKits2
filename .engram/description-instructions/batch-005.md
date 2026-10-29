# Node Description Batch 6 of 206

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
Write every description in Portuguese (pt). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "manager_configmanager_configmanager_automerge": ".autoMerge()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L311 | neighbors=[ConfigManager, .loadAntiExploitConfig(), .loadChatColorMenuConfig(), .loadCoinShopMenuConfig(), .loadConfig(), .loadFlyPerksMenuConfig()]
- "manager_configmanager_configmanager_configmanager": ".ConfigManager()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/ConfigManager.java:L9 | neighbors=[ConfigManager, .loadAntiExploitConfig(), .loadChatColorMenuConfig(), .loadCoinShopMenuConfig(), .loadConfig(), .loadFlyPerksMenuConfig()]
- "manager_configmanager_configmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/ConfigManager.java:L13 | neighbors=[ConfigManager, .loadAntiExploitConfig(), .loadChatColorMenuConfig(), .loadCoinShopMenuConfig(), .loadConfig(), .loadFlyPerksMenuConfig()]
- "manager_redismanager_redismanager": "RedisManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L9 | neighbors=[RedisManager.java, BharatCore, JedisPool, .get(), .getJedisPool(), .handleBroadcastLocally()]
- "messagesmanager": "MessagesManager" | kind=code-symbol | neighbors=[ActionBarAPI.java, MainCommand.java, PlayerKits2, PlayerKitsAPI.java, MessagesConfigManager.java, MySQLConnection.java]
- "method": "Method" | kind=code-symbol | neighbors=[ActionBarAPI.java, Metrics.java, BharatCoreHook.java, BharatCoreHook, ExcellentCratesHook.java, ExcellentCratesHook]
- "placeholders_placeholdermanager_placeholdermanager": "PlaceholderManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L20 | neighbors=[PlaceholderManager.java, BharatSync, BMCCoinApiClient, CachedData, .clearAllContextPlaceholders(), .clearCache()]
- "protocol_legacyprotocoladapter_legacyprotocoladapter": "LegacyProtocolAdapter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/LegacyProtocolAdapter.java:L10 | neighbors=[LegacyProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId(), .getChangeGameStatePacketId()]
- "redis_redissyncmanager": "RedisSyncManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 2a33a33 feat: redesign status monitor a…, 85d4ed9 Add Data Import/Export feature, 8fcf5af chore: cleanup scrap files, upd…, b228fc5 Sync: SEO improvements and vari…, c8edcde Fix VoteReminder async and use …]
- "utils_itemutils": "ItemUtils.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BaseComponent, bukkit, EquipmentSlot, Gson, Inventory]
- "bharatpolice_bharatpolice_bharatpolice": "BharatPolice" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/BharatPolice.java:L17 | neighbors=[BharatPolice.java, .getBlackMarketManager(), .getConfigManager(), .getFirManager(), .getInstance(), .getPoliceManager()]
- "bmcbountyplugin": "BmcBountyPlugin" | kind=code-symbol | neighbors=[BountyCommand.java, BountyCommand, ContractService.java, ContractService, GuiManager.java, GuiManager]
- "commands_economycommands_economycommands": "EconomyCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L13 | neighbors=[EconomyCommands.java, BharatCore, .balance(), .baltop(), .ecoBase(), .ecoGive()]
- "commands_perkcommands": "PerkCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L1 | neighbors=[BharatCore, bukkit, PerkCommands, Inventory, ItemMeta, ItemStack]
- "config_configmanager_configmanager_getcoinsconfig": ".getCoinsConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L813 | neighbors=[ConfigManager, .getAdminUsers(), .getBalanceCacheTime(), .loadCoinsConfig(), .getDuplicateCheckWindow(), .getLowBalanceMessage()]
- "crypto_ecdhkeymanager_ecdhkeymanager": "ECDHKeyManager" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L27 | neighbors=[ECDHKeyManager.java, .cacheRemotePublicKey(), .checkRotations(), .decrypt(), .deriveAesKey(), .ECDHKeyManager()]
- "embedded_packetwriter_packetwriter": "PacketWriter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L11 | neighbors=[PacketWriter.java, ByteBuf, .build(), .getBuf(), .PacketWriter(), .writeBoolean()]
- "kititem": "KitItem" | kind=code-symbol | neighbors=[InventoryConfigManager.java, KitsConfigManager.java, InventoryEditDisplayManager.java, InventoryEditKitItemsManager.java, InventoryEditManager.java, InventoryEditPositionManager.java]
- "manager_nickmanager_nickmanager": "NickManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L27 | neighbors=[NickManager.java, BharatCore, .applyNickOnJoin(), .escapeSqlLike(), .extractNickFromMeta(), .getNick()]
- "manager_socialmanager_socialmanager": "SocialManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L14 | neighbors=[SocialManager.java, BharatCore, .clearMail(), .deleteIgnoreFromDb(), .getIgnoreList(), .getMailAsync()]
- "manager_teleportmanager_teleportmanager": "TeleportManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L15 | neighbors=[TeleportManager.java, BCTask, BharatCore, .applyProtection(), .cancelWarmup(), .findSafeLocation()]
- "managers_kitsmanager_kitsmanager": "KitsManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L26 | neighbors=[KitsManager.java, Kit, .createKit(), .deleteKit(), .executeAction(), .getKitByName()]
- "model_coinflip_coinflip": "CoinFlip" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L6 | neighbors=[CoinFlip.java, CoinFlipStatus, .CoinFlip(), .getAmount(), .getCreatedAt(), .getCreatorName()]
- "model_hunterstats_hunterstats": "HunterStats" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L5 | neighbors=[HunterStats.java, .getBestStreak(), .getBiggestClaim(), .getEarned(), .getKills(), .getPlayerId()]
- "model_playerresolution_playerresolution": "PlayerResolution" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L23 | neighbors=[PlayerResolution.java, .getNickname(), .getOfflinePlayer(), .getOnlinePlayer(), .getRealName(), .getStatus()]
- "utils_cc_cc": "CC" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L8 | neighbors=[CC.java, LegacyComponentSerializer, MiniMessage, ThemeManager, .broadcast(), .getSound()]
- "utils_teamgui": "TeamGUI.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1 | neighbors=[166e706 Fix missing listener block for …, 4456bcf fix: add SchedulerUtil.BCTask n…, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore]
- "bharatcore_bharatcore": "BharatCore.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L1 | neighbors=[BharatCore, BukkitCommandActor, ConfigManager, HomesManager, JavaPlugin, Lamp]
- "bharatsyncvelocity": "BharatSyncVelocity" | kind=code-symbol | neighbors=[BMCVCommand.java, BMCVCommand, BMCVelocityCommand.java, BMCVelocityCommand, ConfigManager.java, ConfigManager]
- "coinshop_coinshopmenu": "CoinShopMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMenu.java:L1 | neighbors=[BaseMenu, BharatCore, bukkit, CoinShopMenu, ConfigurationSection, Inventory]
- "command_commandmanager_commandmanager": "CommandManager" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L21 | neighbors=[CommandManager.java, .CommandManager(), .execute(), .getCustomCommands(), .getSuggestions(), .onDisable()]
- "commit:repo:github.com/brdshado/BharatMC@2a33a330a366f171399cf78c6cacff6d3428f9cb": "2a33a33 feat: redesign status monitor and implement exact command tracking" | kind=Commit | source=git | neighbors=[build.gradle, BharatMC, AuthCommand.java, 86a2a27 Update status and server activi…, ConfigManager.java, CommandJobManager.java]
- "configtype": "ConfigType" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, CommandManager.java, BuildModeCommand.java, ConfigManager, HotbarManager.java, PlayerHider.java]
- "database_redismanager": "RedisManager.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L1 | neighbors=[419b270 fix(login): pause 24h cracked s…, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, 89322c9 fix(core): migrate to native pr…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "database_redismanager_redismanager_isclosed": ".isClosed()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L47 | neighbors=[RedisManager, .claimOwnership(), .close(), .deleteSessionIfOwner(), .delWithFallback(), .execute()]
- "edit_inventoryeditpositionmanager": "InventoryEditPositionManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditPositionManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, BukkitRunnable, InventoryEditPositionManager, Inventory, InventoryItem]
- "hooks_papiexpansion": "PAPIExpansion.java" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/hooks/PAPIExpansion.java:L1 | neighbors=[166e706 Fix missing listener block for …, 8020bf4 feat(core): implement vanish pr…, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore]
- "inventory_abstractinventory_abstractinventory": "AbstractInventory" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L28 | neighbors=[AbstractInventory.java, DeluxeHubPlugin, .AbstractInventory(), .disable(), .getInventory(), .getOpenInventories()]
- "inventoryplayer": "InventoryPlayer" | kind=code-symbol | neighbors=[MainCommand.java, InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditDisplayManager.java, InventoryEditKitItemsManager.java, InventoryEditManager.java]
- "lang_langmanager_langmanager": "LangManager" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L26 | neighbors=[LangManager.java, .exportResource(), .flatten(), .get(), .getAllMessages(), .getLanguage()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-005.json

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
