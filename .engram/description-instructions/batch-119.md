# Node Description Batch 120 of 206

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

- "bharatcore_bharatcore_bharatcore_getdatabasemanager": ".getDatabaseManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L708 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getdonationmanager": ".getDonationManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L824 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_geteconomymanager": ".getEconomyManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L672 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getexcellentcrateshook": ".getExcellentCratesHook()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L112 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getflymanager": ".getFlyManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L84 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getfreezemanager": ".getFreezeManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L752 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getglowmanager": ".getGlowManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L704 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getgodmanager": ".getGodManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L80 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_gethomesmanager": ".getHomesManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L680 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_gethttpclient": ".getHttpClient()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L652 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getjailmanager": ".getJailManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L804 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getkitintegrationmanager": ".getKitIntegrationManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L820 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getmoderationmanager": ".getModerationManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L724 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getnamecolormanager": ".getNameColorManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L700 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getnickmanager": ".getNickManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L768 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getnightvisionmanager": ".getNightVisionManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L776 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getperkcommands": ".getPerkCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L792 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getperkcooldownmanager": ".getPerkCooldownManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L784 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getpinatamanager": ".getPinataManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L828 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getprofilemanager": ".getProfileManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L720 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getredismanager": ".getRedisManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L712 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getreportmanager": ".getReportManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L736 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getshardshopmanager": ".getShardShopManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L664 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getshardsmanager": ".getShardsManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L760 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getsocialmanager": ".getSocialManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L748 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getspectatemanager": ".getSpectateManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L780 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getstaffmanager": ".getStaffManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L728 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getstorecommandmanager": ".getStoreCommandManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L72 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getstoremessagemanager": ".getStoreMessageManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L816 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getstoremodule": ".getStoreModule()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L808 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_gettagsmanager": ".getTagsManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L696 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getteammanager": ".getTeamManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L692 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getteleportmanager": ".getTeleportManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L772 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_gettpamanager": ".getTpaManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L676 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getvotemodule": ".getVoteModule()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L812 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getwarpsmanager": ".getWarpsManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L688 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getworldguardhook": ".getWorldGuardHook()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L88 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getworldmanager": ".getWorldManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L684 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_giveitem": ".giveItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L1245 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_ischatlocked": ".isChatLocked()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L508 | neighbors=[BharatCore]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-119.json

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
