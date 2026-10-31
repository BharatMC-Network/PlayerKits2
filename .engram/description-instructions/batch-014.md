# Node Description Batch 15 of 115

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

- "api_playerkitsapi_playerkitsapi": "PlayerKitsAPI" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/PlayerKitsAPI.java:L10 | neighbors=[PlayerKitsAPI.java, .getKitCooldown(), .getOneTimeReady(), .getPlugin(), .PlayerKitsAPI(), PlayerKits2]
- "apiclient": "ApiClient" | kind=code-symbol | neighbors=[ServiceLocator.java, CommandJobManager.java, CommandJobManager, BharatSync.java, BharatSync, BharatSyncVelocity.java]
- "bmccoinflip": "BMCCoinFlip" | kind=code-symbol | neighbors=[CoinFlipCommand.java, CoinFlipCommand, GuiManager.java, GuiManager, CoinFlipManager.java, CoinFlipManager]
- "bountyservice": "BountyService" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, BmcBountyPlugin, BountyCommand.java, BountyCommand, GuiManager.java, GuiManager]
- "coinflip": "CoinFlip" | kind=code-symbol | neighbors=[CoinFlipApi.java, GuiManager.java, GuiListener.java, CoinFlipManager.java, CoinFlipManager, JoinResult]
- "command_bountycommand_bountycommand_add": ".add()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L67 | neighbors=[BountyCommand, .cooldown(), .parseAmount(), .use(), .onCommand(), .onTabComplete()]
- "commands_dndcommand": "DndCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L1 | neighbors=[BharatMCSocial, DndCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_emotecommand": "EmoteCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L1 | neighbors=[BharatMCSocial, EmoteCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_ignorecommand": "IgnoreCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L1 | neighbors=[BharatMCSocial, IgnoreCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_ignorelistcommand": "IgnoreListCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L1 | neighbors=[BharatMCSocial, IgnoreListCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_linkcommand_linkcommand": "LinkCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L16 | neighbors=[LinkCommand.java, BharatMCSocial, .execute(), .hasPermission(), .LinkCommand(), SimpleCommand]
- "commands_mailcommand": "MailCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L1 | neighbors=[BharatMCSocial, MailCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_msgcommand": "MsgCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L1 | neighbors=[BharatMCSocial, MsgCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_replycommand": "ReplyCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L1 | neighbors=[BharatMCSocial, ReplyCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_socialcommand": "SocialCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L1 | neighbors=[BharatMCSocial, SocialCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_statuscommand": "StatusCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L1 | neighbors=[BharatMCSocial, StatusCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commit:repo:github.com/brdshado/BharatMC@44ad086b76488717fdfbd853bb897f07ac5a38db": "44ad086 fix(core): remove terrain wait freeze, remove 250ms position spam, remo…" | kind=Commit | source=git | neighbors=[BharatMC, 41123c8 fix(embedded): fix LoginStart b…, 67962b1 clean: completely purge present…, EmbeddedAuthSession.java, BharatLogin.java, RedirectUtil.java]
- "commit:repo:github.com/brdshado/BharatMC@4b8bdbb12da026f70283eaae214af05d0a85adc3": "4b8bdbb Fix: Add active players to analytics payload and auto-wipe ghost player…" | kind=Commit | source=git | neighbors=[BharatMC, 17b125f feat: timezone from config, 5s …, 5513457 Fix proxy status clock desync, BharatLogin.java, BharatSync.java, ServerAnalyticsTask.java]
- "commit:repo:github.com/brdshado/BharatMC@67962b135ccb7fb3c59daa2926ff38dfae708b9c": "67962b1 clean: completely purge presentation, require-ping, and heavy password …" | kind=Commit | source=git | neighbors=[BharatMC, 44ad086 fix(core): remove terrain wait …, 81a9df8 clean: remove bloated 1.13 chec…, EmbeddedAuthSession.java, BharatLogin.java, AuthPresentationManager.java]
- "commit:repo:github.com/brdshado/BharatMC@be2031a2424bbb4d3cdab02a01fe71f0fe5ec9db": "be2031a Fix 1.20.2-1.20.4 RegistryData codec, 1.16.2-1.18.2 dimension tag, and …" | kind=Commit | source=git | neighbors=[5b9f34e Fix ItemFrame entity IDs, metad…, BharatMC, 84960bb Fix 1.21.2-1.21.4 held_item_slo…, EmbeddedAuthPacketCodec.java, AbstractProtocolAdapter.java, PreConfigProtocolAdapter.java]
- "commit:repo:github.com/brdshado/BharatMC@c6913abab91d9fdf80d2332fdbe0b4da58defa2d": "c6913ab fix(login): remove waiting limbo loop and auto-recover auth-limbo regis…" | kind=Commit | source=git | neighbors=[8ca08e3 fix(compatibility): use reflect…, BharatMC, 46b2e6f fix(fallback): disconnect playe…, EmbeddedAuthCoordinator.java, BharatLogin.java, RedirectUtil.java]
- "commit:repo:github.com/brdshado/BharatMC@c8edcdee469d5b045803faecf395fc58eab16872": "c8edcde Fix VoteReminder async and use Redis Pub/Sub for daily vote status fetc…" | kind=Commit | source=git | neighbors=[BharatMC, 166e706 Fix missing listener block for …, e8bab6a Update AuthUtils for multiple J…, BMCCommand.java, VoteReminderManager.java, RedisSyncManager.java]
- "config_configmanager_configmanager_automerge": ".autoMerge()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L943 | neighbors=[ConfigManager, .findEndOfSection(), .toYamlValueString(), .loadCoinsConfig(), .loadConfig(), .loadVerificationConfig()]
- "config_configmanager_configmanager_loadcoinsconfig": ".loadCoinsConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L740 | neighbors=[ConfigManager, .getCoinsConfig(), .autoMerge(), .requireKey(), .loadConfig(), .reloadCoinsConfig()]
- "config_configmanager_configmanager_loadverificationconfig": ".loadVerificationConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L703 | neighbors=[ConfigManager, .getVerificationConfig(), .loadConfig(), .autoMerge(), .requireKey(), .reloadVerificationConfig()]
- "config_serverdetector": "ServerDetector.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ServerDetector, Logger, ProxyServer, RegisteredServer, e77f6ba Permanent backup of BharatMC V5…]
- "configs_inventoryconfigmanager_inventoryconfigmanager_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L157 | neighbors=[InventoryConfigManager, .checkAndFix(), .checkClickCommands(), .configure(), .save(), .saveKitItemOnConfig()]
- "contract_contractservice_contractservice": "ContractService" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/contract/ContractService.java:L17 | neighbors=[ContractService.java, BmcBountyPlugin, .assignContracts(), .ContractService(), .start(), .stop()]
- "crypto_ecdhkeymanager_ecdhkeymanager_getorgeneratekeypair": ".getOrGenerateKeyPair()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L63 | neighbors=[ECDHKeyManager, .decrypt(), .encrypt(), .generateAndSaveKeyPair(), .loadKeyPair(), .getPublicKeyBase64()]
- "database_databasemanager_databasemanager_loghistoricalip": ".logHistoricalIp()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L582 | neighbors=[DatabaseManager, .initializeWebAccountPassword(), .err(), .getConnection(), .register(), .updateLogin()]
- "dependencies_metrics_jsonobject_tostring": ".toString()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L914 | neighbors=[JsonObject, .appendField(), .build(), .escape(), .Metrics(), .sendData()]
- "dependencies_metrics_metricsbase_submitdata": ".submitData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L336 | neighbors=[MetricsBase, .startSubmitting(), .getRequestJsonObject(), .appendField(), .build(), .sendData()]
- "donation_donationmanager": "DonationManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/donation/DonationManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, ComprehensivePlaceholderExpansion, DonationManager, JsonObject, e77f6ba Permanent backup of BharatMC V5…]
- "donation_donationmanager_donationmanager": "DonationManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/donation/DonationManager.java:L15 | neighbors=[DonationManager.java, BharatSync, .DonationManager(), .processDonation(), .processDonationFromJson(), .processDonationFromJsonObject()]
- "ecdhkeymanager": "ECDHKeyManager" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, MessageRouter.java, MessageRouter, BharatMCSocial.java, BharatMCSocial]
- "economy_economyhook": "EconomyHook.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/economy/EconomyHook.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CoinFlipPlugin, Economy, EconomyHook, e77f6ba Permanent backup of BharatMC V5…, OfflinePlayer]
- "edit_inventoryeditmanager_inventoryeditmanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L345 | neighbors=[InventoryEditManager, .clickCooldown(), .openInventory(), .setAutoArmor(), .setOneTime(), .setPermissionRequired()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_cleanupwaiting": ".cleanupWaiting()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L571 | neighbors=[EmbeddedAuthCoordinator, .cleanup(), .cancelAuthTimeout(), .detachSession(), .releaseAndRedirect(), .transitionToWaiting()]
- "embedded_embeddedauthsession_embeddedauthsession_handleplayrawpacket": ".handlePlayRawPacket()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L251 | neighbors=[EmbeddedAuthSession, .channelRead(), .readVarIntFromBuf(), .triggerDiscordBook(), .triggerTutorialBook(), .triggerWebsiteBook()]
- "error_errorhandler_errorstats": "ErrorStats" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L184 | neighbors=[ErrorHandler.java, .getCount(), .getLastError(), .getLastErrorTime(), .incrementCount(), .setLastError()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-014.json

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
