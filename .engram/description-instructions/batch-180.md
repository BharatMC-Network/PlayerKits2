# Node Description Batch 181 of 206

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

- "model_team_team_isfriendlyfire": ".isFriendlyFire()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L151 | neighbors=[Team]
- "model_team_team_ismember": ".isMember()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L189 | neighbors=[Team]
- "model_team_team_isopen": ".isOpen()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L145 | neighbors=[Team]
- "model_team_team_removeally": ".removeAlly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L310 | neighbors=[Team]
- "model_team_team_removehome": ".removeHome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L139 | neighbors=[Team]
- "model_team_team_removemember": ".removeMember()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L103 | neighbors=[Team]
- "model_team_team_removewarp": ".removeWarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L127 | neighbors=[Team]
- "model_team_team_setbalance": ".setBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L176 | neighbors=[Team]
- "model_team_team_setdeaths": ".setDeaths()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L167 | neighbors=[Team]
- "model_team_team_setdescription": ".setDescription()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L84 | neighbors=[Team]
- "model_team_team_setdirty": ".setDirty()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L158 | neighbors=[Team]
- "model_team_team_setextraallies": ".setExtraAllies()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L243 | neighbors=[Team]
- "model_team_team_setextrahomes": ".setExtraHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L251 | neighbors=[Team]
- "model_team_team_setextraslots": ".setExtraSlots()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L239 | neighbors=[Team]
- "model_team_team_setextrawarps": ".setExtraWarps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L247 | neighbors=[Team]
- "model_team_team_setfriendlyfire": ".setFriendlyFire()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L152 | neighbors=[Team]
- "model_team_team_sethome": ".setHome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L135 | neighbors=[Team]
- "model_team_team_setkills": ".setKills()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L163 | neighbors=[Team]
- "model_team_team_setleader": ".setLeader()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L72 | neighbors=[Team]
- "model_team_team_setlevel": ".setLevel()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L171 | neighbors=[Team]
- "model_team_team_setname": ".setName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L78 | neighbors=[Team]
- "model_team_team_setopen": ".setOpen()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L146 | neighbors=[Team]
- "model_team_team_setpendingkicktimestamp": ".setPendingKickTimestamp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L285 | neighbors=[Team]
- "model_team_team_setteamcolor": ".setTeamColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L288 | neighbors=[Team]
- "model_team_team_setwarp": ".setWarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L123 | neighbors=[Team]
- "model_team_team_team": ".Team()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L40 | neighbors=[Team]
- "model_team_team_withdraw": ".withdraw()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L178 | neighbors=[Team]
- "model_teamlevel_teamlevel_getcosteco": ".getCostEco()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L39 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_getcostshards": ".getCostShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L38 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_getecoboostmultiplier": ".getEcoBoostMultiplier()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L46 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_getlevel": ".getLevel()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L34 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_getmaxalliesbonus": ".getMaxAlliesBonus()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L41 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_getmaxhomesbonus": ".getMaxHomesBonus()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L44 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_getmaxmembersbonus": ".getMaxMembersBonus()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L42 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_getmaxwarpsbonus": ".getMaxWarpsBonus()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L43 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_getreqblocksbroken": ".getReqBlocksBroken()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L37 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_getreqmobskilled": ".getReqMobsKilled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L36 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_getreqplayerkills": ".getReqPlayerKills()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L35 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_isunlockcolors": ".isUnlockColors()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L45 | neighbors=[TeamLevel]
- "model_teamlevel_teamlevel_teamlevel": ".TeamLevel()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L18 | neighbors=[TeamLevel]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-180.json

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
