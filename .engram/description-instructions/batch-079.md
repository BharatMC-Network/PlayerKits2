# Node Description Batch 80 of 206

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

- "config_confighandler_confighandler_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L75 | neighbors=[ConfigHandler, .save()]
- "config_confighandler_confighandler_reload": ".reload()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L64 | neighbors=[ConfigHandler, .handleConfigError()]
- "config_confighandler_confighandler_save": ".save()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L51 | neighbors=[ConfigHandler, .getConfig()]
- "config_confighandler_confighandler_savedefaultconfig": ".saveDefaultConfig()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L31 | neighbors=[ConfigHandler, .handleConfigError()]
- "config_configkeys": "ConfigKeys.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigKeys.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ConfigKeys]
- "config_configkeys_configkeys": "ConfigKeys" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigKeys.java:L3 | neighbors=[ConfigKeys.java, .ConfigKeys()]
- "config_configmanager_configmanager_cleanconfigvalue": ".cleanConfigValue()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L338 | neighbors=[ConfigManager, .loadConfigFile()]
- "config_configmanager_configmanager_compareversions": ".compareVersions()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L292 | neighbors=[ConfigManager, .checkConfigVersion()]
- "config_configmanager_configmanager_copydefaultconfigfromresources": ".copyDefaultConfigFromResources()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L289 | neighbors=[ConfigManager, .loadConfig()]
- "config_configmanager_configmanager_findendofsection": ".findEndOfSection()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L1068 | neighbors=[ConfigManager, .autoMerge()]
- "config_configmanager_configmanager_getadminusers": ".getAdminUsers()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L934 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getbalancecachetime": ".getBalanceCacheTime()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L929 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getduplicatecheckwindow": ".getDuplicateCheckWindow()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L924 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getlowbalancemessage": ".getLowBalanceMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L911 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getlowbalancethreshold": ".getLowBalanceThreshold()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L906 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getmaximumpayment": ".getMaximumPayment()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L891 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getminimumpayment": ".getMinimumPayment()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L886 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getpaymentconfirmationtimeoutseconds": ".getPaymentConfirmationTimeoutSeconds()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L881 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_gettransferfeepercentage": ".getTransferFeePercentage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L896 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_getverificationcodeexpirationminutes": ".getVerificationCodeExpirationMinutes()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L826 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_getverificationcodelength": ".getVerificationCodeLength()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L821 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_getverificationmaxattempts": ".getVerificationMaxAttempts()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L836 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_getverificationreminderinterval": ".getVerificationReminderInterval()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L841 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_getverificationremindermessage": ".getVerificationReminderMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L846 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_getwebstoreurl": ".getWebStoreUrl()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L854 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_iscoinbalanceenabled": ".isCoinBalanceEnabled()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L861 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_iscoinbuyenabled": ".isCoinBuyEnabled()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L871 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_iscoinpayenabled": ".isCoinPayEnabled()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L866 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_isduplicatepreventionenabled": ".isDuplicatePreventionEnabled()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L919 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_islowbalancewarningenabled": ".isLowBalanceWarningEnabled()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L901 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_ispaymentconfirmationrequired": ".isPaymentConfirmationRequired()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L876 | neighbors=[ConfigManager, .getCoinsConfig()]
- "config_configmanager_configmanager_isvalidurl": ".isValidUrl()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L424 | neighbors=[ConfigManager, .validateConfig()]
- "config_configmanager_configmanager_isverificationcodereuseallowed": ".isVerificationCodeReuseAllowed()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L831 | neighbors=[ConfigManager, .getVerificationConfig()]
- "config_configmanager_configmanager_load": ".load()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L22 | neighbors=[ConfigManager, .saveResource()]
- "config_configmanager_configmanager_message": ".message()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L45 | neighbors=[ConfigManager, .prefix()]
- "config_configmanager_configmanager_migrateconfig": ".migrateConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L313 | neighbors=[ConfigManager, .checkConfigVersion()]
- "config_configmanager_configmanager_prefix": ".prefix()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L41 | neighbors=[ConfigManager, .message()]
- "config_configmanager_configmanager_registerfile": ".registerFile()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigManager.java:L69 | neighbors=[ConfigManager, .loadFiles()]
- "config_configmanager_configmanager_reloadcoinsconfig": ".reloadCoinsConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L792 | neighbors=[ConfigManager, .loadCoinsConfig()]
- "config_configmanager_configmanager_reloadverificationconfig": ".reloadVerificationConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L785 | neighbors=[ConfigManager, .loadVerificationConfig()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-079.json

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
