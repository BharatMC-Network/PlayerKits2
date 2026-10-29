# Node Description Batch 42 of 206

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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "commands_leavecommand_leavecommand": "LeaveCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/LeaveCommand.java:L10 | neighbors=[LeaveCommand.java, BharatPVP, .LeaveCommand(), .leaveMatch()]
- "commands_lobbycommand_lobbycommand": "LobbyCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/LobbyCommand.java:L15 | neighbors=[LobbyCommand.java, .lobby(), .LobbyCommand(), DeluxeHubPlugin]
- "commands_mentionscommand_mentionscommand": "MentionsCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MentionsCommand.java:L10 | neighbors=[MentionsCommand.java, BharatCore, .MentionsCommand(), .toggleMentions()]
- "commands_misccommand": "MiscCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/MiscCommand.java:L1 | neighbors=[bukkit, MiscCommand, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_nightvisioncommand_nightvisioncommand": "NightVisionCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NightVisionCommand.java:L10 | neighbors=[NightVisionCommand.java, BharatCore, .nightVision(), .NightVisionCommand()]
- "commands_pingcommand_pingcommand": "PingCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PingCommand.java:L14 | neighbors=[PingCommand.java, BharatCore, .ping(), .PingCommand()]
- "commands_playtimecommand_playtimecommand": "PlaytimeCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PlaytimeCommand.java:L15 | neighbors=[PlaytimeCommand.java, BharatCore, .playtime(), .PlaytimeCommand()]
- "commands_rankedcommand": "RankedCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/RankedCommand.java:L1 | neighbors=[BharatPVP, RankedCommand, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_rankedcommand_rankedcommand": "RankedCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/RankedCommand.java:L9 | neighbors=[RankedCommand.java, BharatPVP, .ranked(), .RankedCommand()]
- "commands_rematchcommand_rematchcommand": "RematchCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/RematchCommand.java:L12 | neighbors=[RematchCommand.java, BharatPVP, .rematch(), .RematchCommand()]
- "commands_setlobbycommand_setlobbycommand": "SetLobbyCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/SetLobbyCommand.java:L15 | neighbors=[SetLobbyCommand.java, .setlobby(), .SetLobbyCommand(), DeluxeHubPlugin]
- "commands_statscommand_statscommand": "StatsCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/StatsCommand.java:L11 | neighbors=[StatsCommand.java, BharatPVP, .showStats(), .StatsCommand()]
- "commands_tierscommand": "TiersCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/TiersCommand.java:L1 | neighbors=[BharatPVP, TiersCommand, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_tierscommand_tierscommand": "TiersCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/TiersCommand.java:L7 | neighbors=[TiersCommand.java, BharatPVP, .tiers(), .TiersCommand()]
- "commands_unrankedcommand": "UnrankedCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/UnrankedCommand.java:L1 | neighbors=[BharatPVP, UnrankedCommand, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_unrankedcommand_unrankedcommand": "UnrankedCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/UnrankedCommand.java:L9 | neighbors=[UnrankedCommand.java, BharatPVP, .unranked(), .UnrankedCommand()]
- "commands_viewinvcommand_viewinvcommand": "ViewInvCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ViewInvCommand.java:L14 | neighbors=[ViewInvCommand.java, BharatPVP, .viewInv(), .ViewInvCommand()]
- "commit:repo:github.com/brdshado/BharatMC@0e3294816c08c1669f8a2f21d8f1aef105064694": "0e32948 revert: remove SchedulerUtil BCTask shim (not needed)" | kind=Commit | source=git | neighbors=[BharatMC, b3ebde2 fix: team getBaseLimit uses cor…, SchedulerUtil.java, 4456bcf fix: add SchedulerUtil.BCTask n…]
- "commit:repo:github.com/brdshado/BharatMC@23c57b5ebb1cf2f14c115592d324ac74e6d0a02e": "23c57b5 build: set targetJavaVersion to 21 for cloud runner compatibility" | kind=Commit | source=git | neighbors=[build.gradle, BharatMC, 4a89de1 build: track gradle-wrapper.jar…, d1ffa97 chore: ignore build and gradle …]
- "commit:repo:github.com/brdshado/BharatMC@2be366c4c38bfeab2039e58b1c23c5edf53f5a0b": "2be366c feat(login): handle force_logout event and disconnect user immediately" | kind=Commit | source=git | neighbors=[BharatMC, 8fcf5af chore: cleanup scrap files, upd…, StoreSyncManager.java, 419b270 fix(login): pause 24h cracked s…]
- "commit:repo:github.com/brdshado/BharatMC@356cf713cad2e5810f7f5b1691b8c7f19eb49378": "356cf71 Add purple ANSI colors to debug logs and debug box" | kind=Commit | source=git | neighbors=[BharatMC, 48af006 Update bmc submodule reference, BharatLogin.java, 80ab7ec Fix debug mode parsing for bool…]
- "commit:repo:github.com/brdshado/BharatMC@46b2e6fe6a173215c28da4c08cb5f741337f6d2b": "46b2e6f fix(fallback): disconnect players cleanly when all backend lobbies are …" | kind=Commit | source=git | neighbors=[BharatMC, e2071f4 fix(fallback): pass through act…, BharatLogin.java, c6913ab fix(login): remove waiting limb…]
- "commit:repo:github.com/brdshado/BharatMC@47211afeba26dac50a95ec98d4e054d55e9f9d0c": "47211af fix(analytics): accurately classify read timeouts and disconnect reason…" | kind=Commit | source=git | neighbors=[BharatMC, 6404f60 feat(core): implement robust li…, PlayerTrackingListener.java, 56d68d5 chore: update bmc submodule wit…]
- "commit:repo:github.com/brdshado/BharatMC@4efc42e5b79c9a30b53692cf0b1fad7ecaccc965": "4efc42e fix: remove all remaining websocket calls from PlayerConnectionListener…" | kind=Commit | source=git | neighbors=[BharatMC, 76592c3 fix: resolve [Missing: msg.sent…, PlayerConnectionListener.java, d4ba41e feat: pure redis social plugin,…]
- "commit:repo:github.com/brdshado/BharatMC@61c8f575a7babd98e6142fc700e7478d535a3e40": "61c8f57 fix(telemetry): publish disconnect event with reason and hincrby churn …" | kind=Commit | source=git | neighbors=[BharatMC, d45950e fix(telemetry): make Disconnect…, PlayerTrackingListener.java, a07cb44 fix(dashboard): correct server_…]
- "commit:repo:github.com/brdshado/BharatMC@7d33071e64288aa516cce375bfb0c87ef76b9c1f": "7d33071 fix(sync): include connected player details per server in Velocity tele…" | kind=Commit | source=git | neighbors=[BharatMC, 8aa821c Fix ServerPreConnectEvent bypas…, ServerAnalyticsTask.java, c348095 update(bmc): sync live player c…]
- "commit:repo:github.com/brdshado/BharatMC@80ab7ec46e701b8e9dddc83a12a4f168b4d68a54": "80ab7ec Fix debug mode parsing for boolean and map formats" | kind=Commit | source=git | neighbors=[17b125f feat: timezone from config, 5s …, BharatMC, 356cf71 Add purple ANSI colors to debug…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@84a882ed1e30c78c93f01e9e8a489eb06eecb8a0": "84a882e fix: resolve BMC coins not working with AxVaults — add prefix-based cla…" | kind=Commit | source=git | neighbors=[166e706 Fix missing listener block for …, BharatMCAPIImpl.java, BharatMC, 923c343 feat: complete visitor intellig…]
- "commit:repo:github.com/brdshado/BharatMC@88d8c4fe09b9c14c1c7de09205207fcd59bfd8a5": "88d8c4f build: upgrade CI runner and build config to Java 25" | kind=Commit | source=git | neighbors=[build.gradle, BharatMC, 8ca08e3 fix(compatibility): use reflect…, dc98594 build: configure repo.velocityc…]
- "commit:repo:github.com/brdshado/BharatMC@8aa821cc0ad5c6bd8fba4da12a42932ce861aaa3": "8aa821c Fix ServerPreConnectEvent bypassing auth-limbo-dummy" | kind=Commit | source=git | neighbors=[7d33071 fix(sync): include connected pl…, BharatMC, f3b613c Fix premium players who registe…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@a07cb44558172d1178fc784a604086987bcafad7": "a07cb44 fix(dashboard): correct server_switch directory de-sync and implement l…" | kind=Commit | source=git | neighbors=[BharatMC, 61c8f57 fix(telemetry): publish disconn…, PlayerTrackingListener.java, f18bed0 feat(ticketing): unified multi-…]
- "commit:repo:github.com/brdshado/BharatMC@a8481005648865cbd5cf6b2d05907479014a1e6f": "a848100 fix(login): add 400ms fail-safe fallback to prevent players getting stu…" | kind=Commit | source=git | neighbors=[91e6163 fix(login): direct intercept Lo…, BharatMC, 89322c9 fix(core): migrate to native pr…, EmbeddedAuthSession.java]
- "commit:repo:github.com/brdshado/BharatMC@b3ebde2da2fb52849e8631013d3dc00a2d567659": "b3ebde2 fix: team getBaseLimit uses correct config key 'default-max-members' (w…" | kind=Commit | source=git | neighbors=[0e32948 revert: remove SchedulerUtil BC…, BharatMC, 2a040d9 fix: all staff/perk commands ac…, TeamManager.java]
- "commit:repo:github.com/brdshado/BharatMC@b70c9545b1a964dc138229a384aa86a998c48aff": "b70c954 fix(build): add missing ChannelHandlerContext import in EmbeddedAuthCha…" | kind=Commit | source=git | neighbors=[41123c8 fix(embedded): fix LoginStart b…, BharatMC, 91e6163 fix(login): direct intercept Lo…, EmbeddedAuthChannelInitializer.java]
- "commit:repo:github.com/brdshado/BharatMC@d333a529193417ebca0360a6a793cb472daf005c": "d333a52 fix(telemetry): remove redundant main class event registration to fix s…" | kind=Commit | source=git | neighbors=[d14f352 fix(telemetry): relocate Discon…, BharatMC, 5287c3b fix(telemetry): re-add Disconne…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@d45950e21adb904028ea81ae70384035cc2f7e22": "d45950e fix(telemetry): make DisconnectEvent null-safe and prevent silent proxy…" | kind=Commit | source=git | neighbors=[61c8f57 fix(telemetry): publish disconn…, BharatMC, c3a9f9e fix(telemetry): inject startup …, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@dc985946576e105085104dfa26280a54e8b38b8c": "dc98594 build: configure repo.velocityctd.com repository and 4.1.2-SNAPSHOT" | kind=Commit | source=git | neighbors=[4a89de1 build: track gradle-wrapper.jar…, build.gradle, BharatMC, 88d8c4f build: upgrade CI runner and bu…]
- "commit:repo:github.com/brdshado/BharatMC@e2071f4e8c922637b0b857ce11a46f096656fab4": "e2071f4 fix(fallback): pass through actual backend kick reason instead of gener…" | kind=Commit | source=git | neighbors=[46b2e6f fix(fallback): disconnect playe…, BharatMC, e973a36 fix(embedded): gracefully handl…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@e3d3d1c7db25080e7ab07c1392d72943785a244e": "e3d3d1c fix(embedded-auth): drop unmapped LOGIN packets in pre-filter to preven…" | kind=Commit | source=git | neighbors=[BharatMC, e580535 fix(embedded-auth): directly pa…, EmbeddedAuthChannelInitializer.java, e973a36 fix(embedded): gracefully handl…]
- "commit:repo:github.com/brdshado/BharatMC@f3b613c22adebc333f96f18f0b05f308ba574e2d": "f3b613c Fix premium players who registered on dashboard being treated as cracked" | kind=Commit | source=git | neighbors=[8aa821c Fix ServerPreConnectEvent bypas…, BharatMC, 347fb9e chore: update bmc submodule ref…, BharatLogin.java]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-041.json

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
