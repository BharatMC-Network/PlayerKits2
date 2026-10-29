# Node Description Batch 2 of 206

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

- "protocol_abstractprotocoladapter_abstractprotocoladapter": "AbstractProtocolAdapter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L24 | neighbors=[AbstractProtocolAdapter.java, .AbstractProtocolAdapter(), .componentToNbt(), .createChunkBatchFinished(), .createChunkBatchStart(), .createEmptyChunk()]
- "protocol_protocoladapter_protocoladapter": "ProtocolAdapter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L11 | neighbors=[ProtocolAdapter.java, .createChunkBatchFinished(), .createChunkBatchStart(), .createEmptyChunk(), .createHeldItemSlot(), .createJoinGame()]
- "pvp_bharatpvp_bharatpvp": "BharatPVP" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/BharatPVP.java:L12 | neighbors=[BharatPVP.java, BountyManager, CombatManager, CombatTagManager, CosmeticManager, DatabaseManager]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion": "ComprehensivePlaceholderExpansion" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L22 | neighbors=[ComprehensivePlaceholderExpansion.java, BharatSync, BMCCoinApiClient, Cache, CachedData, PlaceholderExpansion]
- "javaplugin": "JavaPlugin" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2, BharatMCAPIImpl.java, BharatCore.java, BharatCore, DeluxeHubPlugin.java]
- "login_bharatlogin": "BharatLogin.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1 | neighbors=[101d30f Optimize reflection, fix concur…, 166e706 Fix missing listener block for …, 2a33a33 feat: redesign status monitor a…, 356cf71 Add purple ANSI colors to debug…, 404265d feat(diagnostics): add Diagnost…, 417f204 Fix NoClassDefFoundError by rem…]
- "sound": "Sound" | kind=code-symbol | neighbors=[CombatManager.java, CoinShopManager.java, CoinShopMenu.java, CoinShopMessageListener.java, BroadcastCommands.java, MessageCommands.java]
- "commands_bmccommand_bmccommand": "BMCCommand" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L27 | neighbors=[BMCCommand.java, BharatSync, BMCCoinApiClient, CommandExecutor, .BMCCommand(), .checkAndRegisterOperation()]
- "model_kit_kit": "Kit" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L9 | neighbors=[Kit.java, KitAction, KitItem, KitRequirements, .getClaimActions(), .getCooldown()]
- "namespacedkey": "NamespacedKey" | kind=code-symbol | neighbors=[SoundAction.java, CoinShopEditorCategoryMenu.java, CoinShopEditorCategoryMenu, CoinShopEditorMainMenu.java, CoinShopEditorMainMenu, CoinShopMainMenu.java]
- "playerprofile": "PlayerProfile" | kind=code-symbol | neighbors=[DuelCommand.java, FlyCommand.java, GodAdminCommand.java, HistoryCommand.java, MentionsCommand.java, MessageCommands.java]
- "simplecommand": "SimpleCommand" | kind=code-symbol | neighbors=[AuthCommand.java, AuthCommand, BaseAuthCommand.java, BaseAuthCommand, UserCommandRouter.java, UserCommandRouter]
- "jsonobject": "JsonObject" | kind=code-symbol | neighbors=[BharatMCAPIImpl.java, ArenaManager.java, BMCCommand.java, NetworkCommand.java, StaffProofCommand.java, DonationManager.java]
- "utils_teamgui_teamgui": "TeamGUI" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L23 | neighbors=[TeamGUI.java, NamespacedKey, .createItem(), .createPlayerHead(), .openAdminInspect(), .openBedrockAdminInspect()]
- "ajneb97_playerkits2_playerkits2": "PlayerKits2" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L23 | neighbors=[PlayerKits2.java, .getConfigsManager(), .getDependencyManager(), .getInventoryEditManager(), .getInventoryManager(), .getKitItemManager()]
- "database_redismanager_redismanager": "RedisManager" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L34 | neighbors=[RedisManager.java, Cache, .canSwitchMode(), .claimOwnership(), .clear2FAPending(), .clearAllSessions()]
- "bharatrtp": "BharatRTP" | kind=code-symbol | neighbors=[QueueCommand.java, QueueCommand, RtpCommand.java, RtpCommand, RtpQueueCommand.java, RtpQueueCommand]
- "listeners_pearlpedalhandler_pearlpedalhandler": "PearlPedalHandler" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L49 | neighbors=[PearlPedalHandler.java, BMCToolsPlugin, CustomItemService, FlightState, Listener, .applyCooldown()]
- "util_debuglogger_debuglogger_info": ".info()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L27 | neighbors=[DebugLogger, .apiRequest(), .apiResponse(), .cache(), .coins(), .command()]
- "commandexecutor": "CommandExecutor" | kind=code-symbol | neighbors=[MainCommand.java, MainCommand, BountyCommand.java, BountyCommand, CoinFlipCommand.java, CoinFlipCommand]
- "legacycomponentserializer": "LegacyComponentSerializer" | kind=code-symbol | neighbors=[FriendCommand.java, LastSeenCommand.java, ProfileCommand.java, LangManager.java, PearlPedalHandler.java, PlayerConnectionListener.java]
- "social_bharatmcsocial_bharatmcsocial": "BharatMCSocial" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L41 | neighbors=[BharatMCSocial.java, ECDHKeyManager, FriendManager, HttpClient, IgnoreManager, LangManager]
- "ranking_playerprofile_playerprofile": "PlayerProfile" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L7 | neighbors=[PlayerProfile.java, ModeStats, .computeTier(), .getArmorTrim(), .getArmorTrimsMap(), .getBaselineElo()]
- "action": "Action" | kind=code-symbol | neighbors=[ActionManager, ActionbarAction.java, ActionbarAction, BroadcastMessageAction.java, BroadcastMessageAction, CloseInventoryAction.java]
- "basemenu": "BaseMenu" | kind=code-symbol | neighbors=[CoinShopEditorCategoryMenu.java, CoinShopEditorCategoryMenu, CoinShopEditorItemMenu.java, CoinShopEditorItemMenu, CoinShopEditorMainMenu.java, CoinShopEditorMainMenu]
- "bharatmcsocial": "BharatMCSocial" | kind=code-symbol | neighbors=[DndCommand.java, DndCommand, EmoteCommand.java, EmoteCommand, FriendCommand.java, FriendCommand]
- "commands_perkcommands_perkcommands": "PerkCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L36 | neighbors=[PerkCommands.java, BharatCore, .anvil(), .cartography(), .clearInventory(), .condense()]
- "command_authcommand_authcommand": "AuthCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L13 | neighbors=[AuthCommand.java, BharatLogin, .AuthCommand(), .execute(), .findServer(), .handle2FAOff()]
- "manager_keyallmanager_keyallmanager": "KeyallManager" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L15 | neighbors=[KeyallManager.java, BharatKeyall, BukkitTask, KeyallMode, .broadcastApproach(), .checkMilestones()]
- "bharatlogin": "BharatLogin" | kind=code-symbol | neighbors=[BharatLoginProviderImpl.java, BharatLoginProviderImpl, AuthCommand.java, AuthCommand, BaseAuthCommand.java, BaseAuthCommand]
- "configurationsection": "ConfigurationSection" | kind=code-symbol | neighbors=[CoinShopEditorCategoryMenu.java, CoinShopEditorMainMenu.java, CoinShopMainMenu.java, CoinShopMenu.java, EmojiCommands.java, ChatColorMenu.java]
- "manager_combatmanager_combatmanager": "CombatManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L16 | neighbors=[CombatManager.java, BCTask, BharatCore, Location, .addFakeBlock(), .clearFakeBlocks()]
- "manager_flymanager_flymanager": "FlyManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L38 | neighbors=[FlyManager.java, BCTask, BharatCore, LandsHelper, Listener, .actionBar()]
- "world_worldprotect_worldprotect": "WorldProtect" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L39 | neighbors=[WorldProtect.java, FileConfiguration, Material, Module, .canBypass(), .onArmorStandInteract()]
- "commands_staffcommands_staffcommands": "StaffCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L19 | neighbors=[StaffCommands.java, BharatCore, .announce(), .autoVanish(), .burn(), .endersee()]
- "database_arenameta_arenameta": "ArenaMeta" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L6 | neighbors=[ArenaMeta.java, .ArenaMeta(), .getArenaType(), .getAuthor(), .getCenter(), .getCinematicPaths()]
- "listeners_antiexploitlistener_antiexploitlistener": "AntiExploitListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L34 | neighbors=[AntiExploitListener.java, BharatCore, bukkit, Listener, .AntiExploitListener(), .getConfig()]
- "pinata_pinataconfigmanager_pinataconfigmanager": "PinataConfigManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L14 | neighbors=[PinataConfigManager.java, BharatCore, BharatSync, FileConfiguration, .getConfig(), .getDeathBroadcastMessage()]
- "protocol_modern1212protocoladapter_modern1212protocoladapter": "Modern1212ProtocolAdapter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern1212ProtocolAdapter.java:L11 | neighbors=[Modern1212ProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .createPlayerPositionAndLook(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]
- "commit:repo:github.com/brdshado/BharatMC@b4202546710c918291179eac71186f9b83b0f0e2": "b420254 Fix 1.21.11 Auth-Limbo visual presentation, chunks, and entity metadata" | kind=Commit | source=git | neighbors=[BharatLoginProviderImpl.java, build.gradle, BharatMC, AuthCommand.java, c3dabcb fix(protocol): remove redundant…, EmbeddedAuthCoordinator.java]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-001.json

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
