# Node Description Batch 19 of 206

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

- "presentation_authpresentationmanager": "AuthPresentationManager.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L1 | neighbors=[67962b1 clean: completely purge present…, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_W…, BharatLogin, BufferedImage]
- "protocol_modern1212protocoladapter": "Modern1212ProtocolAdapter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern1212ProtocolAdapter.java:L1 | neighbors=[5b9f34e Fix ItemFrame entity IDs, metad…, 84960bb Fix 1.21.2-1.21.4 held_item_slo…, 89322c9 fix(core): migrate to native pr…, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …]
- "protocol_preconfigprotocoladapter": "PreConfigProtocolAdapter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L1 | neighbors=[44f2d67 fix(login): resolve auth-limbo …, 5b9f34e Fix ItemFrame entity IDs, metad…, b420254 Fix 1.21.11 Auth-Limbo visual p…, be2031a Fix 1.20.2-1.20.4 RegistryData …, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …]
- "redis_redismanager_redismessagelistener_message": ".message()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L209 | neighbors=[RedisMessageListener, .handleArenaConfirmationPayload(), .handleArenaStatusPayload(), .handleDuelRequest(), .handleGlobalAlertPayload(), .handleLoginEvent()]
- "reflection_reflectionutils_reflectionutils": "ReflectionUtils" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ReflectionUtils.java:L51 | neighbors=[ReflectionUtils.java, MethodHandle, .getConnection(), .getCraftClass(), .getHandle(), .getNMSClass()]
- "security_malwarescannermanager": "MalwareScannerManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, Plugin]
- "util_scheduler_scheduler": "Scheduler" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L13 | neighbors=[Scheduler.java, .cancelTask(), .isClassPresent(), .isFolia(), .runTask(), .runTaskAsync()]
- "utils_schedulerutil": "SchedulerUtil.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L1 | neighbors=[0e32948 revert: remove SchedulerUtil BC…, 166e706 Fix missing listener block for …, 4456bcf fix: add SchedulerUtil.BCTask n…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore]
- "vote_votemodule": "VoteModule.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/vote/VoteModule.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, BharatCore, CommandExecutor, HandlerList, JsonObject, Listener]
- "wallet_bmccoinapiclient_bmccoinapiclient": "BMCCoinApiClient" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/wallet/BMCCoinApiClient.java:L19 | neighbors=[BMCCoinApiClient.java, BharatCore, HttpClient, .BMCCoinApiClient(), .getApiKey(), .getBaseUrl()]
- "abstractprotocoladapter": "AbstractProtocolAdapter" | kind=code-symbol | neighbors=[ClassicProtocolAdapter, Config1202ProtocolAdapter, Config1205ProtocolAdapter, LegacyProtocolAdapter, Modern12111ProtocolAdapter, Modern1212ProtocolAdapter]
- "actionbar_actionbarapi": "ActionBarAPI.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/libs/actionbar/ActionBarAPI.java:L1 | neighbors=[ActionBarAPI, bukkit, BukkitRunnable, MessagesManager, Method, Player]
- "arena_combattagmanager_combattagmanager": "CombatTagManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatTagManager.java:L10 | neighbors=[CombatTagManager.java, .CombatTagManager(), .getRemainingTime(), .getTagger(), .isTagged(), .removeTag()]
- "basecommand": "BaseCommand" | kind=code-symbol | neighbors=[CustomCommandLoader.java, CustomCommandLoader, FlyCommand.java, FlyCommand, ParkourCommand.java, ParkourCommand]
- "bharatkeyall": "BharatKeyall" | kind=code-symbol | neighbors=[KeyallCommand.java, KeyallCommand, PAPIExpansion.java, PAPIExpansion, PlayerJoinListener.java, PlayerJoinListener]
- "bharatkeyall_bharatkeyall_bharatkeyall": "BharatKeyall" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/BharatKeyall.java:L10 | neighbors=[BharatKeyall.java, .getInstance(), .getKeyallManager(), .isBharatCoreEnabled(), .onDisable(), .onEnable()]
- "bmccoinflip": "BMCCoinFlip" | kind=code-symbol | neighbors=[CoinFlipCommand.java, CoinFlipCommand, GuiManager.java, GuiManager, DatabaseRepository.java, DatabaseRepository]
- "bmctools_bmctoolsplugin_bmctoolsplugin": "BMCToolsPlugin" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/BMCToolsPlugin.java:L12 | neighbors=[BMCToolsPlugin.java, .getExpirationTracker(), .getItemService(), .onDisable(), .onEnable(), CustomItemService]
- "broadcast_broadcastmanager": "BroadcastManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L1 | neighbors=[BharatSync, BroadcastManager, CachedEvent, FileConfiguration, MiniMessage, WrappedTask]
- "coinflipplugin": "CoinFlipPlugin" | kind=code-symbol | neighbors=[CoinFlipCommand.java, CoinFlipCommand, EconomyHook.java, EconomyHook, GuiManager.java, GuiManager]
- "coinshop_coinshopeditoritemmenu_coinshopeditoritemmenu": "CoinShopEditorItemMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorItemMenu.java:L18 | neighbors=[CoinShopEditorItemMenu.java, BaseMenu, .CoinShopEditorItemMenu(), .getInventory(), .onClick(), .open()]
- "command_baseauthcommand": "BaseAuthCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L1 | neighbors=[BharatLogin, BaseAuthCommand, Player, SimpleCommand, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature]
- "command_coinflipcommand_coinflipcommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L32 | neighbors=[CoinFlipCommand, .handleCancel(), .handleChallenge(), .handleCreate(), .handleHistory(), .handleStats()]
- "commandjobmanager": "CommandJobManager" | kind=code-symbol | neighbors=[ServiceLocator.java, PlayerJoinListener.java, PlayerJoinListener, ServerSwitchListener.java, ServerSwitchListener, BharatSync.java]
- "commands_blackmarketcommand_blackmarketcommand": "BlackMarketCommand" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/BlackMarketCommand.java:L14 | neighbors=[BlackMarketCommand.java, BharatPolice, BlackMarketManager, .BlackMarketCommand(), .listBlackMarketItem(), .openBlackMarket()]
- "commands_bmccommand_bmccommand_handlegivecoins": ".handleGiveCoins()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1019 | neighbors=[BMCCommand, .checkAndRegisterOperation(), .createPlaceholders(), .notifyPlayerCoinChange(), .releasePendingOperation(), .sendErrorMessage()]
- "commands_bmccommand_bmccommand_handletakecoins": ".handleTakeCoins()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1116 | neighbors=[BMCCommand, .checkAndRegisterOperation(), .createPlaceholders(), .notifyPlayerCoinChange(), .releasePendingOperation(), .sendErrorMessage()]
- "commands_homescommands": "HomesCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/HomesCommands.java:L1 | neighbors=[BharatCore, HomesCommands, HomesManager, Location, Player, 85d4ed9 Add Data Import/Export feature]
- "commands_mailcommands": "MailCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MailCommands.java:L1 | neighbors=[BharatCore, bukkit, MailCommands, OfflinePlayer, Player, 166e706 Fix missing listener block for …]
- "commands_staffproofcommand_staffproofcommand": "StaffProofCommand" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/StaffProofCommand.java:L28 | neighbors=[StaffProofCommand.java, BharatSync, CommandExecutor, .onCommand(), .onTabComplete(), .StaffProofCommand()]
- "commands_statuscommand_statuscommand": "StatusCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L10 | neighbors=[StatusCommand.java, BharatMCSocial, .execute(), .hasPermission(), .sendHelp(), .StatusCommand()]
- "commands_viewinvcommand": "ViewInvCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ViewInvCommand.java:L1 | neighbors=[BharatPVP, bukkit, ViewInvCommand, Inventory, InventorySnapshot, ItemStack]
- "commands_wildcommand": "WildCommand.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/WildCommand.java:L1 | neighbors=[BharatRTP, bukkit, CommandExecutor, WildCommand, Player, TabCompleter]
- "commit:repo:github.com/brdshado/BharatMC@86a2a27e832edbbfdfc901ad11ad78d98291d3b5": "86a2a27 Update status and server activity analytics with LIVE filter and fixed …" | kind=Commit | source=git | neighbors=[2a33a33 feat: redesign status monitor a…, BharatMC, AuthCommand.java, 5513457 Fix proxy status clock desync, DatabaseManager.java, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@d4ba41ea20ba864270e6e29ef47489dcb5aa3c14": "d4ba41e feat: pure redis social plugin, remove websockets, direct link and gith…" | kind=Commit | source=git | neighbors=[37f8cfc style(ui): update bmc submodule…, SocialApiClient.java, BharatMC, LinkCommand.java, 4efc42e fix: remove all remaining webso…, SocialRedisManager.java]
- "config_messages": "Messages.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Messages.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, getPath(), Messages(), replace(), send(), setConfiguration()]
- "configs_playersconfigmanager": "PlayersConfigManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BukkitRunnable, CommonConfig, PlayersConfigManager, FileConfiguration, PlayerData]
- "cooldown_cooldownmanager_cooldownmanager": "CooldownManager" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/cooldown/CooldownManager.java:L8 | neighbors=[CooldownManager.java, .calculateRemainder(), .getCooldown(), .removeCooldowns(), .setCooldown(), .tryCooldown()]
- "core_servicelocator": "ServiceLocator.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ApiClient, BharatSyncVelocity, CommandJobManager, ConfigManager, ConnectionPoolManager]
- "database_databasemanager_databasemanager_getsafetimestamp": ".getSafeTimestamp()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L40 | neighbors=[DatabaseManager, .getAccountHistory(), .getAllIpWhitelisted(), .getAllVpnWhitelisted(), .getIpHistory(), .getIpWhitelistInfo()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-018.json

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
