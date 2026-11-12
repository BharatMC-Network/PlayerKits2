# Node Description Batch 1 of 127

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

- "branch:repo:github.com/brdshado/BharatMC#BharatMC": "BharatMC" | kind=Branch | source=git | neighbors=[001b661 chore: update root repository w…, 01912da Update bmc submodule: Generate …, 0454170 chore(submodule): update Bharat…, 0656f0a chore(submodule): update bmc po…, 06ab01c chore(submodule): bump bmc subm…, 0907cde chore: update bmc submodule for…]
- "commit:repo:github.com/brdshado/BharatMC@756b8cd1a1d477b2842c999e951ca3cbb6a7e045": "756b8cd docs: add comprehensive documentation, architecture specs, and commands" | kind=Commit | source=git | neighbors=[634f343 ci(core): add automated GitHub …, ActionBarAPI.java, MainCommand.java, PlayerKits2.java, AntiVpnManager.java, BharatLoginAPI.java]
- "commit:repo:github.com/brdshado/BharatMC@e77f6ba12ed2f9dab6ecc60f6bfdc5772d242a16": "e77f6ba Permanent backup of BharatMC V5.0" | kind=Commit | source=git | neighbors=[BharatMC, 4456bcf fix: add SchedulerUtil.BCTask n…, ActionBarAPI.java, MainCommand.java, PlayerKits2.java, BharatLoginAPI.java]
- "config_configmanager_configmanager": "ConfigManager" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L12 | neighbors=[ConfigManager.java, BharatSync, BharatSyncVelocity, .autoMerge(), .checkConfigVersion(), .cleanConfigValue()]
- "player": "Player" | kind=code-symbol | neighbors=[ActionBarAPI.java, MainCommand.java, BharatLoginProviderImpl.java, BharatMCAPI.java, BharatMCAPIImpl.java, ExpansionPlayerKits.java]
- "database_databasemanager_databasemanager": "DatabaseManager" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L26 | neighbors=[DatabaseManager.java, .activeContract(), .addBlacklist(), .addContribution(), .addIpWhitelist(), .addVpnWhitelist()]
- "commit:repo:github.com/brdshado/BharatMC@92654548660c3600d454118d6f6f6c3096a90422": "9265454 feat(store): debounce reward reminders, add interactive cross-server ca…" | kind=Commit | source=git | neighbors=[add_dedicated_category.js, annotate_guide.py, SocialApiClient.java, BmcBountyPlugin.java, BharatMC, capture_guide.py]
- "logger": "Logger" | kind=code-symbol | neighbors=[AntiVpnManager.java, AntiVpnManager, SocialApiClient.java, SocialApiClient, ClusterCoordinator.java, ClusterCoordinator]
- "login_bharatlogin_bharatlogin": "BharatLogin" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L53 | neighbors=[BharatLogin.java, AntiVpnManager, AuthCommand, AuthPresentationManager, Cache, ClusterCoordinator]
- "playerkits2": "PlayerKits2" | kind=code-symbol | neighbors=[ActionBarAPI.java, MainCommand, ExpansionPlayerKits.java, ExpansionPlayerKits, PlayerKitsAPI.java, PlayerKitsAPI]
- "commit:repo:github.com/brdshado/BharatMC@85d4ed955a74dd3fc61338c6452b6a93850f030f": "85d4ed9 Add Data Import/Export feature" | kind=Commit | source=git | neighbors=[mcp.json, BharatMC, 1b0cc3b Update bmc submodule, f14d151 Increase Role Management modal …, BharatMCAPIImpl.java, CoinFlipApi.java]
- "item_kititem_kititem": "KitItem" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L11 | neighbors=[KitItem.java, .clone(), .getAmount(), .getAttributes(), .getBannerData(), .getBookData()]
- "database_databasemanager_databasemanager_getconnection": ".getConnection()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L165 | neighbors=[DatabaseManager, .addBlacklist(), .addIpWhitelist(), .addVpnWhitelist(), .cleanupBedrockDuplicates(), .deleteStaleUsernameRows()]
- "sync_bharatsync_bharatsync": "BharatSync" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L38 | neighbors=[BharatSync.java, ApiClient, AsyncSaver, BackendMessageSender, BharatCoreHook, BharatMCAPI]
- "bharatsync": "BharatSync" | kind=code-symbol | neighbors=[BharatMCAPIImpl.java, BharatMCAPIImpl, BroadcastManager.java, BroadcastManager, BMCCommand.java, BMCCommand]
- "embedded_embeddedauthsession_embeddedauthsession": "EmbeddedAuthSession" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L72 | neighbors=[EmbeddedAuthSession.java, AuthState, Channel, ChannelInboundHandlerAdapter, .advanceState(), .cancelKeepAlive()]
- "gui_guimanager_guimanager": "GuiManager" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L27 | neighbors=[GuiManager.java, BmcBountyPlugin, BountyService, CoinFlipManager, CoinFlipPlugin, .closeAll()]
- "util_debuglogger_debuglogger": "DebugLogger" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L10 | neighbors=[DebugLogger.java, BharatSync, BharatSyncVelocity, Logger, .apiRequest(), .apiResponse()]
- "database_databasemanager_databasemanager_err": ".err()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L34 | neighbors=[DatabaseManager, .addBlacklist(), .addIpWhitelist(), .addVpnWhitelist(), .cleanupBedrockDuplicates(), .deleteStaleUsernameRows()]
- "jobs_commandjobmanager_commandjobmanager": "CommandJobManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L22 | neighbors=[CommandJobManager.java, ApiClient, BharatSync, BharatSyncVelocity, CommandValidator, .buildSuccessMessageKey()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter": "AbstractProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L24 | neighbors=[AbstractProtocolAdapter.java, .AbstractProtocolAdapter(), .componentToNbt(), .createChunkBatchFinished(), .createChunkBatchStart(), .createEmptyChunk()]
- "protocol_protocoladapter_protocoladapter": "ProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L11 | neighbors=[ProtocolAdapter.java, .createChunkBatchFinished(), .createChunkBatchStart(), .createEmptyChunk(), .createHeldItemSlot(), .createJoinGame()]
- "login_bharatlogin": "BharatLogin.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 9265454 feat(store): debounce reward re…, f0bd1f3 chore: organize root scripts in…, f95cf5d feat(social): shared redis conn…, AuthCommand, Cache]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion": "ComprehensivePlaceholderExpansion" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L22 | neighbors=[ComprehensivePlaceholderExpansion.java, BharatSync, BMCCoinApiClient, Cache, CachedData, PlaceholderExpansion]
- "bukkit": "bukkit" | kind=code-symbol | neighbors=[ActionBarAPI.java, MainCommand.java, PlayerKits2.java, BountyCommand.java, CoinFlipCommand.java, ContractService.java]
- "simplecommand": "SimpleCommand" | kind=code-symbol | neighbors=[AuthCommand.java, AuthCommand, BaseAuthCommand.java, BaseAuthCommand, UserCommandRouter.java, UserCommandRouter]
- "commands_bmccommand_bmccommand": "BMCCommand" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L27 | neighbors=[BMCCommand.java, BharatSync, BMCCoinApiClient, CommandExecutor, .BMCCommand(), .checkAndRegisterOperation()]
- "model_kit_kit": "Kit" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L9 | neighbors=[Kit.java, KitAction, KitItem, KitRequirements, .getClaimActions(), .getCooldown()]
- "database_redismanager_redismanager": "RedisManager" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L31 | neighbors=[RedisManager.java, Cache, .canSwitchMode(), .claimOwnership(), .clear2FAPending(), .clearAllSessions()]
- "ajneb97_playerkits2_playerkits2": "PlayerKits2" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L23 | neighbors=[PlayerKits2.java, .getConfigsManager(), .getDependencyManager(), .getInventoryEditManager(), .getInventoryManager(), .getKitItemManager()]
- "scripts_validate_data": "validate_data.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, _catalog_date(), _check_app_interface_contract(), _check_catalog_contract(), _check_catalog_summary(), _check_chart_contract()]
- "util_debuglogger_debuglogger_info": ".info()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L27 | neighbors=[DebugLogger, .apiRequest(), .apiResponse(), .cache(), .coins(), .command()]
- "bharatlogin": "BharatLogin" | kind=code-symbol | neighbors=[AntiVpnManager.java, AntiVpnManager, BharatLoginProviderImpl.java, BharatLoginProviderImpl, ClusterCoordinator.java, ClusterCoordinator]
- "bharatmcsocial": "BharatMCSocial" | kind=code-symbol | neighbors=[DndCommand.java, DndCommand, EmoteCommand.java, EmoteCommand, FriendCommand.java, FriendCommand]
- "social_bharatmcsocial_bharatmcsocial": "BharatMCSocial" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L42 | neighbors=[BharatMCSocial.java, ECDHKeyManager, FriendManager, HttpClient, IgnoreManager, LangManager]
- "command_authcommand_authcommand": "AuthCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L13 | neighbors=[AuthCommand.java, BharatLogin, .AuthCommand(), .execute(), .findServer(), .handle2FAOff()]
- "scripts_design_system_designsystemgenerator": "DesignSystemGenerator" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L283 | neighbors=[design_system.py, ._apply_reasoning(), ._build_style_lookup(), ._extract_results(), ._find_reasoning_rule(), .generate()]
- "api_socialapiclient_socialapiclient": "SocialApiClient" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L23 | neighbors=[SocialApiClient.java, .acceptFriendRequest(), .blockPlayer(), .declineFriendRequest(), .delete(), .fetchPublicKeys()]
- "pinata_pinataconfigmanager_pinataconfigmanager": "PinataConfigManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L14 | neighbors=[PinataConfigManager.java, BharatSync, FileConfiguration, .getConfig(), .getDeathBroadcastMessage(), .getHitPitch()]
- "protocol_modern1212protocoladapter_modern1212protocoladapter": "Modern1212ProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern1212ProtocolAdapter.java:L11 | neighbors=[Modern1212ProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .createPlayerPositionAndLook(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]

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
