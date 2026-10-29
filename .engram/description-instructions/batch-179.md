# Node Description Batch 180 of 206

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

- "model_team_team_addextraslots": ".addExtraSlots()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L240 | neighbors=[Team]
- "model_team_team_addextrawarps": ".addExtraWarps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L248 | neighbors=[Team]
- "model_team_team_addkill": ".addKill()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L164 | neighbors=[Team]
- "model_team_team_addlevel": ".addLevel()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L173 | neighbors=[Team]
- "model_team_team_addlog": ".addLog()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L291 | neighbors=[Team]
- "model_team_team_addmember": ".addMember()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L92 | neighbors=[Team]
- "model_team_team_broadcast": ".broadcast()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L207 | neighbors=[Team]
- "model_team_team_deposit": ".deposit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L177 | neighbors=[Team]
- "model_team_team_getallies": ".getAllies()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L299 | neighbors=[Team]
- "model_team_team_getallmembers": ".getAllMembers()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L203 | neighbors=[Team]
- "model_team_team_getbalance": ".getBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L175 | neighbors=[Team]
- "model_team_team_getdeaths": ".getDeaths()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L166 | neighbors=[Team]
- "model_team_team_getdescription": ".getDescription()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L83 | neighbors=[Team]
- "model_team_team_getenderchest": ".getEnderchest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L160 | neighbors=[Team]
- "model_team_team_getextraallies": ".getExtraAllies()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L242 | neighbors=[Team]
- "model_team_team_getextrahomes": ".getExtraHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L250 | neighbors=[Team]
- "model_team_team_getextraslots": ".getExtraSlots()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L238 | neighbors=[Team]
- "model_team_team_getextrawarps": ".getExtraWarps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L246 | neighbors=[Team]
- "model_team_team_gethome": ".getHome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L134 | neighbors=[Team]
- "model_team_team_gethomes": ".getHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L133 | neighbors=[Team]
- "model_team_team_getkills": ".getKills()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L162 | neighbors=[Team]
- "model_team_team_getleader": ".getLeader()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L71 | neighbors=[Team]
- "model_team_team_getlevel": ".getLevel()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L170 | neighbors=[Team]
- "model_team_team_getlogs": ".getLogs()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L290 | neighbors=[Team]
- "model_team_team_getmaxallies": ".getMaxAllies()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L254 | neighbors=[Team]
- "model_team_team_getmaxhomes": ".getMaxHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L277 | neighbors=[Team]
- "model_team_team_getmaxmembers": ".getMaxMembers()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L262 | neighbors=[Team]
- "model_team_team_getmaxwarps": ".getMaxWarps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L270 | neighbors=[Team]
- "model_team_team_getmemberjoindates": ".getMemberJoinDates()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L90 | neighbors=[Team]
- "model_team_team_getmemberstats": ".getMemberStats()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L112 | neighbors=[Team]
- "model_team_team_getname": ".getName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L77 | neighbors=[Team]
- "model_team_team_getpendingkicktimestamp": ".getPendingKickTimestamp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L284 | neighbors=[Team]
- "model_team_team_getroles": ".getRoles()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L89 | neighbors=[Team]
- "model_team_team_getteamcolor": ".getTeamColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L287 | neighbors=[Team]
- "model_team_team_gettotalblocksbroken": ".getTotalBlocksBroken()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L234 | neighbors=[Team]
- "model_team_team_gettotalmobskilled": ".getTotalMobsKilled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L230 | neighbors=[Team]
- "model_team_team_getwarp": ".getWarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L122 | neighbors=[Team]
- "model_team_team_getwarps": ".getWarps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L121 | neighbors=[Team]
- "model_team_team_isally": ".isAlly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L301 | neighbors=[Team]
- "model_team_team_isdirty": ".isDirty()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L157 | neighbors=[Team]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-179.json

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
