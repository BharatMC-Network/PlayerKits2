# Node Description Batch 96 of 126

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

- "model_coinflip_coinflip_iscreator": ".isCreator()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L57 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_markrunning": ".markRunning()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L61 | neighbors=[CoinFlip]
- "model_commonconfig_commonconfig_commonconfig": ".CommonConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L22 | neighbors=[CommonConfig]
- "model_commonconfig_commonconfig_getroute": ".getRoute()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L103 | neighbors=[CommonConfig]
- "model_commonconfig_commonconfig_isfirsttime": ".isFirstTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L107 | neighbors=[CommonConfig]
- "model_commonconfig_commonconfig_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L70 | neighbors=[CommonConfig]
- "model_commonconfig_commonconfig_setfirsttime": ".setFirstTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L111 | neighbors=[CommonConfig]
- "model_contract_contract_contract": ".Contract()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L14 | neighbors=[Contract]
- "model_contract_contract_getbonus": ".getBonus()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L28 | neighbors=[Contract]
- "model_contract_contract_getexpiresat": ".getExpiresAt()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L29 | neighbors=[Contract]
- "model_contract_contract_gethunterid": ".getHunterId()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L25 | neighbors=[Contract]
- "model_contract_contract_getid": ".getId()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L24 | neighbors=[Contract]
- "model_contract_contract_gettargetid": ".getTargetId()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L26 | neighbors=[Contract]
- "model_contract_contract_gettargetname": ".getTargetName()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L27 | neighbors=[Contract]
- "model_contract_contract_iscompleted": ".isCompleted()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L30 | neighbors=[Contract]
- "model_contract_contract_setcompleted": ".setCompleted()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L31 | neighbors=[Contract]
- "model_dailymission_dailymission_dailymission": ".DailyMission()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/DailyMission.java:L12 | neighbors=[DailyMission]
- "model_dailymission_dailymission_getday": ".getDay()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/DailyMission.java:L23 | neighbors=[DailyMission]
- "model_dailymission_dailymission_getplayerid": ".getPlayerId()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/DailyMission.java:L19 | neighbors=[DailyMission]
- "model_dailymission_dailymission_getprogress": ".getProgress()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/DailyMission.java:L27 | neighbors=[DailyMission]
- "model_dailymission_dailymission_isclaimed": ".isClaimed()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/DailyMission.java:L35 | neighbors=[DailyMission]
- "model_dailymission_dailymission_setclaimed": ".setClaimed()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/DailyMission.java:L39 | neighbors=[DailyMission]
- "model_dailymission_dailymission_setprogress": ".setProgress()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/DailyMission.java:L31 | neighbors=[DailyMission]
- "model_hunterstats_hunterstats_getbeststreak": ".getBestStreak()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L48 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_getbiggestclaim": ".getBiggestClaim()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L64 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_getearned": ".getEarned()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L56 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_getkills": ".getKills()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L32 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_getplayerid": ".getPlayerId()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L20 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_getplayername": ".getPlayerName()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L24 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_getstreak": ".getStreak()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L40 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_getupdatedat": ".getUpdatedAt()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L72 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_hunterstats": ".HunterStats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L15 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_setbeststreak": ".setBestStreak()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L52 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_setbiggestclaim": ".setBiggestClaim()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L68 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_setearned": ".setEarned()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L60 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_setkills": ".setKills()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L36 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_setplayername": ".setPlayerName()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L28 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_setstreak": ".setStreak()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L44 | neighbors=[HunterStats]
- "model_hunterstats_hunterstats_setupdatedat": ".setUpdatedAt()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L76 | neighbors=[HunterStats]
- "model_kit_kit_getcustompermission": ".getCustomPermission()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L152 | neighbors=[Kit]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-095.json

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
