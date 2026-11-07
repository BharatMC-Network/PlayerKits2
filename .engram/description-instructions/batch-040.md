# Node Description Batch 41 of 118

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

- "scripts_design_system_write_persisted_file": "_write_persisted_file()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L997 | neighbors=[design_system.py, persist_design_system(), Write fully to a temp file, then publis…]
- "scripts_jq_shim_collectcustommodeldataselectcases": "collectCustomModelDataSelectCases()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L181 | neighbors=[jq-shim.mjs, walk(), evaluateFilter()]
- "scripts_jq_shim_collectitemdefinitionmodels": "collectItemDefinitionModels()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L92 | neighbors=[jq-shim.mjs, walk(), evaluateFilter()]
- "scripts_jq_shim_collectnestedfeaturerefs": "collectNestedFeatureRefs()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L83 | neighbors=[jq-shim.mjs, present(), evaluateFilter()]
- "scripts_jq_shim_collectrecursiveproperty": "collectRecursiveProperty()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L28 | neighbors=[jq-shim.mjs, collectBlockstateModels(), walk()]
- "scripts_jq_shim_collectsoundentries": "collectSoundEntries()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L75 | neighbors=[jq-shim.mjs, walk(), evaluateFilter()]
- "scripts_jq_shim_collectsounds": "collectSounds()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L58 | neighbors=[jq-shim.mjs, walk(), evaluateFilter()]
- "scripts_jq_shim_collecttemplatepoolelementrows": "collectTemplatePoolElementRows()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L95 | neighbors=[jq-shim.mjs, walk(), evaluateFilter()]
- "scripts_jq_shim_flattenoptionalfield": "flattenOptionalField()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L75 | neighbors=[jq-shim.mjs, evaluateFilter(), present()]
- "scripts_jq_shim_ispackversion": "isPackVersion()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L135 | neighbors=[jq-shim.mjs, evaluateFilter(), isInteger()]
- "scripts_jq_shim_packhasfield": "packHasField()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L140 | neighbors=[jq-shim.mjs, evaluateFilter(), isObject()]
- "scripts_reasoning_contract_parse_decision_rules": "parse_decision_rules()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/reasoning_contract.py:L67 | neighbors=[reasoning_contract.py, _validate_action(), Parse the canonical condition -> action…]
- "scripts_validate_data_check_color_contract": "_check_color_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L387 | neighbors=[validate_data.py, contrast_ratio(), _check_core_data_contract()]
- "scripts_validate_data_check_file": "_check_file()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L169 | neighbors=[validate_data.py, _read_rows(), validate()]
- "scripts_validate_data_check_icon_contract": "_check_icon_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L702 | neighbors=[validate_data.py, _check_core_data_contract(), _split()]
- "scripts_validate_data_check_phosphor_catalog": "_check_phosphor_catalog()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L600 | neighbors=[validate_data.py, _check_catalog_contract(), _catalog_date()]
- "scripts_validate_data_check_style_contract": "_check_style_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L231 | neighbors=[validate_data.py, _split(), validate()]
- "scripts_validate_data_font_families": "_font_families()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L436 | neighbors=[validate_data.py, _check_font_catalog(), _check_typography_contract()]
- "scripts_validate_data_imported_weights": "_imported_weights()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L449 | neighbors=[validate_data.py, _check_font_catalog(), _check_typography_contract()]
- "scripts_validate_data_valid_catalog_source_key": "_valid_catalog_source_key()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L873 | neighbors=[validate_data.py, _check_provenance(), _read_rows()]
- "scripts_validate_data_valid_dataset_source_key": "_valid_dataset_source_key()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L842 | neighbors=[validate_data.py, _check_provenance(), _read_rows()]
- "security_securitymanager_failedattempt_getcount": ".getCount()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L216 | neighbors=[FailedAttempt, .isRateLimited(), .recordFailedAttempt()]
- "serverinfo": "ServerInfo" | kind=code-symbol | neighbors=[EmbeddedAuthServer.java, EmbeddedAuthServer, ExternalLimboRoutingTest.java]
- "service_bountyservice_bountyservice_addbounty": ".addBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L53 | neighbors=[BountyService, .broadcastAdded(), .safeName()]
- "service_bountyservice_bountyservice_broadcastadded": ".broadcastAdded()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L338 | neighbors=[BountyService, .addBounty(), .safeName()]
- "service_bountyservice_bountyservice_checkclaimeligibility": ".checkClaimEligibility()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L249 | neighbors=[BountyService, .sameAddress(), .processBountyClaim()]
- "service_bountyservice_bountyservice_finishclaim": ".finishClaim()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L311 | neighbors=[BountyService, .releaseClaimLock(), .processBountyClaim()]
- "service_bountyservice_bountyservice_releaseclaimlock": ".releaseClaimLock()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L49 | neighbors=[BountyService, .finishClaim(), .processBountyClaim()]
- "service_coinflipmanager_coinflipmanager_cancel": ".cancel()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L232 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_cancelallfor": ".cancelAllFor()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L246 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_isoncooldown": ".isOnCooldown()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L55 | neighbors=[CoinFlipManager, .create(), .reserveForJoin()]
- "service_coinflipmanager_coinflipmanager_readstoredflips": ".readStoredFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L379 | neighbors=[CoinFlipManager, .loadActiveFlips(), .loadAndRefundPreviousFlips()]
- "service_coinflipmanager_coinflipmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L293 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "servicelocator": "ServiceLocator" | kind=code-symbol | neighbors=[BMCVCommand.java, BharatSyncVelocity.java, BharatSyncVelocity]
- "socialredismanager": "SocialRedisManager" | kind=code-symbol | neighbors=[SocialStreamConsumer, BharatMCSocial.java, BharatMCSocial]
- "status_pluginstatus": "PluginStatus.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, PluginStatus, e77f6ba Permanent backup of BharatMC V5…]
- "sync_bharatsync_bharatsync_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L73 | neighbors=[BharatSync, .registerServer(), .startScheduledTask()]
- "sync_bharatsync_bharatsync_startscheduledtask": ".startScheduledTask()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L288 | neighbors=[BharatSync, .onEnable(), .reloadPluginConfig()]
- "tests_test_catalog_refresh_catalogrefreshtest_icon_args": ".icon_args()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L52 | neighbors=[CatalogRefreshTest, .test_icon_manifest_normalizes_and_reco…, .test_icon_refresh_rejects_invalid_sche…]
- "tests_test_catalog_refresh_catalogrefreshtest_test_catalog_cross_check_uses_explicit_schema_without_font_file_urls": ".test_catalog_cross_check_uses_explicit_schema_without_font_file_urls()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L159 | neighbors=[CatalogRefreshTest, .font_args(), .run_command()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-040.json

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
