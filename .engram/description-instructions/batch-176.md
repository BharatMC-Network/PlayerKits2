# Node Description Batch 177 of 206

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

- "model_playerdata_playerdata_setmodified": ".setModified()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L53 | neighbors=[PlayerData]
- "model_playerdata_playerdata_setname": ".setName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L33 | neighbors=[PlayerData]
- "model_playerdata_playerdata_setuuid": ".setUuid()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L25 | neighbors=[PlayerData]
- "model_playerdatakit_playerdatakit_getcooldown": ".getCooldown()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L25 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_getname": ".getName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L17 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_isbought": ".isBought()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L41 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_isonetime": ".isOneTime()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L33 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_playerdatakit": ".PlayerDataKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L10 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setbought": ".setBought()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L45 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setcooldown": ".setCooldown()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L29 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setname": ".setName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L21 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setonetime": ".setOneTime()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L37 | neighbors=[PlayerDataKit]
- "model_playerprofile_playerprofile_addbalance": ".addBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L290 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_addclaimedplaytimelevel": ".addClaimedPlaytimeLevel()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L265 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_adddeath": ".addDeath()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L99 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_addflytimeelapsed": ".addFlyTimeElapsed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L148 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_addkill": ".addKill()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L93 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_addplaytime": ".addPlaytime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L111 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_addshards": ".addShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L311 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_addspearkill": ".addSpearKill()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L105 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_addunlockedchatcolor": ".addUnlockedChatColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L250 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getactivetag": ".getActiveTag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L354 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getbalance": ".getBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L283 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getclaimedplaytimelevels": ".getClaimedPlaytimeLevels()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L257 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getdeaths": ".getDeaths()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L98 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getenderchestdata": ".getEnderchestData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L337 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getequippedchatcolor": ".getEquippedChatColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L243 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getequippednamecolor": ".getEquippedNameColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L237 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getequippedtag": ".getEquippedTag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L231 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getflytimebank": ".getFlyTimeBank()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L123 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getflytimeelapsed": ".getFlyTimeElapsed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L143 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getflytimelimit": ".getFlyTimeLimit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L133 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getglowcolor": ".getGlowColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L225 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getgodtimeseconds": ".getGodTimeSeconds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L116 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getinventorydata": ".getInventoryData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L331 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getjailcount": ".getJailCount()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L87 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getkills": ".getKills()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L92 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getlastclaimeddate": ".getLastClaimedDate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L272 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getlastjailedat": ".getLastJailedAt()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L89 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_getmetadata": ".getMetadata()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L346 | neighbors=[PlayerProfile]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-176.json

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
