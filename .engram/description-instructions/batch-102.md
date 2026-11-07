# Node Description Batch 103 of 118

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
LANGUAGE: each entry has a `lang=` marker giving the language of its source.
Write that entry's description in EXACTLY that language. Do not translate to
a single common language — match each node's source language individually.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "scripts_design_system_rationale_948": "Main entry point for design system generation.\r \r     Args:\r         query: Sear" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L948 | neighbors=[generate_design_system()] | lang=en
- "scripts_design_system_rationale_987": "Slugify a name into a single safe path segment.\r \r     Only [a-z0-9_-] survives;" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L987 | neighbors=[safe_slug()] | lang=pt
- "scripts_design_system_rationale_998": "Write fully to a temp file, then publish atomically." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L998 | neighbors=[_write_persisted_file()] | lang=en
- "scripts_jq_shim_args": "args" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L170 | neighbors=[jq-shim.mjs] | lang=en
- "scripts_jq_shim_flags": "flags" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L173 | neighbors=[jq-shim.mjs] | lang=en
- "scripts_jq_shim_formatoutput": "formatOutput()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L162 | neighbors=[jq-shim.mjs] | lang=en
- "scripts_jq_shim_target": "target" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L196 | neighbors=[jq-shim.mjs] | lang=en
- "scripts_jq_shim_usageandexit": "usageAndExit()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L5 | neighbors=[jq-shim.mjs] | lang=en
- "scripts_openspec_args": "args" | kind=code-symbol | source=scripts/openspec.js:L5 | neighbors=[openspec.js] | lang=en
- "scripts_openspec_changesdir": "changesDir" | kind=code-symbol | source=scripts/openspec.js:L8 | neighbors=[openspec.js] | lang=en
- "scripts_openspec_fs": "fs" | kind=code-symbol | source=scripts/openspec.js:L2 | neighbors=[openspec.js] | lang=en
- "scripts_openspec_openspecdir": "openspecDir" | kind=code-symbol | source=scripts/openspec.js:L7 | neighbors=[openspec.js] | lang=en
- "scripts_openspec_path": "path" | kind=code-symbol | source=scripts/openspec.js:L3 | neighbors=[openspec.js] | lang=en
- "scripts_reasoning_contract_object_without_duplicates": "_object_without_duplicates()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/reasoning_contract.py:L58 | neighbors=[reasoning_contract.py] | lang=en
- "scripts_reasoning_contract_rationale_102": "Return deterministic mutations and an audit trail; never execute data." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/reasoning_contract.py:L102 | neighbors=[apply_decision_rules()] | lang=en
- "scripts_reasoning_contract_rationale_68": "Parse the canonical condition -> action-array representation." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/reasoning_contract.py:L68 | neighbors=[parse_decision_rules()] | lang=en
- "scripts_search_rationale_45": "Format results for Claude consumption (token-optimized)" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/search.py:L45 | neighbors=[format_output()] | lang=en
- "scripts_validate_data_rationale_1004": "Return every semantic data problem without terminating the process." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L1004 | neighbors=[validate()] | lang=en
- "scripts_validate_data_rationale_158": "Return WCAG contrast for two opaque six-digit sRGB colors." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L158 | neighbors=[contrast_ratio()] | lang=en
- "scripts_validate_data_rationale_806": "Validate curated-stack applicability and official high-impact sources." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L806 | neighbors=[_check_stack_freshness_contract()] | lang=en
- "security_securitymanager_securitymanager_clearsecuritydata": ".clearSecurityData()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L198 | neighbors=[SecurityManager] | lang=en
- "security_securitymanager_securitymanager_generateapikey": ".generateApiKey()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L92 | neighbors=[SecurityManager] | lang=en
- "security_securitymanager_securitymanager_getsecuritystats": ".getSecurityStats()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L190 | neighbors=[SecurityManager] | lang=en
- "security_securitymanager_securitymanager_iscommandsecure": ".isCommandSecure()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L158 | neighbors=[SecurityManager] | lang=en
- "security_securitymanager_securitymanager_sanitizeapikeyforlogging": ".sanitizeApiKeyForLogging()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L101 | neighbors=[SecurityManager] | lang=en
- "security_securitymanager_securitymanager_securitymanager": ".SecurityManager()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L31 | neighbors=[SecurityManager] | lang=en
- "serveranalyticstask": "ServerAnalyticsTask" | kind=code-symbol | neighbors=[BharatLogin] | lang=en
- "serverdetector": "ServerDetector" | kind=code-symbol | neighbors=[ConfigManager] | lang=en
- "service_bountyservice_bountyservice_acquireclaimlock": ".acquireClaimLock()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L45 | neighbors=[BountyService] | lang=en
- "service_bountyservice_bountyservice_bounty": ".bounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L108 | neighbors=[BountyService] | lang=en
- "service_bountyservice_bountyservice_bountyservice": ".BountyService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L38 | neighbors=[BountyService] | lang=en
- "service_bountyservice_bountyservice_newestbounties": ".newestBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L130 | neighbors=[BountyService] | lang=en
- "service_bountyservice_bountyservice_recentclaims": ".recentClaims()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L289 | neighbors=[BountyService] | lang=en
- "service_bountyservice_bountyservice_removebounty": ".removeBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L96 | neighbors=[BountyService] | lang=en
- "service_bountyservice_bountyservice_topbounties": ".topBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L119 | neighbors=[BountyService] | lang=en
- "service_bountyservice_bountyservice_tophunters": ".topHunters()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L141 | neighbors=[BountyService] | lang=en
- "service_bountyservice_bountyservice_wantedlevel": ".wantedLevel()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L300 | neighbors=[BountyService] | lang=en
- "service_coinflipmanager_coinflipmanager_clearcooldown": ".clearCooldown()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L72 | neighbors=[CoinFlipManager] | lang=en
- "service_coinflipmanager_coinflipmanager_coinflipmanager": ".CoinFlipManager()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L45 | neighbors=[CoinFlipManager] | lang=en
- "service_coinflipmanager_coinflipmanager_getactivecoinflips": ".getActiveCoinFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L271 | neighbors=[CoinFlipManager] | lang=en

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-102.json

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
