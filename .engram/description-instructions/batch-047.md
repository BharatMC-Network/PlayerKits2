# Node Description Batch 48 of 118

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

- "commands_statuscommand_statuscommand_sendhelp": ".sendHelp()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L49 | neighbors=[StatusCommand, .execute()]
- "commandvalidator": "CommandValidator" | kind=code-symbol | neighbors=[CommandJobManager.java, CommandJobManager]
- "commit:repo:github.com/brdshado/BharatMC@a7f86cd62b15b749d9c3efcd88718e8e359399f5": "a7f86cd Permanent backup of BharatMC V5.0" | kind=Commit | source=git | neighbors=[core-split, 20388cb fix: add SchedulerUtil.BCTask n…]
- "commit:repo:github.com/brdshado/BharatMC@acb3f8769e34307cb9a28863ce588e0a3c3bbc48": "acb3f87 feat(core): fix Bedrock forms, Caffeine cache, vote/store configs separ…" | kind=Commit | source=git | neighbors=[core-split, db7a43a fix(core): migrate to native pr…]
- "commit:repo:github.com/brdshado/BharatMC@b60b16edbaec1c1d0b80a60e9bcb7a42b9676bd1": "b60b16e chore(submodules): update BMC-Orders, BMCCoinFlip, and BMC-Auction with…" | kind=Commit | source=git | neighbors=[941c992 chore(submodules): update Bhara…, BharatMC]
- "config_configkeys_configkeys": "ConfigKeys" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigKeys.java:L3 | neighbors=[ConfigKeys.java, .ConfigKeys()]
- "config_configmanager_configmanager_cleanconfigvalue": ".cleanConfigValue()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L338 | neighbors=[ConfigManager, .loadConfigFile()]
- "config_configmanager_configmanager_compareversions": ".compareVersions()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L292 | neighbors=[ConfigManager, .checkConfigVersion()]
- "config_configmanager_configmanager_copydefaultconfigfromresources": ".copyDefaultConfigFromResources()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L289 | neighbors=[ConfigManager, .loadConfig()]
- "config_configmanager_configmanager_findendofsection": ".findEndOfSection()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L1068 | neighbors=[ConfigManager, .autoMerge()]
- "config_configmanager_configmanager_getadminusers": ".getAdminUsers()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L934 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getbalancecachetime": ".getBalanceCacheTime()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L929 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getduplicatecheckwindow": ".getDuplicateCheckWindow()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L924 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getlowbalancemessage": ".getLowBalanceMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L911 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getlowbalancethreshold": ".getLowBalanceThreshold()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L906 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getmaximumpayment": ".getMaximumPayment()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L891 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getminimumpayment": ".getMinimumPayment()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L886 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getpaymentconfirmationtimeoutseconds": ".getPaymentConfirmationTimeoutSeconds()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L881 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_gettransferfeepercentage": ".getTransferFeePercentage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L896 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getverificationcodeexpirationminutes": ".getVerificationCodeExpirationMinutes()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L826 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_getverificationcodelength": ".getVerificationCodeLength()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L821 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_getverificationmaxattempts": ".getVerificationMaxAttempts()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L836 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_getverificationreminderinterval": ".getVerificationReminderInterval()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L841 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_getverificationremindermessage": ".getVerificationReminderMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L846 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_getwebstoreurl": ".getWebStoreUrl()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L854 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_iscoinbalanceenabled": ".isCoinBalanceEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L861 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_iscoinbuyenabled": ".isCoinBuyEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L871 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_iscoinpayenabled": ".isCoinPayEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L866 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_isduplicatepreventionenabled": ".isDuplicatePreventionEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L919 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_islowbalancewarningenabled": ".isLowBalanceWarningEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L901 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_ispaymentconfirmationrequired": ".isPaymentConfirmationRequired()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L876 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_isvalidurl": ".isValidUrl()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L424 | neighbors=[ConfigManager, .validateConfig()]
- "config_configmanager_configmanager_isverificationcodereuseallowed": ".isVerificationCodeReuseAllowed()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L831 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_load": ".load()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L22 | neighbors=[ConfigManager, .saveResource()]
- "config_configmanager_configmanager_message": ".message()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L45 | neighbors=[ConfigManager, .prefix()]
- "config_configmanager_configmanager_migrateconfig": ".migrateConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L313 | neighbors=[ConfigManager, .checkConfigVersion()]
- "config_configmanager_configmanager_prefix": ".prefix()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L41 | neighbors=[ConfigManager, .message()]
- "config_configmanager_configmanager_reloadcoinsconfig": ".reloadCoinsConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L792 | neighbors=[ConfigManager, .loadCoinsConfig()]
- "config_configmanager_configmanager_reloadverificationconfig": ".reloadVerificationConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L785 | neighbors=[ConfigManager, .loadVerificationConfig()]
- "config_configmanager_configmanager_resolveenvironmentvariables": ".resolveEnvironmentVariables()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L468 | neighbors=[ConfigManager, .loadConfig()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-047.json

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
