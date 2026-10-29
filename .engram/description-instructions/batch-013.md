# Node Description Batch 14 of 206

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

- "redis_redismanager": "RedisManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, BharatPVP, Gson, JsonObject, Player]
- "registeredserver": "RegisteredServer" | kind=code-symbol | neighbors=[AuthCommand.java, ServerDetector.java, EmbeddedAuthCoordinator.java, GlistCommand.java, CommandJobManager.java, VelocityMessageSender.java]
- "scheduler_tickmanager_tickmanager": "TickManager" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L17 | neighbors=[TickManager.java, DeluxeHubPlugin, .getCurrentTick(), .registerListener(), .shouldRun(), .start()]
- "security_malwarescannermanager_malwarescannermanager": "MalwareScannerManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L30 | neighbors=[MalwareScannerManager.java, BharatCore, .extractEvidence(), .MalwareScannerManager(), .printConsoleNoFindings(), .printConsoleSummary()]
- "service_coinflipmanager_coinflipmanager_reserveforjoin": ".reserveForJoin()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L117 | neighbors=[CoinFlipManager, .getEconomy(), .isOnCooldown(), .play(), .saveActiveFlips(), .failed()]
- "status_pluginstatus_pluginstatus": "PluginStatus" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L10 | neighbors=[PluginStatus.java, .getOnlinePlayers(), .getPlayerCount(), .getPluginType(), .getServerInfo(), .getServerName()]
- "sync_serveranalyticstask_serveranalyticstask": "ServerAnalyticsTask" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L16 | neighbors=[ServerAnalyticsTask.java, BharatLogin, ConcurrentLinkedQueue, JsonObject, ScheduledTask, .pushAnalytics()]
- "util_messagemanager_messagemanager_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L61 | neighbors=[MessageManager, .broadcastMessage(), .copyDefaultMessages(), .getBMCPrefix(), .getNestedValue(), .getPrefixedMessage()]
- "utility_itemstackbuilder_itemstackbuilder_getitemstack": ".getItemStack()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L32 | neighbors=[ItemStackBuilder, .addPartialData(), .setCustomModelData(), .setSkullOwner(), .withAmount(), .withCustomModelData()]
- "utility_updatechecker": "UpdateChecker.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/UpdateChecker.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, BukkitRunnable, Gson, JavaPlugin, JsonArray]
- "utils_dialogmanager": "DialogManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 8020bf4 feat(core): implement vanish pr…, b228fc5 Sync: SEO improvements and vari…, f18bed0 feat(ticketing): unified multi-…, bukkit, Listener]
- "utils_dialogmanager_dialogmanager": "DialogManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L17 | neighbors=[DialogManager.java, Listener, Plugin, .chatFallback(), .DialogManager(), .isNativeSupported()]
- "utils_itembuilder_itembuilder": "ItemBuilder" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/ItemBuilder.java:L10 | neighbors=[ItemBuilder.java, ItemMeta, ItemStack, .build(), .glow(), .ItemBuilder()]
- "utils_schedulerutil_schedulerutil": "SchedulerUtil" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L8 | neighbors=[SchedulerUtil.java, .runAsync(), .runAsyncTimer(), .runEntityDelayed(), .runEntityTask(), .runEntityTimer()]
- "api_bharatloginprovider_bharatloginprovider": "BharatLoginProvider" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L8 | neighbors=[BharatLoginProvider.java, .forceEndSession(), .forceStartSession(), .getOfflineUUID(), .getRole(), .has2FAEnabled()]
- "api_bharatmcapiimpl_bharatmcapiimpl": "BharatMCAPIImpl" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L13 | neighbors=[BharatMCAPIImpl.java, .BharatMCAPIImpl(), .checkAccess(), .executeTransaction(), .getBalance(), .giveCoins()]
- "api_expansionplayerkits_expansionplayerkits": "ExpansionPlayerKits" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L7 | neighbors=[ExpansionPlayerKits.java, .canRegister(), .ExpansionPlayerKits(), .getAuthor(), .getIdentifier(), .getVersion()]
- "api_socialapiclient_socialapiclient_get": ".get()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L325 | neighbors=[SocialApiClient, .fetchPublicKeys(), .signRequest(), .getAllPlayerNames(), .getBlockList(), .getFriendList()]
- "arena_mapmanager": "MapManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L1 | neighbors=[ArenaTemplate, CameraPath, MapManager, BharatPVP, bukkit, SlimeLoader]
- "bharatpolice_bharatpolice": "BharatPolice.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/BharatPolice.java:L1 | neighbors=[BharatPolice, BlackMarketManager, BukkitCommandActor, ConfigManager, FirManager, JavaPlugin]
- "cache_placeholdercache_placeholdercache": "PlaceholderCache" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L11 | neighbors=[PlaceholderCache.java, .cleanup(), .clear(), .clearPlayer(), .generateKey(), .get()]
- "coinshop_chatpromptmanager_chatpromptmanager": "ChatPromptManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/ChatPromptManager.java:L21 | neighbors=[ChatPromptManager.java, ActivePrompt, BharatCore, .ChatPromptManager(), .onChat(), .onQuit()]
- "coinshop_coinshopeditoritemmenu": "CoinShopEditorItemMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorItemMenu.java:L1 | neighbors=[BaseMenu, BharatCore, bukkit, CoinShopEditorItemMenu, Inventory, Material]
- "coinshop_coinshopmanager": "CoinShopManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopManager.java:L1 | neighbors=[BharatCore, bukkit, CoinShopManager, Player, Sound, 8020bf4 feat(core): implement vanish pr…]
- "coinshop_coinshopmanager_coinshopmanager": "CoinShopManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopManager.java:L37 | neighbors=[CoinShopManager.java, BharatCore, .CoinShopManager(), .dispatchLpCli(), .executeCommands(), .getBalance()]
- "coinshop_coinshopmenu_coinshopmenu_loaditemsforcategory": ".loadItemsForCategory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMenu.java:L75 | neighbors=[CoinShopMenu, .CoinShopMenu(), .loadChatColors(), .loadCustomItems(), .loadFlyPerks(), .loadGlowColors()]
- "command_commandmanager": "CommandManager.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L1 | neighbors=[CommandManager, CommandsManager, CommandsManagerRegistration, ConfigType, DeluxeHubPlugin, FileConfiguration]
- "commands_bmctoolscommand": "BMCToolsCommand.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/commands/BMCToolsCommand.java:L1 | neighbors=[BMCToolsPlugin, bukkit, CommandExecutor, BMCToolsCommand, CustomItemService, ExpirationTracker]
- "commands_bmctoolscommand_bmctoolscommand": "BMCToolsCommand" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/commands/BMCToolsCommand.java:L21 | neighbors=[BMCToolsCommand.java, BMCToolsPlugin, CommandExecutor, .BMCToolsCommand(), .match(), .onCommand()]
- "commands_broadcastcommands": "BroadcastCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BroadcastCommands.java:L1 | neighbors=[BharatCore, bukkit, CommandExecutor, BroadcastCommands, Player, Sound]
- "commands_jailcommands": "JailCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/JailCommands.java:L1 | neighbors=[BharatCore, bukkit, JailCommands, ItemMeta, ItemStack, JailManager]
- "commands_messagecommands": "MessageCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MessageCommands.java:L1 | neighbors=[BharatCore, bukkit, MessageCommands, Player, PlayerProfile, Sound]
- "commands_policecommand_policecommand": "PoliceCommand" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/PoliceCommand.java:L21 | neighbors=[PoliceCommand.java, BharatPolice, .applyForCop(), .getColorArmor(), .givePoliceLoadout(), .PoliceCommand()]
- "commands_reportcommand": "ReportCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L1 | neighbors=[BharatCore, BharatMCSocial, ReportCommand, Player, ReportManager, SimpleCommand]
- "commands_zonecommand": "ZoneCommand.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/ZoneCommand.java:L1 | neighbors=[BharatRTP, bukkit, CommandExecutor, ZoneCommand, Location, Player]
- "commit:repo:github.com/brdshado/BharatMC@5b9f34e4e4c1ce4502646f42d754885a54b3a4ae": "5b9f34e Fix ItemFrame entity IDs, metadata field indices, and Slot serializatio…" | kind=Commit | source=git | neighbors=[BharatMC, be2031a Fix 1.20.2-1.20.4 RegistryData …, AbstractProtocolAdapter.java, Config1202ProtocolAdapter.java, Config1205ProtocolAdapter.java, Modern12111ProtocolAdapter.java]
- "commit:repo:github.com/brdshado/BharatMC@6404f60f345f3a24d0d28484cc75c12dbfb0111d": "6404f60 feat(core): implement robust limbo failover, redis telemetry and glist …" | kind=Commit | source=git | neighbors=[47211af fix(analytics): accurately clas…, BharatMC, f18bed0 feat(ticketing): unified multi-…, GlistCommand.java, LoginCommand.java, RegisterCommand.java]
- "commit:repo:github.com/brdshado/BharatMC@d4183b81baea23a1f2a9f0071be6b689bab0bd9c": "d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_WITH_LIGHT NBT decoding and add dynamic m…" | kind=Commit | source=git | neighbors=[c3dabcb fix(protocol): remove redundant…, BharatMC, 5b9f34e Fix ItemFrame entity IDs, metad…, EmbeddedAuthCoordinator.java, EmbeddedAuthSession.java, LoginCommand.java]
- "configs_datafolderconfigmanager_datafolderconfigmanager": "DataFolderConfigManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L10 | neighbors=[DataFolderConfigManager.java, .configure(), .createFiles(), .createFolder(), .DataFolderConfigManager(), .getConfigFile()]
- "configs_kitsconfigmanager": "KitsConfigManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, CommonConfig, KitsConfigManager, FileConfiguration, Kit, KitAction]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-013.json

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
