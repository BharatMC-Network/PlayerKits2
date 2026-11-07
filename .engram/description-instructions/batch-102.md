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
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "scripts_openspec_openspecdir": "openspecDir" | kind=code-symbol | source=scripts/openspec.js:L7 | neighbors=[openspec.js]
- "scripts_openspec_path": "path" | kind=code-symbol | source=scripts/openspec.js:L3 | neighbors=[openspec.js]
- "scripts_reasoning_contract_object_without_duplicates": "_object_without_duplicates()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/reasoning_contract.py:L58 | neighbors=[reasoning_contract.py]
- "scripts_reasoning_contract_rationale_102": "Return deterministic mutations and an audit trail; never execute data." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/reasoning_contract.py:L102 | neighbors=[apply_decision_rules()]
- "scripts_reasoning_contract_rationale_68": "Parse the canonical condition -> action-array representation." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/reasoning_contract.py:L68 | neighbors=[parse_decision_rules()]
- "scripts_search_rationale_45": "Format results for Claude consumption (token-optimized)" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/search.py:L45 | neighbors=[format_output()]
- "scripts_validate_data_rationale_1004": "Return every semantic data problem without terminating the process." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L1004 | neighbors=[validate()]
- "scripts_validate_data_rationale_158": "Return WCAG contrast for two opaque six-digit sRGB colors." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L158 | neighbors=[contrast_ratio()]
- "scripts_validate_data_rationale_806": "Validate curated-stack applicability and official high-impact sources." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L806 | neighbors=[_check_stack_freshness_contract()]
- "security_securitymanager_securitymanager_clearsecuritydata": ".clearSecurityData()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L198 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_generateapikey": ".generateApiKey()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L92 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_getsecuritystats": ".getSecurityStats()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L190 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_iscommandsecure": ".isCommandSecure()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L158 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_sanitizeapikeyforlogging": ".sanitizeApiKeyForLogging()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L101 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_securitymanager": ".SecurityManager()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L31 | neighbors=[SecurityManager]
- "serveranalyticstask": "ServerAnalyticsTask" | kind=code-symbol | neighbors=[BharatLogin]
- "serverdetector": "ServerDetector" | kind=code-symbol | neighbors=[ConfigManager]
- "service_bountyservice_bountyservice_acquireclaimlock": ".acquireClaimLock()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L45 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_bounty": ".bounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L108 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_bountyservice": ".BountyService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L38 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_newestbounties": ".newestBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L130 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_recentclaims": ".recentClaims()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L289 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_removebounty": ".removeBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L96 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_topbounties": ".topBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L119 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_tophunters": ".topHunters()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L141 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_wantedlevel": ".wantedLevel()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L300 | neighbors=[BountyService]
- "service_coinflipmanager_coinflipmanager_clearcooldown": ".clearCooldown()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L72 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_coinflipmanager": ".CoinFlipManager()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L45 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_getactivecoinflips": ".getActiveCoinFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L271 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_getcoinflip": ".getCoinFlip()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L267 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_getcooldownseconds": ".getCooldownSeconds()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L64 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_joinresult_coinflip": ".coinFlip()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L497 | neighbors=[JoinResult]
- "service_coinflipmanager_joinresult_joinresult": ".JoinResult()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L464 | neighbors=[JoinResult]
- "service_coinflipmanager_joinresult_state": ".state()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L493 | neighbors=[JoinResult]
- "service_trackingservice_trackingservice_target": ".target()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L48 | neighbors=[TrackingService]
- "service_trackingservice_trackingservice_track": ".track()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L44 | neighbors=[TrackingService]
- "service_trackingservice_trackingservice_trackingservice": ".TrackingService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L25 | neighbors=[TrackingService]
- "social_bharatmcsocial_bharatmcsocial_bharatmcsocial": ".BharatMCSocial()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L75 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getapiclient": ".getApiClient()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L287 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L286 | neighbors=[BharatMCSocial]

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
