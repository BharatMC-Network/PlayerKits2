# Node Description Batch 78 of 127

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

- "config_configmanager_configmanager_islogadmincommands": ".isLogAdminCommands()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L557 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_islogapirequests": ".isLogApiRequests()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L553 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isplayernotifications": ".isPlayerNotifications()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L565 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isredisenabled": ".isRedisEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L622 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isretryfailedrequests": ".isRetryFailedRequests()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L577 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isshowfullmessage": ".isShowFullMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L639 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isvalidateapiresponses": ".isValidateApiResponses()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L585 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isverificationrequiredforingameoperations": ".isVerificationRequiredForIngameOperations()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L669 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isverificationrequiredforwebstorepurchases": ".isVerificationRequiredForWebStorePurchases()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L678 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_iswebsocketenabled": ".isWebSocketEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L613 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_settings": ".settings()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L38 | neighbors=[ConfigManager]
- "config_pluginconfig_pluginconfig_applyplaceholders": ".applyPlaceholders()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L105 | neighbors=[PluginConfig]
- "config_pluginconfig_pluginconfig_getdouble": ".getDouble()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L93 | neighbors=[PluginConfig]
- "config_pluginconfig_pluginconfig_material": ".material()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L52 | neighbors=[PluginConfig]
- "config_pluginconfig_pluginconfig_money": ".money()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L101 | neighbors=[PluginConfig]
- "config_pluginconfig_pluginconfig_placeholder": ".placeholder()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L121 | neighbors=[PluginConfig]
- "config_pluginconfig_pluginconfig_sound": ".sound()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L61 | neighbors=[PluginConfig]
- "config_serverdetector_serverdetector_getserveraddress": ".getServerAddress()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L135 | neighbors=[ServerDetector]
- "config_serverdetector_serverdetector_isvalidservername": ".isValidServerName()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L128 | neighbors=[ServerDetector]
- "config_serverdetector_serverdetector_serverdetector": ".ServerDetector()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L24 | neighbors=[ServerDetector]
- "config_settings_settings_claimcooldownmillis": ".claimCooldownMillis()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L16 | neighbors=[Settings]
- "config_settings_settings_commandcooldownmillis": ".commandCooldownMillis()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L15 | neighbors=[Settings]
- "config_settings_settings_compassunlockwantedlevel": ".compassUnlockWantedLevel()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L26 | neighbors=[Settings]
- "config_settings_settings_dailyrequiredkills": ".dailyRequiredKills()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L28 | neighbors=[Settings]
- "config_settings_settings_dailyreward": ".dailyReward()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L27 | neighbors=[Settings]
- "config_settings_settings_maxclaimspertargetperday": ".maxClaimsPerTargetPerDay()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L21 | neighbors=[Settings]
- "config_settings_settings_minimumcombatmillis": ".minimumCombatMillis()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L18 | neighbors=[Settings]
- "config_settings_settings_preventsameipclaims": ".preventSameIpClaims()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L19 | neighbors=[Settings]
- "config_settings_settings_preventselfclaims": ".preventSelfClaims()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L20 | neighbors=[Settings]
- "config_settings_settings_samevictimwindowmillis": ".sameVictimWindowMillis()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L17 | neighbors=[Settings]
- "config_settings_settings_selfbountybroadcastcoords": ".selfBountyBroadcastCoords()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L36 | neighbors=[Settings]
- "config_settings_settings_selfbountybroadcastintervalticks": ".selfBountyBroadcastIntervalTicks()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L37 | neighbors=[Settings]
- "config_settings_settings_selfbountybroadcastsound": ".selfBountyBroadcastSound()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L38 | neighbors=[Settings]
- "config_settings_settings_selfbountyenabled": ".selfBountyEnabled()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L31 | neighbors=[Settings]
- "config_settings_settings_selfbountyglowing": ".selfBountyGlowing()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L35 | neighbors=[Settings]
- "config_settings_settings_settings": ".Settings()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L8 | neighbors=[Settings]
- "config_settings_settings_trackingenabled": ".trackingEnabled()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L23 | neighbors=[Settings]
- "config_settings_settings_trackingmaxdistance": ".trackingMaxDistance()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L25 | neighbors=[Settings]
- "config_settings_settings_trackingtaskticks": ".trackingTaskTicks()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L24 | neighbors=[Settings]
- "config_settings_settings_wantedglow": ".wantedGlow()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L22 | neighbors=[Settings]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-077.json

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
