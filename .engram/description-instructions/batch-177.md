# Node Description Batch 178 of 206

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

- "model_playerprofile_playerprofile_getmetadatamap": ".getMetadataMap()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L367 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getname": ".getName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L85 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getnickname": ".getNickname()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L350 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getplaytimeseconds": ".getPlaytimeSeconds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L110 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getshards": ".getShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L304 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getspearkills": ".getSpearKills()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L104 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getunlockedchatcolors": ".getUnlockedChatColors()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L249 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getuuid": ".getUuid()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L84 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getwebrole": ".getWebRole()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L371 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_hasbalance": ".hasBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L300 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_hasclaimedplaytimelevel": ".hasClaimedPlaytimeLevel()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L261 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_hasshards": ".hasShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L316 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_isautovanishenabled": ".isAutoVanishEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L217 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_isdeathmessagesenabled": ".isDeathMessagesEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L185 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_isdirty": ".isDirty()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L343 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_isdmsenabled": ".isDmsEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L177 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_isfailedload": ".isFailedLoad()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L377 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_ismentionsenabled": ".isMentionsEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L153 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_isnickedmanually": ".isNickedManually()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L325 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_isnightvisionenabled": ".isNightVisionEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L201 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_ispaymentsenabled": ".isPaymentsEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L193 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_ispublicchatvisible": ".isPublicChatVisible()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L169 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_issocialspyenabled": ".isSocialSpyEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L209 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_isteamchatenabled": ".isTeamChatEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L278 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_istpaenabled": ".isTpaEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L161 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_playerprofile": ".PlayerProfile()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L48 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setautovanishenabled": ".setAutoVanishEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L218 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setbalance": ".setBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L285 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setdeathmessagesenabled": ".setDeathMessagesEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L186 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setdirty": ".setDirty()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L344 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setdmsenabled": ".setDmsEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L178 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setenderchestdata": ".setEnderchestData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L338 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setequippedchatcolor": ".setEquippedChatColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L244 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setequippednamecolor": ".setEquippedNameColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L238 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setequippedtag": ".setEquippedTag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L232 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setfailedload": ".setFailedLoad()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L378 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setflytimeelapsed": ".setFlyTimeElapsed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L144 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setglowcolor": ".setGlowColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L226 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setgodtimeseconds": ".setGodTimeSeconds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L117 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setinventorydata": ".setInventoryData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L332 | neighbors=[PlayerProfile]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-177.json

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
