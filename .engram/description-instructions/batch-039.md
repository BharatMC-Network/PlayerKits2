# Node Description Batch 40 of 118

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

- "pinata_pinataconfigmanager_pinataconfigmanager_setradius": ".setRadius()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L63 | neighbors=[PinataConfigManager, .getConfig(), .saveConfig()]
- "pinata_pinatamanager_pinatamanager_createquestscroll": ".createQuestScroll()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L107 | neighbors=[PinataManager, .precacheItems(), .processHit()]
- "pinata_pinatamanager_pinatamanager_findsafespawn": ".findSafeSpawn()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L198 | neighbors=[PinataManager, .spawnPinata(), .startBoundaryCheck()]
- "pinata_pinatamanager_pinatamanager_onpinatadamage": ".onPinataDamage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L282 | neighbors=[PinataManager, .processHit(), .despawnPinata()]
- "pinata_pinatamanager_pinatamanager_pinatamanager": ".PinataManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L48 | neighbors=[PinataManager, .precacheItems(), .startBoundaryCheck()]
- "pinata_pinatamanager_pinatamanager_precacheitems": ".precacheItems()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L93 | neighbors=[PinataManager, .PinataManager(), .createQuestScroll()]
- "pinata_pinatamanager_pinatamanager_spawnpinata": ".spawnPinata()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L122 | neighbors=[PinataManager, .despawnPinata(), .findSafeSpawn()]
- "pinata_pinatamanager_pinatamanager_startboundarycheck": ".startBoundaryCheck()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L58 | neighbors=[PinataManager, .PinataManager(), .findSafeSpawn()]
- "placeholder_bountyexpansion_bountyexpansion_onplaceholderrequest": ".onPlaceholderRequest()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L47 | neighbors=[BountyExpansion, .rank(), .targetName()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_formatcoins": ".formatCoins()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L436 | neighbors=[ComprehensivePlaceholderExpansion, .getPlayerBalance(), .getTopCoinHolder()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getmonthlydonator": ".getMonthlyDonator()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1175 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder(), .triggerBackgroundMonthlyDonatorsRefres…]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_gettopdonator": ".getTopDonator()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1078 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder(), .triggerBackgroundLeaderboardDonatorsRe…]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getvotepartyprogressbar": ".getVotePartyProgressBar()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L864 | neighbors=[ComprehensivePlaceholderExpansion, .getVotePartyStatus(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundleaderboardcoinsrefresh": ".triggerBackgroundLeaderboardCoinsRefresh()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1033 | neighbors=[ComprehensivePlaceholderExpansion, .getTopCoinHolder(), .syncNpcs()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundleaderboarddonatorsrefresh": ".triggerBackgroundLeaderboardDonatorsRefresh()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1127 | neighbors=[ComprehensivePlaceholderExpansion, .getTopDonator(), .syncNpcs()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundleaderboardvotersrefresh": ".triggerBackgroundLeaderboardVotersRefresh()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L943 | neighbors=[ComprehensivePlaceholderExpansion, .getTopVoter(), .syncNpcs()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundmonthlydonatorsrefresh": ".triggerBackgroundMonthlyDonatorsRefresh()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1224 | neighbors=[ComprehensivePlaceholderExpansion, .getMonthlyDonator(), .syncNpcs()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundvotepartyrefresh": ".triggerBackgroundVotePartyRefresh()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L807 | neighbors=[ComprehensivePlaceholderExpansion, .getVotePartyStatus(), .invalidateVotePartyCache()]
- "placeholders_placeholdermanager_placeholdermanager_getplayerpackages": ".getPlayerPackages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L190 | neighbors=[PlaceholderManager, .getCachedData(), .replaceBMCPlaceholders()]
- "placeholders_placeholdermanager_placeholdermanager_getplayerrank": ".getPlayerRank()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L236 | neighbors=[PlaceholderManager, .getCachedData(), .replaceBMCPlaceholders()]
- "placeholders_placeholdermanager_placeholdermanager_getservertotalcoins": ".getServerTotalCoins()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L308 | neighbors=[PlaceholderManager, .getCachedData(), .replaceBMCPlaceholders()]
- "placeholders_placeholdermanager_placeholdermanager_gettotalplayerswithcoins": ".getTotalPlayersWithCoins()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L272 | neighbors=[PlaceholderManager, .getCachedData(), .replaceBMCPlaceholders()]
- "playerdatakit": "PlayerDataKit" | kind=code-symbol | neighbors=[PlayersConfigManager.java, MySQLConnection.java, PlayerData]
- "playerdatamanager": "PlayerDataManager" | kind=code-symbol | neighbors=[MainCommand.java, PlayerKits2, PlayerKitsAPI.java]
- "playersconfigmanager": "PlayersConfigManager" | kind=code-symbol | neighbors=[ConfigsManager, MigrationManager.java, PlayerDataManager.java]
- "presentation_authpresentationmanager_authpresentationmanager_loadallimages": ".loadAllImages()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L96 | neighbors=[AuthPresentationManager, .loadTilesFromFile(), getFilename()]
- "presentation_generateauthimages_authscene": "AuthScene" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L11 | neighbors=[GenerateAuthImages.java, Color, .AuthScene()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_componenttonbt": ".componentToNbt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L973 | neighbors=[AbstractProtocolAdapter, .jsonObjectToNbt(), .writeWrittenBookContentComponent()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createchunkbatchfinished": ".createChunkBatchFinished()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L607 | neighbors=[AbstractProtocolAdapter, .getChunkBatchFinishedPacketId(), .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createhelditemslot": ".createHeldItemSlot()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L864 | neighbors=[AbstractProtocolAdapter, .getHeldItemSlotPacketId(), .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createopenbook": ".createOpenBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L1043 | neighbors=[AbstractProtocolAdapter, .getOpenBookPacketId(), .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createopenscreen": ".createOpenScreen()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L507 | neighbors=[AbstractProtocolAdapter, .writeNbtComponent(), .writeVarInt()]
- "protocol_joingamecompatibilitytest_joingamecompatibilitytest": "JoinGameCompatibilityTest" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/JoinGameCompatibilityTest.java:L16 | neighbors=[JoinGameCompatibilityTest.java, .supportedVersions(), .testJoinGameDecodeAcrossAllVersions()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getplayerpositionandlookpacketid": ".getPlayerPositionAndLookPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L76 | neighbors=[Modern26xProtocolAdapter, .createPlayerPositionAndLook(), .shift()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_createjoingame": ".createJoinGame()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L238 | neighbors=[PreConfigProtocolAdapter, .writeCodecNbt(), .writeDimensionNbt()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_getcodecresource": ".getCodecResource()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L24 | neighbors=[PreConfigProtocolAdapter, .writeCodecNbt(), .writeDimensionNbt()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_writeemptycodec": ".writeEmptyCodec()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L345 | neighbors=[PreConfigProtocolAdapter, .writeCodecNbt(), .writeDimensionNbt()]
- "protocol_presentationpacketbuilder_presentationpacketbuilder_createitemframemetadatapacket": ".createItemFrameMetadataPacket()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L175 | neighbors=[PresentationPacketBuilder, .getFilledMapItemId(), .getMapIdComponentType()]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest_testplaypacketsagainstvelocitydecoder": ".testPlayPacketsAgainstVelocityDecoder()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L24 | neighbors=[ProtocolCompatibilityInspectionTest, .testPacket(), .testTypedPacketEncoding()]
- "redis_redissyncmanager_redissyncmanager_initialize": ".initialize()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L53 | neighbors=[RedisSyncManager, .startListener(), .RedisSyncManager()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-039.json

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
