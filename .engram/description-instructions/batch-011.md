# Node Description Batch 12 of 127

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

- "managers_ignoremanager_ignoremanager": "IgnoreManager" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L11 | neighbors=[IgnoreManager.java, Cache, Logger, .addToCache(), .IgnoreManager(), .isBlocked()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager": "InventoryRequirementsManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L19 | neighbors=[InventoryRequirementsManager.java, InventoryManager, .configureRequirementsItem(), .InventoryRequirementsManager(), .replaceRequirementsMessageVariable(), .requirementsInventoryBuy()]
- "managers_messagerouter_messagerouter_routeprivatemessage": ".routePrivateMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L67 | neighbors=[MessageRouter, .createFallbackEncryption(), .isPurged(), .isRateLimited(), .sendActionBar(), .sendChat()]
- "managers_playerdatamanager_playerdatamanager_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L40 | neighbors=[PlayerDataManager, .addPlayer(), .manageJoin(), .manageLeave(), .resetKitForPlayer(), .setKitBought()]
- "managers_redismanager": "RedisManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L1 | neighbors=[BharatSync, JedisPool, JedisPubSub, JsonObject, RedisManager, 756b8cd docs: add comprehensive documen…]
- "managers_redismanager_redismanager": "RedisManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L17 | neighbors=[RedisManager.java, BharatSync, JedisPool, .connect(), .handleIncomingMessage(), .RedisManager()]
- "messages_backendmessagesender_backendmessagesender_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L33 | neighbors=[BackendMessageSender, .broadcastMessage(), .sendDelayedMessage(), .sendDelayedMessages(), .sendMessages(), .sendMessagesWithDelay()]
- "messages_velocitymessagesender_velocitymessagesender_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L53 | neighbors=[VelocityMessageSender, .broadcastMessage(), .sendDelayedMessage(), .sendDelayedMessages(), .sendMessages(), .sendMessageToAllPlayersOnServer()]
- "model_dailymission_dailymission": "DailyMission" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/DailyMission.java:L6 | neighbors=[DailyMission.java, .DailyMission(), .getDay(), .getPlayerId(), .getProgress(), .isClaimed()]
- "model_playerdata_playerdata_getkit": ".getKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L57 | neighbors=[PlayerData, .getName(), .getKitCooldown(), .getKitHasBought(), .getKitOneTime(), .setKitBought()]
- "pinata_pinatamanager_pinatamanager_processhit": ".processHit()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L334 | neighbors=[PinataManager, .onPinataDamage(), .createQuestScroll(), .despawnPinata(), .giveCash(), .giveCoins()]
- "pkbaseerror": "PKBaseError" | kind=code-symbol | neighbors=[VerifyManager, PKInvalidItem, PKInventoryDefaultNotExistsError, PKInventoryInvalidKitError, PKInventoryInvalidSlotError, PKInventoryNotExistsError]
- "placeholder_bountyexpansion": "BountyExpansion.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L1 | neighbors=[BmcBountyPlugin, Bounty, HunterStats, BountyExpansion, PlaceholderExpansion, Player]
- "placeholderexpansion": "PlaceholderExpansion" | kind=code-symbol | neighbors=[ExpansionPlayerKits.java, ExpansionPlayerKits, BountyExpansion.java, BountyExpansion, ComprehensivePlaceholderExpansion.java, ComprehensivePlaceholderExpansion]
- "protocol_presentationpacketbuilder": "PresentationPacketBuilder.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L1 | neighbors=[ByteBuf, PresentationPacketBuilder, ProtocolVersion, 756b8cd docs: add comprehensive documen…, 44f2d67 fix(login): resolve auth-limbo …, 5b9f34e Fix ItemFrame entity IDs, metad…]
- "redis_socialstreamconsumer": "SocialStreamConsumer.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L1 | neighbors=[Logger, SocialStreamConsumer, SocialConfig, cfd4cbc chore(BharatMC V5.0): automated…, f95cf5d feat(social): shared redis conn…, 756b8cd docs: add comprehensive documen…]
- "scheduler": "Scheduler" | kind=code-symbol | neighbors=[BountyCommand.java, ContractService.java, GuiManager.java, PlayerListener.java, VelocityMessageSender.java, VelocityMessageSender]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl": "BukkitSchedulerImpl" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L10 | neighbors=[BukkitSchedulerImpl.java, Plugin, PluginScheduler, .BukkitSchedulerImpl(), .runTask(), .runTaskForEntity()]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl": "FoliaSchedulerImpl" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L10 | neighbors=[FoliaSchedulerImpl.java, Plugin, PluginScheduler, .FoliaSchedulerImpl(), .runTask(), .runTaskForEntity()]
- "scripts_core_rewrite_query_for_domain": "_rewrite_query_for_domain()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L595 | neighbors=[core.py, Apply only explicit, semantic rewrites …, .tokenize(), .vocabulary(), _contains_phrase(), _domain_keywords()]
- "scripts_jq_shim_isobject": "isObject()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L10 | neighbors=[jq-shim.mjs, collectBlockstateModels(), collectModelTextureEntries(), evaluateFilter(), isLegacySupportedFormats(), isSupportedFormats()]
- "scripts_jq_shim_walk": "walk()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L18 | neighbors=[jq-shim.mjs, collectCustomModelDataSelectCases(), collectItemDefinitionModels(), collectRecursiveProperty(), collectSoundEntries(), collectSounds()]
- "statefulredispubsubconnection": "StatefulRedisPubSubConnection" | kind=code-symbol | neighbors=[ClusterCoordinator.java, ClusterCoordinator, RedisManager.java, RedisSyncManager.java, RedisSyncManager, StoreSyncManager.java]
- "sync_storesyncmanager_storesyncmanager": "StoreSyncManager" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L17 | neighbors=[StoreSyncManager.java, BharatLogin, StatefulRedisPubSubConnection, .handleAuthEvent(), .onPluginMessage(), .start()]
- "tests_test_core": "test_core.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L1 | neighbors=[TestBm25CoreBehavior, TestDiagnosticsContracts, TestDomainDetection, TestPersistence, TestReasoningMatch, TestSearchDomains]
- "tests_test_core_testtokenizer": "TestTokenizer" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L31 | neighbors=[test_core.py, BM25, DesignSystemGenerator, .test_boundary_safe_nav_normalization_p…, .test_punctuation_and_uk_variants_norma…, .test_short_domain_terms_are_kept()]
- "tests_test_data_contracts": "test_data_contracts.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L1 | neighbors=[read_rows(), split_values(), style_identities(), TestGeneratedCatalogContract, TestLandingAndStackContract, TestReasoningContract]
- "tests_test_design_system_mode_testendtoendcoherence": "TestEndToEndCoherence" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py:L144 | neighbors=[test_design_system_mode.py, The exact reproduction from issue #428., DesignSystemGenerator, .test_dark_query_does_not_advise_agains…, .test_dark_query_foreground_is_lighter_…, .test_dark_query_gets_a_dark_background…]
- "tests_test_design_system_mode_testlightresultoutputcoherence": "TestLightResultOutputCoherence" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py:L194 | neighbors=[test_design_system_mode.py, A light result that avoids dark mode mu…, DesignSystemGenerator, .setUpClass(), .test_ascii_box_lines_never_overflow_th…, .test_dark_support_is_qualified_when_th…]
- "titles_titleapi": "TitleAPI.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/libs/titles/TitleAPI.java:L1 | neighbors=[Listener, MessagesManager, Player, TitleAPI, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "util_asyncsaver": "AsyncSaver.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L1 | neighbors=[BharatSync, FileConfiguration, AsyncSaver, SaveTask, 756b8cd docs: add comprehensive documen…, 166e706 Fix missing listener block for …]
- "util_authdebug_authdebug": "AuthDebug" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L9 | neighbors=[AuthDebug.java, Logger, .AuthDebug(), .invariantViolation(), .isDebugEnabled(), .log()]
- "util_cancellabletask": "CancellableTask.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/CancellableTask.java:L1 | neighbors=[BharatLogin, ScheduledTask, CancellableTask, 756b8cd docs: add comprehensive documen…, 101d30f Optimize reflection, fix concur…, 8020bf4 feat(core): implement vanish pr…]
- "util_messagemanager": "MessageManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L1 | neighbors=[BharatSync, BharatSyncVelocity, LegacyComponentSerializer, PlaceholderManager, Player, MessageManager]
- "utils_actionutils": "ActionUtils.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L1 | neighbors=[MessagesManager, Method, Player, PlayerKits2, ActionUtils, 756b8cd docs: add comprehensive documen…]
- "utils_jsonmessage_jsonmessage": "JSONMessage" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/JSONMessage.java:L12 | neighbors=[JSONMessage.java, BaseComponent, Player, .hover(), .JSONMessage(), .send()]
- "utils_otherutils": "OtherUtils.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L1 | neighbors=[Color, MessagesManager, Player, PlayerKits2, OtherUtils, 756b8cd docs: add comprehensive documen…]
- "utils_otherutils_otherutils": "OtherUtils" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L12 | neighbors=[OtherUtils.java, .addRangeToList(), .getFireworkColorFromName(), .getTime(), .isLegacy(), .isNew()]
- "utils_playerutils": "PlayerUtils.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/PlayerUtils.java:L1 | neighbors=[ItemStack, Player, PlayerKits2, PlayerUtils, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "velocity_votecommand_votecommand": "VoteCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteCommand.java:L15 | neighbors=[VoteCommand.java, BharatMCVoteVelocity, SimpleCommand, .execute(), .hasPermission(), .suggest()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-011.json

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
