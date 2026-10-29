# Node Description Batch 34 of 206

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
LANGUAGE: each entry has a `lang=` marker giving the language of its source.
Write that entry's description in EXACTLY that language. Do not translate to
a single common language — match each node's source language individually.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "commands_historycommand_historycommand": "HistoryCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/HistoryCommand.java:L18 | neighbors=[HistoryCommand.java, BharatPVP, .formatDuration(), .history(), .HistoryCommand()] | lang=en
- "commands_ignorecommand": "IgnoreCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L1 | neighbors=[BharatMCSocial, IgnoreCommand, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_ignorelistcommand": "IgnoreListCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L1 | neighbors=[BharatMCSocial, IgnoreListCommand, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_keyallcommand": "KeyallCommand.java" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/commands/KeyallCommand.java:L1 | neighbors=[BharatKeyall, CommandExecutor, KeyallCommand, KeyallManager, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_keyallcommand_keyallcommand": "KeyallCommand" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/commands/KeyallCommand.java:L9 | neighbors=[KeyallCommand.java, BharatKeyall, CommandExecutor, .KeyallCommand(), .onCommand()] | lang=en
- "commands_kitsavecommand": "KitSaveCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/KitSaveCommand.java:L1 | neighbors=[BharatPVP, KitSaveCommand, ItemStack, Player, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_lobbyitemcommand": "LobbyItemCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/LobbyItemCommand.java:L1 | neighbors=[BharatPVP, LobbyItemCommand, Material, Player, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_lobbyitemcommand_lobbyitemcommand": "LobbyItemCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/LobbyItemCommand.java:L12 | neighbors=[LobbyItemCommand.java, BharatPVP, .clear(), .LobbyItemCommand(), .setItem()] | lang=en
- "commands_mailcommand": "MailCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L1 | neighbors=[BharatMCSocial, MailCommand, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_mailcommand_mailcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L23 | neighbors=[MailCommand, .handleClear(), .handleInbox(), .handleSend(), .sendHelp()] | lang=en
- "commands_misccommand_misccommand": "MiscCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/MiscCommand.java:L10 | neighbors=[MiscCommand.java, .fly(), .ping(), .spawn(), .trim()] | lang=en
- "commands_msgcommand": "MsgCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L1 | neighbors=[BharatMCSocial, MsgCommand, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_networkcommand_networkcommand": "NetworkCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/NetworkCommand.java:L13 | neighbors=[NetworkCommand.java, BharatPVP, .network(), .NetworkCommand(), Gson] | lang=en
- "commands_nickcommand_nickcommand": "NickCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NickCommand.java:L11 | neighbors=[NickCommand.java, BharatCore, .nick(), .NickCommand(), .unnick()] | lang=en
- "commands_nightvisioncommand": "NightVisionCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NightVisionCommand.java:L1 | neighbors=[BharatCore, NightVisionCommand, Player, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…] | lang=en
- "commands_ordercommand": "OrderCommand.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/commands/OrderCommand.java:L1 | neighbors=[BMCOrders, CommandExecutor, OrderCommand, Player, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_ordercommand_ordercommand": "OrderCommand" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/commands/OrderCommand.java:L10 | neighbors=[OrderCommand.java, BMCOrders, CommandExecutor, .onCommand(), .OrderCommand()] | lang=en
- "commands_replycommand": "ReplyCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L1 | neighbors=[BharatMCSocial, ReplyCommand, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_rtpqueuecommand": "RtpQueueCommand.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/RtpQueueCommand.java:L1 | neighbors=[BharatRTP, CommandExecutor, RtpQueueCommand, Player, b228fc5 Sync: SEO improvements and vari…] | lang=en
- "commands_rtpqueuecommand_rtpqueuecommand": "RtpQueueCommand" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/RtpQueueCommand.java:L10 | neighbors=[RtpQueueCommand.java, BharatRTP, CommandExecutor, .onCommand(), .RtpQueueCommand()] | lang=en
- "commands_setlobbycommand": "SetLobbyCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/SetLobbyCommand.java:L1 | neighbors=[SetLobbyCommand, DeluxeHubPlugin, ModuleType, Player, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_setparkourspawncommand_setparkourspawncommand": "SetParkourSpawnCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/SetParkourSpawnCommand.java:L15 | neighbors=[SetParkourSpawnCommand.java, BaseCommand, .onDefault(), .SetParkourSpawnCommand(), DeluxeHubPlugin] | lang=en
- "commands_socialcommand": "SocialCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L1 | neighbors=[BharatMCSocial, SocialCommand, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_spawncommand": "SpawnCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/SpawnCommand.java:L1 | neighbors=[BharatCore, SpawnCommand, Location, Player, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_spawncommand_spawncommand": "SpawnCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/SpawnCommand.java:L11 | neighbors=[SpawnCommand.java, BharatCore, .setSpawn(), .spawn(), .SpawnCommand()] | lang=en
- "commands_spectatecommand": "SpectateCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/SpectateCommand.java:L1 | neighbors=[BharatPVP, bukkit, SpectateCommand, Player, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_spectatecommand_spectatecommand": "SpectateCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/SpectateCommand.java:L9 | neighbors=[SpectateCommand.java, BharatPVP, .spectate(), .SpectateCommand(), .stopSpectate()] | lang=en
- "commands_staffcommands_staffcommands_gamemode": ".gamemode()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L130 | neighbors=[StaffCommands, .gma(), .gmc(), .gms(), .gmsp()] | lang=en
- "commands_statscommand": "StatsCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/StatsCommand.java:L1 | neighbors=[BharatPVP, StatsCommand, Player, PlayerProfile, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_statuscommand": "StatusCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L1 | neighbors=[BharatMCSocial, StatusCommand, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commands_votecommand_votecommand": "VoteCommand" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/VoteCommand.java:L17 | neighbors=[VoteCommand.java, BharatSync, CommandExecutor, .onCommand(), .VoteCommand()] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@17b125fb7f68631df3be432b1119abd83823f615": "17b125f feat: timezone from config, 5s heartbeat, session DB persistence, per-p…" | kind=Commit | source=git | neighbors=[BharatMC, 80ab7ec Fix debug mode parsing for bool…, PlayerTrackingListener.java, ServerAnalyticsTask.java, 4b8bdbb Fix: Add active players to anal…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2a040d955c280130784aa6f2609c8f947fac78bb": "2a040d9 fix: all staff/perk commands accept CommandSender - console can now run…" | kind=Commit | source=git | neighbors=[BharatMC, PerkCommands.java, StaffCommands.java, 67bc0ce feat: implement force_execute f…, b3ebde2 fix: team getBaseLimit uses cor…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@404265d7013e2e3c1958b0a92b2a961ce83f9502": "404265d feat(diagnostics): add DiagnosticDisconnectListener and activate Phase …" | kind=Commit | source=git | neighbors=[BharatMC, 419b270 fix(login): pause 24h cracked s…, DiagnosticDisconnectListener.java, BharatLogin.java, 5287c3b fix(telemetry): re-add Disconne…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@41123c8a9addcb0dcf97a09c4577544e6bedee05": "41123c8 fix(embedded): fix LoginStart buffer offset and write via full channel …" | kind=Commit | source=git | neighbors=[BharatMC, b70c954 fix(build): add missing Channel…, EmbeddedAuthChannelInitializer.java, EmbeddedAuthSession.java, 44ad086 fix(core): remove terrain wait …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@417f204887fcd39c22ff779f4bdc7b230d1825b8": "417f204 Fix NoClassDefFoundError by removing dependency on missing Velocity Fal…" | kind=Commit | source=git | neighbors=[101d30f Optimize reflection, fix concur…, BharatMC, 6efc66f chore(bmc): update bmc pointer …, BharatLogin.java, RedirectUtil.java] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@419b270c73aacb50fdcea3b09ac86df5d2b45797": "419b270 fix(login): pause 24h cracked session while online, trigger countdown o…" | kind=Commit | source=git | neighbors=[404265d feat(diagnostics): add Diagnost…, BharatMC, 2be366c feat(login): handle force_logou…, RedisManager.java, BharatLogin.java] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5287c3b8c22dc6af94fbaaf47b289acfecfa94ec": "5287c3b fix(telemetry): re-add DisconnectEvent listener in PlayerTrackingListen…" | kind=Commit | source=git | neighbors=[BharatMC, 404265d feat(diagnostics): add Diagnost…, PlayerTrackingListener.java, BharatLogin.java, d333a52 fix(telemetry): remove redundan…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@81a9df8d3c61b98c0bbf62b41337f77641b225ee": "81a9df8 clean: remove bloated 1.13 check, forbidden passwords, extra commands a…" | kind=Commit | source=git | neighbors=[BharatMC, 67962b1 clean: completely purge present…, EmbeddedAuthSession.java, BharatLogin.java, e580535 fix(embedded-auth): directly pa…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@8ca08e3b855ed5be2d0a318fcac3adf08d9e66ac": "8ca08e3 fix(compatibility): use reflection for DisconnectEvent optional getters" | kind=Commit | source=git | neighbors=[88d8c4f build: upgrade CI runner and bu…, BharatMC, c6913ab fix(login): remove waiting limb…, PlayerTrackingListener.java, BharatLogin.java] | lang=en

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-033.json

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
