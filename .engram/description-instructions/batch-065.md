# Node Description Batch 66 of 127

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

- "scripts_validate_data_check_chart_contract": "_check_chart_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L417 | neighbors=[validate_data.py, _check_core_data_contract()]
- "scripts_validate_data_check_landing_claims": "_check_landing_claims()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L758 | neighbors=[validate_data.py, _check_core_data_contract()]
- "scripts_validate_data_check_motion_contract": "_check_motion_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L733 | neighbors=[validate_data.py, _check_core_data_contract()]
- "scripts_validate_data_check_react_contract": "_check_react_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L747 | neighbors=[validate_data.py, _check_core_data_contract()]
- "scripts_validate_data_check_reasoning_contract": "_check_reasoning_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L331 | neighbors=[validate_data.py, validate()]
- "scripts_validate_data_check_ux_contract": "_check_ux_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L722 | neighbors=[validate_data.py, _check_core_data_contract()]
- "scripts_validate_data_configured_font_names": "_configured_font_names()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L445 | neighbors=[validate_data.py, _check_typography_contract()]
- "scripts_validate_data_declared_weights": "_declared_weights()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L461 | neighbors=[validate_data.py, _check_typography_contract()]
- "scripts_validate_data_font_names": "_font_names()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L440 | neighbors=[validate_data.py, _check_typography_contract()]
- "scripts_validate_data_load_catalog_json": "_load_catalog_json()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L492 | neighbors=[validate_data.py, _check_catalog_contract()]
- "scripts_validate_data_main": "main()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L1081 | neighbors=[validate_data.py, validate()]
- "scripts_validate_data_relative_luminance": "_relative_luminance()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L148 | neighbors=[validate_data.py, contrast_ratio()]
- "scripts_validate_data_valid_confidence": "_valid_confidence()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L219 | neighbors=[validate_data.py, _check_provenance()]
- "scripts_validate_data_valid_google_fonts_exclusion_source": "_valid_google_fonts_exclusion_source()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L512 | neighbors=[validate_data.py, _check_font_catalog()]
- "scripts_validate_data_valid_provenance_source": "_valid_provenance_source()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L781 | neighbors=[validate_data.py, _check_provenance()]
- "security_securitymanager_failedattempt_getlastattempt": ".getLastAttempt()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L220 | neighbors=[FailedAttempt, .isRateLimited()]
- "security_securitymanager_failedattempt_increment": ".increment()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L211 | neighbors=[FailedAttempt, .recordFailedAttempt()]
- "security_securitymanager_securitymanager_clearfailedattempts": ".clearFailedAttempts()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L143 | neighbors=[SecurityManager, .validateApiKey()]
- "security_securitymanager_securitymanager_getclientidentifier": ".getClientIdentifier()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L150 | neighbors=[SecurityManager, .validateApiKey()]
- "security_securitymanager_securitymanager_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L41 | neighbors=[SecurityManager, .hashApiKey()]
- "security_securitymanager_securitymanager_hashapikey": ".hashApiKey()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L78 | neighbors=[SecurityManager, .getInstance()]
- "service_bountyservice_bountyservice_addselfbounty": ".addSelfBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L164 | neighbors=[BountyService, .markSelfBountied()]
- "service_bountyservice_bountyservice_bounty": ".bounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L243 | neighbors=[BountyService, .broadcastSelfBountyCoords()]
- "service_bountyservice_bountyservice_broadcastselfbountycoords": ".broadcastSelfBountyCoords()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L76 | neighbors=[BountyService, .bounty()]
- "service_bountyservice_bountyservice_markselfbountied": ".markSelfBountied()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L68 | neighbors=[BountyService, .addSelfBounty()]
- "service_bountyservice_bountyservice_removebounty": ".removeBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L230 | neighbors=[BountyService, .unmarkSelfBountied()]
- "service_bountyservice_bountyservice_sameaddress": ".sameAddress()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L483 | neighbors=[BountyService, .checkClaimEligibility()]
- "service_bountyservice_bountyservice_startselfbountytask": ".startSelfBountyTask()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L48 | neighbors=[BountyService, .stopSelfBountyTask()]
- "service_bountyservice_bountyservice_stats": ".stats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L287 | neighbors=[BountyService, .safeName()]
- "service_bountyservice_bountyservice_stopselfbountytask": ".stopSelfBountyTask()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L57 | neighbors=[BountyService, .startSelfBountyTask()]
- "service_coinflipmanager_coinflipmanager_replace": ".replace()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L439 | neighbors=[CoinFlipManager, .finish()]
- "service_coinflipmanager_coinflipmanager_writeflip": ".writeFlip()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L426 | neighbors=[CoinFlipManager, .saveActiveFlips()]
- "service_coinflipmanager_joinresult_failed": ".failed()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L485 | neighbors=[.reserveForJoin(), JoinResult]
- "service_coinflipmanager_joinresult_insufficientfunds": ".insufficientFunds()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L481 | neighbors=[.reserveForJoin(), JoinResult]
- "service_coinflipmanager_joinresult_joined": ".joined()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L469 | neighbors=[.reserveForJoin(), JoinResult]
- "service_coinflipmanager_joinresult_oncooldown": ".onCooldown()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L489 | neighbors=[.reserveForJoin(), JoinResult]
- "service_coinflipmanager_joinresult_owncoinflip": ".ownCoinFlip()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L477 | neighbors=[.reserveForJoin(), JoinResult]
- "service_coinflipmanager_joinresult_unavailable": ".unavailable()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L473 | neighbors=[.reserveForJoin(), JoinResult]
- "service_trackingservice_trackingservice_removebar": ".removeBar()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L85 | neighbors=[TrackingService, .tick()]
- "service_trackingservice_trackingservice_start": ".start()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L29 | neighbors=[TrackingService, .stop()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-065.json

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
