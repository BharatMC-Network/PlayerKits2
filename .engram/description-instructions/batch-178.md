# Node Description Batch 179 of 206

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

- "model_playerprofile_playerprofile_setjailcount": ".setJailCount()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L88 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setlastclaimeddate": ".setLastClaimedDate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L273 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setlastjailedat": ".setLastJailedAt()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L90 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setmentionsenabled": ".setMentionsEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L154 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setmetadata": ".setMetadata()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L358 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setnickedmanually": ".setNickedManually()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L326 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setnightvisionenabled": ".setNightVisionEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L202 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setpaymentsenabled": ".setPaymentsEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L194 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setpublicchatvisible": ".setPublicChatVisible()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L170 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setshards": ".setShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L306 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setsocialspyenabled": ".setSocialSpyEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L210 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setteamchatenabled": ".setTeamChatEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L279 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_settpaenabled": ".setTpaEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L162 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_setwebrole": ".setWebRole()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L372 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_withdrawbalance": ".withdrawBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L295 | neighbors=[PlayerProfile]
- "model_playerprofile_playerprofile_withdrawshards": ".withdrawShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L320 | neighbors=[PlayerProfile]
- "model_playerresolution_playerresolution_getnickname": ".getNickname()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L65 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_getofflineplayer": ".getOfflinePlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L68 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_getonlineplayer": ".getOnlinePlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L67 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_getrealname": ".getRealName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L63 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_getstatus": ".getStatus()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L69 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_getuuid": ".getUuid()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L62 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_isfound": ".isFound()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L71 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_isnicked": ".isNicked()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L73 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_isonline": ".isOnline()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L72 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_notfound": ".notFound()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L56 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_offline": ".offline()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L51 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_online": ".online()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L46 | neighbors=[PlayerResolution]
- "model_playerresolution_playerresolution_playerresolution": ".PlayerResolution()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L34 | neighbors=[PlayerResolution]
- "model_savedlocation_savedlocation_deserialize": ".deserialize()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/SavedLocation.java:L41 | neighbors=[SavedLocation]
- "model_savedlocation_savedlocation_getcontext": ".getContext()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/SavedLocation.java:L26 | neighbors=[SavedLocation]
- "model_savedlocation_savedlocation_getlocation": ".getLocation()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/SavedLocation.java:L18 | neighbors=[SavedLocation]
- "model_savedlocation_savedlocation_gettimestamp": ".getTimestamp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/SavedLocation.java:L22 | neighbors=[SavedLocation]
- "model_savedlocation_savedlocation_savedlocation": ".SavedLocation()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/SavedLocation.java:L12 | neighbors=[SavedLocation]
- "model_savedlocation_savedlocation_serialize": ".serialize()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/SavedLocation.java:L30 | neighbors=[SavedLocation]
- "model_team_memberstats_memberstats": ".MemberStats()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L220 | neighbors=[MemberStats]
- "model_team_team_addally": ".addAlly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L305 | neighbors=[Team]
- "model_team_team_adddeath": ".addDeath()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L168 | neighbors=[Team]
- "model_team_team_addextraallies": ".addExtraAllies()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L244 | neighbors=[Team]
- "model_team_team_addextrahomes": ".addExtraHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L252 | neighbors=[Team]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-178.json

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
