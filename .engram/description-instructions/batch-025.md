# Node Description Batch 26 of 115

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

- "minecraftchannelidentifier": "MinecraftChannelIdentifier" | kind=code-symbol | neighbors=[BharatLogin, VelocityMessageSender.java, VelocityMessageSender, BharatSyncVelocity.java]
- "model_coinflip": "CoinFlip.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CoinFlip, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "model_kit": "Kit.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItem, Kit, e77f6ba Permanent backup of BharatMC V5…]
- "model_kitaction": "KitAction.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItem, KitAction, e77f6ba Permanent backup of BharatMC V5…]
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
- "presentation_mappalette": "MapPalette.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/MapPalette.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Color, MapPalette, b420254 Fix 1.21.11 Auth-Limbo visual p…]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_writewrittenbookcontentcomponent": ".writeWrittenBookContentComponent()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L929 | neighbors=[AbstractProtocolAdapter, .createSetSlotWrittenBook(), .componentToNbt(), .writeVarInt()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_writecodecnbt": ".writeCodecNbt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L350 | neighbors=[PreConfigProtocolAdapter, .createJoinGame(), .getCodecResource(), .writeEmptyCodec()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_writedimensionnbt": ".writeDimensionNbt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L313 | neighbors=[PreConfigProtocolAdapter, .createJoinGame(), .getCodecResource(), .writeEmptyCodec()]
- "protocol_protocoladapterregistry": "ProtocolAdapterRegistry.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapterRegistry.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ProtocolAdapterRegistry, ProtocolVersion, f05fa83 fix(protocol): resolve 1.21.11 …]
- "protocoladapter": "ProtocolAdapter" | kind=code-symbol | neighbors=[EmbeddedAuthPacketCodec.java, EmbeddedAuthSession.java, AbstractProtocolAdapter, ProtocolAdapterRegistry]
- "redisclient": "RedisClient" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, SocialRedisManager.java, SocialRedisManager]
- "redissyncmanager": "RedisSyncManager" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync, BharatSyncVelocity.java, BharatSyncVelocity]
- "scheduler_schedulerprovider": "SchedulerProvider.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/SchedulerProvider.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Plugin, SchedulerProvider, e77f6ba Permanent backup of BharatMC V5…]
- "scheduler_schedulerprovider_schedulerprovider": "SchedulerProvider" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/SchedulerProvider.java:L8 | neighbors=[SchedulerProvider.java, PluginScheduler, .getScheduler(), .isFolia()]
- "scripts_core_bm25_fit": ".fit()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L302 | neighbors=[BM25, .tokenize(), _get_bm25(), Build BM25 index from documents]
- "scripts_core_contains_phrase": "_contains_phrase()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L589 | neighbors=[core.py, search(), detect_domain(), _rewrite_query_for_domain()]
- "scripts_core_exact_match_diagnostic": "_exact_match_diagnostic()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L721 | neighbors=[core.py, _normalize(), search(), search_stack()]
- "scripts_core_exact_row_identity": "_exact_row_identity()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L695 | neighbors=[core.py, _row_identities(), Return one row whose stable public iden…, search()]
- "scripts_core_exact_stack_identifier": "_exact_stack_identifier()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L925 | neighbors=[core.py, search(), Resolve a standalone API identifier eve…, search_stack()]
- "scripts_core_file_signature": "_file_signature()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L358 | neighbors=[core.py, _domain_keywords(), _get_bm25(), _load_csv_snapshot()]
- "scripts_core_load_product_keywords": "_load_product_keywords()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L538 | neighbors=[core.py, _domain_keywords(), _load_csv(), Return high-signal product labels/alias…]
- "scripts_core_passes_threshold": "_passes_threshold()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L473 | neighbors=[core.py, .score(), _query_coverage(), _suggest_terms()]
- "scripts_design_system_button_outline_text_color": "_button_outline_text_color()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L273 | neighbors=[design_system.py, _contrast_ratio(), format_master_md(), Primary for outline-button text when it…]
- "scripts_design_system_derive_dark_palette": "_derive_dark_palette()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L193 | neighbors=[design_system.py, _contrast_ratio(), Keep product brand tokens while derivin…, _select_palette_for_mode()]
- "scripts_design_system_designsystemgenerator_select_best_match": "._select_best_match()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L433 | neighbors=[DesignSystemGenerator, .generate(), ._resolve_style(), Select best matching result based on pr…]
- "scripts_design_system_format_markdown": "format_markdown()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L817 | neighbors=[design_system.py, _mode_support_labels(), generate_design_system(), Format design system as markdown.]
- "scripts_design_system_format_master_md": "format_master_md()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1101 | neighbors=[design_system.py, _button_outline_text_color(), persist_design_system(), Format design system as MASTER.md with …]
- "scripts_design_system_format_page_override_md": "format_page_override_md()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1406 | neighbors=[design_system.py, _generate_intelligent_overrides(), persist_design_system(), Format a page-specific override file wi…]
- "scripts_design_system_generate_intelligent_overrides": "_generate_intelligent_overrides()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1515 | neighbors=[design_system.py, format_page_override_md(), _detect_page_type(), Generate intelligent overrides based on…]
- "scripts_design_system_mode_support_labels": "_mode_support_labels()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L257 | neighbors=[design_system.py, format_ascii_box(), format_markdown(), Light/dark support labels that agree wi…]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-025.json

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
