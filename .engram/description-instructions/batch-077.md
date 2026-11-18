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
- "config_socialconfig_socialconfig_getapibaseurl": ".getApiBaseUrl()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L190 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getapikey": ".getApiKey()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L191 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getapisecret": ".getApiSecret()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L192 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getapitimeoutseconds": ".getApiTimeoutSeconds()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L194 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getemotecooldown": ".getEmoteCooldown()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L203 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getkeyrotationdays": ".getKeyRotationDays()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L196 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getlanguage": ".getLanguage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L198 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getmaxfriends": ".getMaxFriends()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L201 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getmaxmessagelength": ".getMaxMessageLength()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L199 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getratelimitpersecond": ".getRateLimitPerSecond()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L200 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredisbatchsize": ".getRedisBatchSize()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L212 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredisblockms": ".getRedisBlockMs()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L213 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredisconsumergroup": ".getRedisConsumerGroup()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L211 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredishost": ".getRedisHost()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L206 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredispassword": ".getRedisPassword()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L208 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredispoolmax": ".getRedisPoolMax()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L214 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredispoolminidle": ".getRedisPoolMinIdle()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L215 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredisport": ".getRedisPort()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L207 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredisproxyid": ".getRedisProxyId()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L209 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredisstreamkey": ".getRedisStreamKey()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L210 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getwsurl": ".getWsUrl()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L193 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_isdebug": ".isDebug()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L197 | neighbors=[SocialConfig]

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
