# Node Description Batch 27 of 127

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

- "managers_playerdatamanager_playerdatamanager_managejoin": ".manageJoin()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L186 | neighbors=[PlayerDataManager, .addPlayer(), .getPlayer(), .updatePlayerName()]
- "managers_updatecheckermanager_updatecheckermanager": "UpdateCheckerManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L11 | neighbors=[UpdateCheckerManager.java, .check(), .getLatestVersion(), .UpdateCheckerManager()]
- "managers_verifymanager_verifymanager_verifykit": ".verifyKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L72 | neighbors=[VerifyManager, .verify(), .verifyActions(), .verifyItem()]
- "messages_velocitymessagesender_velocitymessagesender_broadcastmessage": ".broadcastMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L108 | neighbors=[VelocityMessageSender, .replaceDonorPlaceholders(), .sendMessage(), .broadcastMessages()]
- "messages_velocitymessagesender_velocitymessagesender_sendmessagetoallplayersonserver": ".sendMessageToAllPlayersOnServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L295 | neighbors=[VelocityMessageSender, .sendMessagesToAllPlayersOnServerDelaye…, .sendMessage(), .sendMessageToAllPlayersOnServerDelayed…]
- "minecraftchannelidentifier": "MinecraftChannelIdentifier" | kind=code-symbol | neighbors=[BharatLogin, VelocityMessageSender.java, VelocityMessageSender, BharatSyncVelocity.java]
- "model_coinflip": "CoinFlip.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L1 | neighbors=[CoinFlip, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "model_kit": "Kit.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L1 | neighbors=[KitItem, Kit, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "model_kitaction": "KitAction.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L1 | neighbors=[KitItem, KitAction, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "namedtextcolor": "NamedTextColor" | kind=code-symbol | neighbors=[BMCVCommand.java, LinkCommand.java, VelocityMessageSender.java, VoteCommand.java]
- "namespacedkey": "NamespacedKey" | kind=code-symbol | neighbors=[KitItemManager.java, PinataManager.java, PinataManager, NMSManager.java]
- "pinata_pinataconfigmanager_pinataconfigmanager_toggleenabled": ".toggleEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L53 | neighbors=[PinataConfigManager, .getConfig(), .isEnabled(), .saveConfig()]
- "pinata_pinatamanager_pinatamanager_despawnpinata": ".despawnPinata()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L187 | neighbors=[PinataManager, .processHit(), .spawnPinata(), .onPinataDamage()]
- "placeholdermanager": "PlaceholderManager" | kind=code-symbol | neighbors=[BMCCommand.java, BMCCommand, MessageManager.java, MessageManager]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getglobalvotes": ".getGlobalVotes()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L512 | neighbors=[ComprehensivePlaceholderExpansion, .getCacheDuration(), .triggerBackgroundGlobalVotesRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getplayerpackages": ".getPlayerPackages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L622 | neighbors=[ComprehensivePlaceholderExpansion, .getCacheDuration(), .triggerBackgroundPackagesRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getplayervotes": ".getPlayerVotes()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L448 | neighbors=[ComprehensivePlaceholderExpansion, .getCacheDuration(), .triggerBackgroundVotesRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_gettopvoter": ".getTopVoter()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L900 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder(), .getCacheDuration(), .triggerBackgroundLeaderboardVotersRefr…]
- "playerdata": "PlayerData" | kind=code-symbol | neighbors=[PlayersConfigManager.java, MySQLConnection.java, PlayerDataManager.java, PlayerDataManager]
- "presentation_mappalette": "MapPalette.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/MapPalette.java:L1 | neighbors=[Color, MapPalette, 756b8cd docs: add comprehensive documen…, b420254 Fix 1.21.11 Auth-Limbo visual p…]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_writewrittenbookcontentcomponent": ".writeWrittenBookContentComponent()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L929 | neighbors=[AbstractProtocolAdapter, .createSetSlotWrittenBook(), .componentToNbt(), .writeVarInt()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_writecodecnbt": ".writeCodecNbt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L350 | neighbors=[PreConfigProtocolAdapter, .createJoinGame(), .getCodecResource(), .writeEmptyCodec()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_writedimensionnbt": ".writeDimensionNbt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L313 | neighbors=[PreConfigProtocolAdapter, .createJoinGame(), .getCodecResource(), .writeEmptyCodec()]
- "protocol_protocoladapterregistry": "ProtocolAdapterRegistry.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapterRegistry.java:L1 | neighbors=[ProtocolAdapterRegistry, ProtocolVersion, 756b8cd docs: add comprehensive documen…, f05fa83 fix(protocol): resolve 1.21.11 …]
- "protocoladapter": "ProtocolAdapter" | kind=code-symbol | neighbors=[EmbeddedAuthPacketCodec.java, EmbeddedAuthSession.java, AbstractProtocolAdapter, ProtocolAdapterRegistry]
- "query_vps_db": "query_vps_db.js" | kind=code-symbol | source=query_vps_db.js:L1 | neighbors=[9265454 feat(store): debounce reward re…, main(), { NodeSSH }, path]
- "read_db_settings": "read_db_settings.js" | kind=code-symbol | source=read_db_settings.js:L1 | neighbors=[13fe33d chore: update bharatmc-docs and…, main(), { NodeSSH }, path]
- "redisclient": "RedisClient" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, SocialRedisManager.java, SocialRedisManager]
- "redissyncmanager": "RedisSyncManager" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync, BharatSyncVelocity.java, BharatSyncVelocity]
- "scheduler_schedulerprovider": "SchedulerProvider.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/SchedulerProvider.java:L1 | neighbors=[Plugin, SchedulerProvider, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "scheduler_schedulerprovider_schedulerprovider": "SchedulerProvider" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/SchedulerProvider.java:L8 | neighbors=[SchedulerProvider.java, PluginScheduler, .getScheduler(), .isFolia()]
- "scratch_check_127_128": "scratch_check_127_128.js" | kind=code-symbol | source=scratch_check_127_128.js:L1 | neighbors=[9265454 feat(store): debounce reward re…, main(), { NodeSSH }, path]
- "scratch_check_actions": "scratch_check_actions.js" | kind=code-symbol | source=scratch_check_actions.js:L1 | neighbors=[13fe33d chore: update bharatmc-docs and…, { NodeSSH }, path, test()]
- "scratch_check_all_prepaid": "scratch_check_all_prepaid.js" | kind=code-symbol | source=scratch_check_all_prepaid.js:L1 | neighbors=[9265454 feat(store): debounce reward re…, main(), { NodeSSH }, path]
- "scratch_check_articles": "scratch_check_articles.js" | kind=code-symbol | source=scratch_check_articles.js:L1 | neighbors=[13fe33d chore: update bharatmc-docs and…, main(), { NodeSSH }, path]
- "scratch_check_duplicates": "scratch_check_duplicates.js" | kind=code-symbol | source=scratch_check_duplicates.js:L1 | neighbors=[13fe33d chore: update bharatmc-docs and…, { NodeSSH }, path, test()]
- "scratch_check_giftcards": "scratch_check_giftcards.js" | kind=code-symbol | source=scratch_check_giftcards.js:L1 | neighbors=[9265454 feat(store): debounce reward re…, main(), { NodeSSH }, path]
- "scratch_check_receipts": "scratch_check_receipts.js" | kind=code-symbol | source=scratch_check_receipts.js:L1 | neighbors=[9265454 feat(store): debounce reward re…, main(), { NodeSSH }, path]
- "scratch_check_redis": "scratch_check_redis.js" | kind=code-symbol | source=scratch_check_redis.js:L1 | neighbors=[13fe33d chore: update bharatmc-docs and…, { NodeSSH }, path, test()]
- "scratch_check_tables": "scratch_check_tables.js" | kind=code-symbol | source=scratch_check_tables.js:L1 | neighbors=[9265454 feat(store): debounce reward re…, main(), { NodeSSH }, path]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-026.json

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
