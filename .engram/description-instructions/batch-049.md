# Node Description Batch 50 of 206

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

- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getplayervotes": ".getPlayerVotes()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L448 | neighbors=[ComprehensivePlaceholderExpansion, .getCacheDuration(), .triggerBackgroundVotesRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_gettopvoter": ".getTopVoter()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L900 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder(), .getCacheDuration(), .triggerBackgroundLeaderboardVotersRefr…]
- "player_pvpmode_pvpmode_removeplayer": ".removePlayer()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L396 | neighbors=[PvPMode, .onLeave(), .onPlayerDeath(), .onWorldChange()]
- "playerdata": "PlayerData" | kind=code-symbol | neighbors=[PlayersConfigManager.java, MySQLConnection.java, PlayerDataManager.java, PlayerDataManager]
- "presentation_generatediagnosticimage": "GenerateDiagnosticImage.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateDiagnosticImage.java:L1 | neighbors=[c3dabcb fix(protocol): remove redundant…, BufferedImage, Color, GenerateDiagnosticImage]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_writewrittenbookcontentcomponent": ".writeWrittenBookContentComponent()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L929 | neighbors=[AbstractProtocolAdapter, .createSetSlotWrittenBook(), .componentToNbt(), .writeVarInt()]
- "protocol_joingamecompatibilitytest": "JoinGameCompatibilityTest.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/JoinGameCompatibilityTest.java:L1 | neighbors=[c3dabcb fix(protocol): remove redundant…, ByteBuf, JoinGameCompatibilityTest, ProtocolVersion]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_writecodecnbt": ".writeCodecNbt()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L350 | neighbors=[PreConfigProtocolAdapter, .createJoinGame(), .getCodecResource(), .writeEmptyCodec()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_writedimensionnbt": ".writeDimensionNbt()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L313 | neighbors=[PreConfigProtocolAdapter, .createJoinGame(), .getCodecResource(), .writeEmptyCodec()]
- "protocoladapter": "ProtocolAdapter" | kind=code-symbol | neighbors=[EmbeddedAuthPacketCodec.java, EmbeddedAuthSession.java, AbstractProtocolAdapter, ProtocolAdapterRegistry]
- "ranking_elodecaytask_elodecaytask": "EloDecayTask" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/EloDecayTask.java:L18 | neighbors=[EloDecayTask.java, BharatPVP, .EloDecayTask(), .schedule()]
- "redissyncmanager": "RedisSyncManager" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync, BharatSyncVelocity.java, BharatSyncVelocity]
- "reflection_titles": "Titles.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/Titles.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, MethodHandle, Player, Titles]
- "reflection_titles_titles": "Titles" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/Titles.java:L54 | neighbors=[Titles.java, MethodHandle, .clearTitle(), .sendTitle()]
- "repository_databaserepository": "DatabaseRepository.java" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/repository/DatabaseRepository.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BharatCore, BMCCoinFlip, DatabaseRepository]
- "scheduler_schedulerprovider_schedulerprovider": "SchedulerProvider" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/SchedulerProvider.java:L8 | neighbors=[SchedulerProvider.java, PluginScheduler, .getScheduler(), .isFolia()]
- "securerandom": "SecureRandom" | kind=code-symbol | neighbors=[SecurityManager.java, SecurityManager, CoinFlipManager.java, CoinFlipManager]
- "security_securitymanager": "SecurityManager.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, SecureRandom, FailedAttempt, SecurityManager]
- "security_securitymanager_failedattempt": "FailedAttempt" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L207 | neighbors=[SecurityManager.java, .getCount(), .getLastAttempt(), .increment()]
- "security_securitymanager_securitymanager_isratelimited": ".isRateLimited()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L112 | neighbors=[SecurityManager, .getCount(), .getLastAttempt(), .validateApiKey()]
- "security_securitymanager_securitymanager_recordfailedattempt": ".recordFailedAttempt()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L130 | neighbors=[SecurityManager, .getCount(), .increment(), .validateApiKey()]
- "securitymanager": "SecurityManager" | kind=code-symbol | neighbors=[BMCVCommand.java, ServiceLocator.java, ApiClient.java, ApiClient]
- "service_bountyservice_bountyservice_processbountyclaim": ".processBountyClaim()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L167 | neighbors=[BountyService, .checkClaimEligibility(), .finishClaim(), .releaseClaimLock()]
- "service_bountyservice_bountyservice_safename": ".safeName()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L352 | neighbors=[BountyService, .addBounty(), .broadcastAdded(), .stats()]
- "service_coinflipmanager_coinflipmanager_play": ".play()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L311 | neighbors=[CoinFlipManager, .create(), .finish(), .reserveForJoin()]
- "storage_orderdatabase_orderdatabase_initializeconnection": ".initializeConnection()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L48 | neighbors=[OrderDatabase, .close(), .getConnection(), .OrderDatabase()]
- "storage_orderdatabase_orderdatabase_loadwithquery": ".loadWithQuery()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L226 | neighbors=[OrderDatabase, .loadAllActive(), .fromResultSet(), .getConnection()]
- "store_storemessagemanager_storemessagemanager_send": ".send()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreMessageManager.java:L51 | neighbors=[StoreMessageManager, .getPrefix(), .getStringList(), .sendFormattedLine()]
- "tasks_playerdatasavetask": "PlayerDataSaveTask.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BukkitRunnable, PlayerKits2, PlayerDataSaveTask]
- "tracking_expirationtracker_expirationtracker_start": ".start()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L25 | neighbors=[ExpirationTracker, .scanDroppedItems(), .scanPlayer(), .stop()]
- "ui_arenaadmingui_arenaadmingui": "ArenaAdminGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ArenaAdminGui.java:L14 | neighbors=[ArenaAdminGui.java, LegacyComponentSerializer, .open(), .openArenaEditor()]
- "ui_cosmeticsgui_cosmeticsgui_createcosmeticitem": ".createCosmeticItem()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/CosmeticsGui.java:L157 | neighbors=[CosmeticsGui, .openKillEffects(), .openKillMessages(), .openMatchIntros()]
- "ui_cosmeticsgui_cosmeticsgui_openmain": ".openMain()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/CosmeticsGui.java:L18 | neighbors=[CosmeticsGui, .openKillEffects(), .openKillMessages(), .openMatchIntros()]
- "ui_kiteditorgui_kiteditorgui": "KitEditorGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/KitEditorGui.java:L17 | neighbors=[KitEditorGui.java, LegacyComponentSerializer, .open(), .saveCustomLayout()]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager_handleauthenticatedjoin": ".handleAuthenticatedJoin()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L57 | neighbors=[LobbyHotbarManager, .refreshHotbar(), .onLobbyJoin(), .onPlayerAuthenticated()]
- "ui_scoreboardmanager_scoreboardmanager_startupdater": ".startUpdater()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ScoreboardManager.java:L117 | neighbors=[ScoreboardManager, .ScoreboardManager(), .updateAllTablists(), .updateBoard()]
- "ui_scoreboardmanager_scoreboardmanager_updatealltablists": ".updateAllTablists()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ScoreboardManager.java:L38 | neighbors=[ScoreboardManager, .startUpdater(), .parseLegacy(), .updateTabSorting()]
- "ui_trimeditorgui_trimeditorgui": "TrimEditorGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/TrimEditorGui.java:L11 | neighbors=[TrimEditorGui.java, .openArmorSelector(), .openMaterialSelector(), .openPatternSelector()]
- "util_asynchelper_asynchelper": "AsyncHelper" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncHelper.java:L17 | neighbors=[AsyncHelper.java, .AsyncHelper(), .run(), .supply()]
- "util_authutils_authutils_checkbedrockdetailed": ".checkBedrockDetailed()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L294 | neighbors=[AuthUtils, .isBedrockUsername(), .isFloodgateConnection(), .isFloodgateId()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-049.json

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
