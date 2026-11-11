# Node Description Batch 13 of 121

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

- "command_baseauthcommand_baseauthcommand": "BaseAuthCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L11 | neighbors=[BaseAuthCommand.java, BharatLogin, .BaseAuthCommand(), .execute(), .executeCommand(), .suggest()]
- "command_usercommandrouter_usercommandrouter": "UserCommandRouter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L11 | neighbors=[UserCommandRouter.java, BaseAuthCommand, .execute(), .hasPermission(), .suggest(), .UserCommandRouter()]
- "commands_dndcommand_dndcommand": "DndCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L9 | neighbors=[DndCommand.java, BharatMCSocial, .DndCommand(), .execute(), .hasPermission(), .suggest()]
- "commands_emotecommand_emotecommand": "EmoteCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L13 | neighbors=[EmoteCommand.java, BharatMCSocial, .EmoteCommand(), .execute(), .hasPermission(), .suggest()]
- "commands_friendcommand": "FriendCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L1 | neighbors=[BharatMCSocial, FriendCommand, LegacyComponentSerializer, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…]
- "commands_ignorecommand_ignorecommand": "IgnoreCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L14 | neighbors=[IgnoreCommand.java, BharatMCSocial, .execute(), .hasPermission(), .IgnoreCommand(), .suggest()]
- "commands_ignorelistcommand_ignorelistcommand": "IgnoreListCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L9 | neighbors=[IgnoreListCommand.java, BharatMCSocial, .execute(), .hasPermission(), .IgnoreListCommand(), .suggest()]
- "commands_lastseencommand_lastseencommand": "LastSeenCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L12 | neighbors=[LastSeenCommand.java, BharatMCSocial, .execute(), .LastSeenCommand(), .leg(), .suggest()]
- "commands_msgcommand": "MsgCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L1 | neighbors=[BharatMCSocial, MsgCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, efb57cb feat(social): tier-prioritized …]
- "commands_msgcommand_msgcommand": "MsgCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L9 | neighbors=[MsgCommand.java, BharatMCSocial, .execute(), .hasPermission(), .MsgCommand(), .suggest()]
- "commands_profilecommand_profilecommand": "ProfileCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L12 | neighbors=[ProfileCommand.java, BharatMCSocial, .execute(), .leg(), .ProfileCommand(), .suggest()]
- "commands_replycommand_replycommand": "ReplyCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L13 | neighbors=[ReplyCommand.java, BharatMCSocial, .execute(), .hasPermission(), .ReplyCommand(), .suggest()]
- "commands_socialcommand_socialcommand": "SocialCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L9 | neighbors=[SocialCommand.java, BharatMCSocial, .execute(), .hasPermission(), .SocialCommand(), .suggest()]
- "commands_votecommand": "VoteCommand.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/VoteCommand.java:L1 | neighbors=[BharatSync, CommandExecutor, VoteCommand, MessageManager, Player, 756b8cd docs: add comprehensive documen…]
- "commit:repo:github.com/brdshado/BharatMC@67bc0cec9d2498099be123a171ef320163b7d1c1": "67bc0ce feat: implement force_execute flag to bypass offline player and server …" | kind=Commit | source=git | neighbors=[BharatMC, 84057ec Update bmc submodule with lates…, 2a040d9 fix: all staff/perk commands ac…, CommandJob.java, CommandJobManager.java, PinataConfigManager.java]
- "commit:repo:github.com/brdshado/BharatMC@84960bbc3efc8adf4a9c8530b17ee03f03a0fca7": "84960bb Fix 1.21.2-1.21.4 held_item_slot and packet IDs causing ViaVersion SET_…" | kind=Commit | source=git | neighbors=[BharatMC, c8cd2a2 feat: shortlink redirection sys…, be2031a Fix 1.20.2-1.20.4 RegistryData …, AbstractProtocolAdapter.java, Modern1212ProtocolAdapter.java, Modern26xProtocolAdapter.java]
- "commit:repo:github.com/brdshado/BharatMC@93f0350ad60e25dcd8935c662710f2b99a95615d": "93f0350 feat(achievements): move achievements to profile dashboard (/profile/ac…" | kind=Commit | source=git | neighbors=[85079f4 chore: update bmc submodule wit…, BharatMC, check_vps_order75.js, abcb644 fix(bharatcore): update Bharat-…, deploy_vps_donations.js, extract_jsx.py]
- "commit:repo:github.com/brdshado/BharatMC@b228fc54aa6c1055c3b81d1c1aab52e3465b259e": "b228fc5 Sync: SEO improvements and various plugin updates" | kind=Commit | source=git | neighbors=[BharatMC, e8bab6a Update AuthUtils for multiple J…, 67c1ce7 Update bmc submodule: fix pg ty…, ReportCommand.java, CommandJobManager.java, PlayerListener.java]
- "configs_mainconfigmanager": "MainConfigManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommonConfig, MainConfigManager, FileConfiguration, Kit, PlayerKits2]
- "configs_messagesconfigmanager": "MessagesConfigManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommonConfig, MessagesConfigManager, FileConfiguration, MessagesManager, PlayerKits2]
- "crypto_ecdhkeymanager": "ECDHKeyManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L1 | neighbors=[51b5c06 feat(social): bridge in-game /m…, 756b8cd docs: add comprehensive documen…, f2bd984 fix(social): sync bmc submodule…, ECDHKeyManager, EncryptedMessage, Logger]
- "databasemanager": "DatabaseManager" | kind=code-symbol | neighbors=[BharatLoginProviderImpl.java, BmcBountyPlugin.java, BmcBountyPlugin, BharatLogin.java, BharatLogin, BountyService.java]
- "dependencies_metrics_jsonobjectbuilder": "JsonObjectBuilder" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L721 | neighbors=[Metrics.java, .appendField(), .appendFieldUnescaped(), .appendNull(), .build(), .escape()]
- "discord_bot_index": "index.js" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/discord-bot/index.js:L1 | neighbors=[756b8cd docs: add comprehensive documen…, client, { Client, GatewayIntentBits, ActionRowB…, config, Redis, sub]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L103 | neighbors=[InventoryEditActionsEditManager, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickEditAction(), .getActionSlot(), .getType()]
- "edit_inventoryeditmanager_inventoryeditmanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L78 | neighbors=[InventoryEditManager, .clickInventory(), .setActionItemLore(), .setAutoArmor(), .setCooldown(), .setOneTime()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_releaseandredirect": ".releaseAndRedirect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L436 | neighbors=[EmbeddedAuthCoordinator, .onPlayReady(), .cleanup(), .cleanupWaiting(), .isAuthenticated(), .sendMessage()]
- "embedded_embeddedauthsession_embeddedauthsession_handleloginpluginresponsedirect": ".handleLoginPluginResponseDirect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L487 | neighbors=[EmbeddedAuthSession, .handleLoginPluginResponse(), .advanceState(), .enterPlay(), .readString(), .readVarInt()]
- "error_errorhandler": "ErrorHandler.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ErrorCategory(), ErrorHandler, ErrorSeverity(), ErrorStats, getDescription()]
- "gui_guimanager_guimanager_createanimationinventory": ".createAnimationInventory()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L204 | neighbors=[GuiManager, .fill(), .namedItem(), .replace(), .safeSet(), .updateAnimation()]
- "gui_guimanager_guimanager_openbedrockmain": ".openBedrockMain()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L374 | neighbors=[GuiManager, .openBedrockSelfBounty(), .openBounties(), .openHistory(), .openHunters(), .openStats()]
- "gui_guimanager_guimanager_openconfirm": ".openConfirm()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L83 | neighbors=[GuiManager, .coinFlipItem(), .fill(), .namedItem(), .replace(), .safeSet()]
- "gui_guimanager_guimanager_opensearch": ".openSearch()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L104 | neighbors=[GuiManager, .decorate(), .formatTime(), .openBedrockSearch(), .sound(), .value()]
- "http_enhancedapiclient_enhancedapiclient": "EnhancedApiClient" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/http/EnhancedApiClient.java:L18 | neighbors=[EnhancedApiClient.java, Gson, .EnhancedApiClient(), .sendHeartbeat(), .sendStatusReport(), .testConnection()]
- "impl_crackedcommand": "CrackedCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/CrackedCommand.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BaseAuthCommand, BharatLogin, CrackedCommand, Player, 85d4ed9 Add Data Import/Export feature]
- "impl_premiumcommand": "PremiumCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/PremiumCommand.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BaseAuthCommand, BharatLogin, PremiumCommand, Player, 85d4ed9 Add Data Import/Export feature]
- "impl_twofactorcommand_twofactorcommand": "TwoFactorCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L17 | neighbors=[TwoFactorCommand.java, BaseAuthCommand, .executeCommand(), .resolveSecret(), .sendFallbackQR(), .suggest()]
- "impl_unregistercommand": "UnregisterCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/UnregisterCommand.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BaseAuthCommand, BharatLogin, UnregisterCommand, Player, 85d4ed9 Add Data Import/Export feature]
- "integrations_kitintegrationmanager": "KitIntegrationManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, KitIntegrationManager, KitResult, Logger, Player]
- "integrations_kitintegrationmanager_kitintegrationmanager": "KitIntegrationManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L13 | neighbors=[KitIntegrationManager.java, BharatSync, .getAvailableKits(), .giveKit(), .isInventoryFull(), .KitIntegrationManager()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-012.json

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
