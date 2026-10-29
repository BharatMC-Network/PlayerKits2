# Node Description Batch 1 of 206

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

- "commit:repo:github.com/brdshado/BharatMC@e77f6ba12ed2f9dab6ecc60f6bfdc5772d242a16": "e77f6ba Permanent backup of BharatMC V5.0" | kind=Commit | source=git | neighbors=[Action.java, ActionManager.java, ActionBarAPI.java, ActionbarAction.java, BroadcastMessageAction.java, CloseInventoryAction.java]
- "player": "Player" | kind=code-symbol | neighbors=[Action.java, ActionManager.java, ActionBarAPI.java, ActionbarAction.java, BroadcastMessageAction.java, CloseInventoryAction.java]
- "bharatcore": "BharatCore" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, ChatPromptManager.java, ChatPromptManager, CoinShopCommand.java, CoinShopCommand, CoinShopEditorCategoryMenu.java]
- "bukkit": "bukkit" | kind=code-symbol | neighbors=[ActionBarAPI.java, BroadcastMessageAction.java, ConsoleCommandAction.java, GamemodeAction.java, SoundAction.java, MainCommand.java]
- "listener": "Listener" | kind=code-symbol | neighbors=[CombatManager.java, CombatManager, ChatPromptManager.java, ChatPromptManager, PerkCommands.java, PerkCommands]
- "bharatpvp": "BharatPVP" | kind=code-symbol | neighbors=[ArenaManager.java, ArenaManager, CombatManager.java, CombatManager, CombatTagManager.java, CombatTagManager]
- "commit:repo:github.com/brdshado/BharatMC@85d4ed955a74dd3fc61338c6452b6a93850f030f": "85d4ed9 Add Data Import/Export feature" | kind=Commit | source=git | neighbors=[mcp.json, BharatMCAPIImpl.java, CoinFlipApi.java, BharatCore.java, build.gradle, BharatPolice.java]
- "bharatcore_bharatcore_bharatcore": "BharatCore" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L21 | neighbors=[BharatCore.java, AFKManager, AFKZoneManager, AuditManager, BCTask, .getAfkManager()]
- "itemstack": "ItemStack" | kind=code-symbol | neighbors=[InventorySnapshot.java, CoinShopCommand.java, CoinShopEditorCategoryMenu.java, CoinShopEditorMainMenu.java, CoinShopMainMenu.java, CoinShopMenu.java]
- "commit:repo:github.com/brdshado/BharatMC@f18bed09a838e4aca4ccac36cc3a569ff8b2f0bf": "f18bed0 feat(ticketing): unified multi-server ticket engine driven by web admin…" | kind=Commit | source=git | neighbors=[6404f60 feat(core): implement robust li…, BharatCore.java, BharatMC, ChatPromptManager.java, CoinShopCommand.java, CoinShopEditorCategoryMenu.java]
- "config_configmanager_configmanager": "ConfigManager" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L12 | neighbors=[ConfigManager.java, BharatSync, BharatSyncVelocity, .autoMerge(), .checkConfigVersion(), .cleanConfigValue()]
- "database_databasemanager_databasemanager": "DatabaseManager" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L23 | neighbors=[DatabaseManager.java, BharatPVP, .activeContract(), .addBlacklist(), .addCoins(), .addContribution()]
- "material": "Material" | kind=code-symbol | neighbors=[CombatManager.java, CoinShopCommand.java, CoinShopEditorCategoryMenu.java, CoinShopEditorItemMenu.java, CoinShopEditorMainMenu.java, CoinShopMainMenu.java]
- "branch:repo:github.com/brdshado/BharatMC#BharatMC": "BharatMC" | kind=Branch | source=git | neighbors=[0bd9921 Fix RoleManagementPage UI sizin…, 0e32948 revert: remove SchedulerUtil BC…, 101d30f Optimize reflection, fix concur…, 166e706 Fix missing listener block for …, 17b125f feat: timezone from config, 5s …, 1b0cc3b Update bmc submodule]
- "location": "Location" | kind=code-symbol | neighbors=[ArenaManager.java, ActiveMatch, CombatManager.java, DuelMatch, ArenaTemplate, CameraPath]
- "model_playerprofile_playerprofile": "PlayerProfile" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L9 | neighbors=[PlayerProfile.java, .addBalance(), .addClaimedPlaytimeLevel(), .addDeath(), .addFlyTimeBank(), .addFlyTimeElapsed()]
- "inventory": "Inventory" | kind=code-symbol | neighbors=[CoinShopEditorCategoryMenu.java, CoinShopEditorCategoryMenu, CoinShopEditorItemMenu.java, CoinShopEditorItemMenu, CoinShopEditorMainMenu.java, CoinShopEditorMainMenu]
- "model_team_team": "Team" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L11 | neighbors=[Team.java, Inventory, Location, MemberStats, .addAlly(), .addDeath()]
- "database_databasemanager_databasemanager_getconnection": ".getConnection()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L165 | neighbors=[DatabaseManager, .addBlacklist(), .addCoins(), .addIpWhitelist(), .addVpnWhitelist(), .cleanupBedrockDuplicates()]
- "commit:repo:github.com/brdshado/BharatMC@b228fc54aa6c1055c3b81d1c1aab52e3465b259e": "b228fc5 Sync: SEO improvements and various plugin updates" | kind=Commit | source=git | neighbors=[67c1ce7 Update bmc submodule: fix pg ty…, fix.py, BharatCore.java, BharatRTP.java, old_location_util_content.java, read_spark.js]
- "logger": "Logger" | kind=code-symbol | neighbors=[SocialApiClient.java, SocialApiClient, ConfigManager.java, ConfigManager, ServerDetector.java, ServerDetector]
- "fileconfiguration": "FileConfiguration" | kind=code-symbol | neighbors=[MainCommand.java, DeluxeHubPlugin.java, BroadcastManager.java, BroadcastManager, CommandManager.java, CommandManager]
- "deluxehubplugin": "DeluxeHubPlugin" | kind=code-symbol | neighbors=[Action.java, ActionManager.java, ActionManager, ActionbarAction.java, BroadcastMessageAction.java, CloseInventoryAction.java]
- "login_bharatlogin_bharatlogin": "BharatLogin" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L53 | neighbors=[BharatLogin.java, AntiVpnManager, AuthCommand, AuthPresentationManager, Cache, ConnectionContext]
- "playerkits2": "PlayerKits2" | kind=code-symbol | neighbors=[ActionBarAPI.java, MainCommand, ExpansionPlayerKits.java, ExpansionPlayerKits, PlayerKitsAPI.java, PlayerKitsAPI]
- "item_kititem_kititem": "KitItem" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L11 | neighbors=[KitItem.java, .clone(), .getAmount(), .getAttributes(), .getBannerData(), .getBookData()]
- "commit:repo:github.com/brdshado/BharatMC@166e706b034b15b83d1f3be1335c787fa7444c4a": "166e706 Fix missing listener block for VOTE_STATUS_RESPONSE in RedisSyncManager" | kind=Commit | source=git | neighbors=[BharatCore.java, BharatKeyall.java, BharatMC, CoinFlipCommand.java, BroadcastCommands.java, EconomyCommands.java]
- "yamlconfiguration": "YamlConfiguration" | kind=code-symbol | neighbors=[BroadcastManager.java, ChatPromptManager.java, CoinShopCommand.java, CoinShopEditorCategoryMenu.java, CoinShopEditorItemMenu.java, CoinShopEditorMainMenu.java]
- "sync_bharatsync_bharatsync": "BharatSync" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L38 | neighbors=[BharatSync.java, ApiClient, AsyncSaver, BackendMessageSender, BharatCoreHook, BharatMCAPI]
- "bharatsync": "BharatSync" | kind=code-symbol | neighbors=[BharatMCAPIImpl.java, BharatMCAPIImpl, BroadcastManager.java, BroadcastManager, BMCCommand.java, BMCCommand]
- "manager_teammanager_teammanager": "TeamManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L15 | neighbors=[TeamManager.java, BharatCore, .acceptAlly(), .addLog(), .addMailboxItem(), .addMember()]
- "commands_teamcommands_teamcommands": "TeamCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L22 | neighbors=[TeamCommands.java, BharatCore, .accept(), .adminForceDisband(), .adminForceJoin(), .adminInspect()]
- "commit:repo:github.com/brdshado/BharatMC@8020bf46ae2e48f88b62330028edbfc4e4ced2f4": "8020bf4 feat(core): implement vanish privacy tab/mention protection, persistent…" | kind=Commit | source=git | neighbors=[BharatLoginProviderImpl.java, BharatMCAPI.java, TransactionResult.java, BharatCore.java, build.gradle, BharatMC]
- "embedded_embeddedauthsession_embeddedauthsession": "EmbeddedAuthSession" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L72 | neighbors=[EmbeddedAuthSession.java, AuthState, Channel, ChannelInboundHandlerAdapter, .advanceState(), .cancelKeepAlive()]
- "itemmeta": "ItemMeta" | kind=code-symbol | neighbors=[JailCommands.java, PerkCommands.java, PoliceCommand.java, InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditKitItemsManager.java]
- "util_debuglogger_debuglogger": "DebugLogger" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L10 | neighbors=[DebugLogger.java, BharatSync, BharatSyncVelocity, Logger, .apiRequest(), .apiResponse()]
- "gui_guimanager_guimanager": "GuiManager" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L26 | neighbors=[GuiManager.java, BmcBountyPlugin, BMCCoinFlip, BountyService, CoinFlipManager, CoinFlipPlugin]
- "database_databasemanager_databasemanager_err": ".err()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L34 | neighbors=[DatabaseManager, .addBlacklist(), .addIpWhitelist(), .addVpnWhitelist(), .cleanupBedrockDuplicates(), .deleteStaleUsernameRows()]
- "jobs_commandjobmanager_commandjobmanager": "CommandJobManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L22 | neighbors=[CommandJobManager.java, ApiClient, BharatSync, BharatSyncVelocity, CommandValidator, .buildSuccessMessageKey()]
- "manager_configmanager_configmanager": "ConfigManager" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/ConfigManager.java:L6 | neighbors=[ConfigManager.java, BharatCore, BharatPolice, BMCOrders, FileConfiguration, Location]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-000.json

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
