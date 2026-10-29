# Node Description Batch 32 of 206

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

- "redisclient": "RedisClient" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, RedisManager.java, RedisManager, SocialRedisManager.java, SocialRedisManager]
- "reflection_actionbar_actionbar": "ActionBar" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ActionBar.java:L61 | neighbors=[ActionBar.java, JavaPlugin, MethodHandle, .sendActionBar(), .sendActionBarWhile(), .sendAllActionBar()]
- "repository_databaserepository_databaserepository_getconnection": ".getConnection()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/repository/DatabaseRepository.java:L22 | neighbors=[DatabaseRepository, .createTables(), .getHistory(), .getStats(), .getTop(), .logFlip()]
- "routing_externallimboroutingtest": "ExternalLimboRoutingTest.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L1 | neighbors=[89322c9 fix(core): migrate to native pr…, Method, Player, RegisteredServer, ExternalLimboRoutingTest, ServerInfo]
- "scheduler_tickmanager": "TickManager.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, BukkitRunnable, DeluxeHubPlugin, TickListener, TickManager]
- "security_malwarescannermanager_malwarescannermanager_scanandquarantineonstartup": ".scanAndQuarantineOnStartup()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L84 | neighbors=[MalwareScannerManager, .printConsoleNoFindings(), .printConsoleSummary(), .quarantineDisable(), .scanAllPluginsJars(), .writeMalwareLog()]
- "service_coinflipmanager_coinflipmanager_create": ".create()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L77 | neighbors=[CoinFlipManager, .getEconomy(), .isOnCooldown(), .play(), .refund(), .saveActiveFlips()]
- "spectate_spectatemanager": "SpectateManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/spectate/SpectateManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, CombatManager, GameMode, Player, SpectateManager]
- "store_storemessagemanager": "StoreMessageManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreMessageManager.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, BharatCore, FileConfiguration, Player, StoreMessageManager, YamlConfiguration]
- "tasks_playerdatasavetask_playerdatasavetask": "PlayerDataSaveTask" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L6 | neighbors=[PlayerDataSaveTask.java, PlayerKits2, .end(), .execute(), .PlayerDataSaveTask(), .start()]
- "ui_arenaadmingui": "ArenaAdminGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ArenaAdminGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, LegacyComponentSerializer, Material, Player, ArenaAdminGui]
- "ui_cosmeticsgui_cosmeticsgui": "CosmeticsGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/CosmeticsGui.java:L16 | neighbors=[CosmeticsGui.java, .createCosmeticItem(), .openKillEffects(), .openKillMessages(), .openMain(), .openMatchIntros()]
- "ui_duelkitselectorgui": "DuelKitSelectorGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/DuelKitSelectorGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, LegacyComponentSerializer, Material, Player, DuelKitSelectorGui]
- "ui_duelroundselectorgui": "DuelRoundSelectorGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/DuelRoundSelectorGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, LegacyComponentSerializer, Material, Player, DuelRoundSelectorGui]
- "ui_kitselectorgui": "KitSelectorGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/KitSelectorGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, LegacyComponentSerializer, Material, Player, KitSelectorGui]
- "ui_trimeditorgui": "TrimEditorGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/TrimEditorGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, Material, Player, PlayerProfile, TrimEditorGui]
- "ui_tutorialgui": "TutorialGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/TutorialGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, LegacyComponentSerializer, Material, Player, TutorialGui]
- "util_asyncsaver_asyncsaver": "AsyncSaver" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L17 | neighbors=[AsyncSaver.java, BharatSync, SaveTask, .AsyncSaver(), .flushAll(), .scheduleSave()]
- "util_asyncsaver_savetask": "SaveTask" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L46 | neighbors=[AsyncSaver.java, FileConfiguration, .saveNow(), .SaveTask(), .schedule(), WrappedTask]
- "util_debuglogger_debuglogger_debug": ".debug()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L58 | neighbors=[DebugLogger, .coinsDebug(), .commandDebug(), .info(), .donorAnnouncementDebug(), .verificationDebug()]
- "util_enchantloreformatter_enchantloreformatter": "EnchantLoreFormatter" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/EnchantLoreFormatter.java:L11 | neighbors=[EnchantLoreFormatter.java, .EnchantLoreFormatter(), .format(), .prettyName(), .titleCase(), .toRoman()]
- "util_items": "Items.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Items.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, ItemMeta, ItemStack, Material, OfflinePlayer, Items]
- "util_messagemanager_messagemanager_getrawmessagelist": ".getRawMessageList()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L142 | neighbors=[MessageManager, .getMessageList(), .getBMCPrefix(), .getNestedValue(), .replacePrefixPlaceholders(), .sendMessageList()]
- "util_messagemanager_messagemanager_loadmessages": ".loadMessages()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L35 | neighbors=[MessageManager, .copyDefaultMessages(), .getMessage(), .MessageManager(), .reload(), .reloadMessages()]
- "util_minimessageutil_minimessageutil_getnmsclass": ".getNMSClass()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L1053 | neighbors=[MiniMessageUtil, .createActionBarPacket(), .createChatComponent(), .sendActionBarComponentPacket(), .sendActionBarPacket(), .sendComponentPacket()]
- "util_minimessageutil_minimessageutil_sendactionbarpacket": ".sendActionBarPacket()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L1020 | neighbors=[MiniMessageUtil, .sendActionBar(), .sendActionBarComponent(), .createActionBarPacket(), .createChatComponent(), .getNMSClass()]
- "util_threadmanager_threadmanager": "ThreadManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/ThreadManager.java:L13 | neighbors=[ThreadManager.java, BharatSync, .runAsync(), .schedule(), .shutdown(), .ThreadManager()]
- "utility_defaultfontinfo": "DefaultFontInfo.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/DefaultFontInfo.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, DefaultFontInfo(), getBoldLength(), getCharacter(), getDefaultFontInfo(), getLength()]
- "utility_placeholderutil": "PlaceholderUtil.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/PlaceholderUtil.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, Location, PlaceholderCache, Player, PlaceholderUtil]
- "utility_textutil_textutil": "TextUtil" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/TextUtil.java:L8 | neighbors=[TextUtil.java, .color(), .fromList(), .getCenteredMessage(), .getColor(), .joinString()]
- "utility_updatechecker_updatechecker": "UpdateChecker" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/UpdateChecker.java:L26 | neighbors=[UpdateChecker.java, Gson, JavaPlugin, Permission, .checkForUpdate(), .UpdateChecker()]
- "utils_cc_cc_parsemixed": ".parseMixed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L83 | neighbors=[CC, .broadcast(), .translate(), .parseMMLines(), .send(), .sendActionBar()]
- "utils_guiutils_guiutils": "GuiUtils" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/GuiUtils.java:L11 | neighbors=[GuiUtils.java, GuiItem, LegacyComponentSerializer, .createGlass(), .fillBorders(), .fillEmpty()]
- "utils_itembuilder": "ItemBuilder.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/ItemBuilder.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, ItemMeta, ItemStack, Material, ItemBuilder]
- "utils_locationutil": "LocationUtil.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/LocationUtil.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, Location, LocationUtil, World, Zone]
- "utils_locationutil_locationutil": "LocationUtil" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/LocationUtil.java:L16 | neighbors=[LocationUtil.java, .checkSafety(), .findInLoadedChunks(), .findSafeLocation(), .getNetherY(), .searchInBatches()]
- "utils_nativedialog": "NativeDialog.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/NativeDialog.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, Listener, NamedTextColor, Player, Plugin, NativeDialog]
- "utils_teamgui_teamgui_openteamlist": ".openTeamList()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L621 | neighbors=[TeamGUI, .openBedrockNoTeamGUI(), .openBedrockTeamInfo(), .createItem(), .createPlayerHead(), .openBedrockTeamList()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_handlevotifierevent": ".handleVotifierEvent()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L214 | neighbors=[BharatMCVoteVelocity, .broadcastVote(), .postVote(), .recordSeenService(), .updateVotePartyCache(), .registerNuVotifierListener()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L472 | neighbors=[BharatMCVoteVelocity, .copyDefaultConfigFromResources(), .loadSimpleYaml(), .parseCsvSet(), .defaultConfig(), .onProxyInitialization()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-031.json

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
