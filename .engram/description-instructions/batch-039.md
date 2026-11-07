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
- "redis_socialeventenvelope": "SocialEventEnvelope.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, SocialEventEnvelope, 57f7de0 Phase 2A: BharatMCSocial - Lett…]
- "redis_socialstreamconsumer_socialstreamconsumer_consumeloop": ".consumeLoop()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L80 | neighbors=[SocialStreamConsumer, .processMessage(), .waitForLoginApi()]
- "redismanager": "RedisManager" | kind=code-symbol | neighbors=[BharatLoginProviderImpl.java, BharatLogin.java, BharatLogin]
- "redispubsubadapter": "RedisPubSubAdapter" | kind=code-symbol | neighbors=[RedisManager.java, RedisSyncManager.java, StoreSyncManager.java]
- "routing_externallimboroutingtest_externallimboroutingtest_setup": ".setUp()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L33 | neighbors=[ExternalLimboRoutingTest, .createMockPlayer(), .createMockServer()]
- "scheduler_pluginscheduler": "PluginScheduler.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, PluginScheduler, e77f6ba Permanent backup of BharatMC V5…]
- "scheduler_taskhandle": "TaskHandle.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/TaskHandle.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, TaskHandle, e77f6ba Permanent backup of BharatMC V5…]
- "scripts_core_project_row": "_project_row()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L713 | neighbors=[core.py, search(), search_stack()]
- "scripts_core_search_csv": "_search_csv()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L466 | neighbors=[core.py, Backward-compatible internal search tup…, _search_csv_detailed()]
- "scripts_core_style_search_destination": "_style_search_destination()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L736 | neighbors=[core.py, Resolve a deprecated in-domain alias, o…, search()]
- "scripts_core_valid_max_results": "_valid_max_results()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L717 | neighbors=[core.py, search(), search_stack()]
- "scripts_design_system_ansi_ljust": "ansi_ljust()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L650 | neighbors=[design_system.py, format_ascii_box(), Like str.ljust but accounts for zero-wi…]
- "scripts_design_system_designsystemgenerator_extract_results": "._extract_results()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L470 | neighbors=[DesignSystemGenerator, .generate(), Extract results list from search result…]
- "scripts_design_system_designsystemgenerator_find_reasoning_rule": "._find_reasoning_rule()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L382 | neighbors=[DesignSystemGenerator, ._apply_reasoning(), Find matching reasoning rule for a cate…]
- "scripts_design_system_designsystemgenerator_load_reasoning": "._load_reasoning()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L292 | neighbors=[DesignSystemGenerator, .__init__(), Load reasoning rules from CSV.]
- "scripts_design_system_designsystemgenerator_multi_domain_search": "._multi_domain_search()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L344 | neighbors=[DesignSystemGenerator, .generate(), Execute searches across multiple domain…]
- "scripts_design_system_designsystemgenerator_resolve_style": "._resolve_style()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L332 | neighbors=[DesignSystemGenerator, ._apply_reasoning(), ._select_best_match()]
- "scripts_design_system_detect_page_type": "_detect_page_type()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1621 | neighbors=[design_system.py, _generate_intelligent_overrides(), Detect page type from context and searc…]
- "scripts_design_system_filter_anti_patterns_for_mode": "_filter_anti_patterns_for_mode()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L246 | neighbors=[design_system.py, .generate(), Drop "avoid dark mode" advice once dark…]
- "scripts_design_system_hex_to_ansi": "hex_to_ansi()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L636 | neighbors=[design_system.py, format_ascii_box(), Convert hex color to ANSI True Color sw…]
- "scripts_design_system_query_wants_dark": "_query_wants_dark()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L180 | neighbors=[design_system.py, True when the query explicitly asks for…, _resolve_color_mode()]
- "scripts_design_system_resolve_dial": "_resolve_dial()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L90 | neighbors=[design_system.py, .generate(), Bucket a 1-10 dial value into its tier …]
- "scripts_design_system_safe_slug": "safe_slug()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L986 | neighbors=[design_system.py, persist_design_system(), Slugify a name into a single safe path …]
- "scripts_design_system_section_header": "section_header()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L658 | neighbors=[design_system.py, format_ascii_box(), Create a Unicode section separator: ├──…]
- "scripts_design_system_style_is_dark_primary": "_style_is_dark_primary()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L164 | neighbors=[design_system.py, True when a styles.csv row describes it…, _resolve_color_mode()]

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
