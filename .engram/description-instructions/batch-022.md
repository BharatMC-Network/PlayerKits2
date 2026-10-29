# Node Description Batch 23 of 206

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

- "commands_afkzonecommand_afkzonecommand": "AFKZoneCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKZoneCommand.java:L11 | neighbors=[AFKZoneCommand.java, BharatCore, .AFKZoneCommand(), .create(), .list(), .reload()]
- "commands_arenacommand_arenacommand_savepart": ".savePart()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L127 | neighbors=[ArenaCommand, .triggerSync(), .setCenter(), .setCorner1(), .setCorner2(), .setSpawn1()]
- "commands_bmcvcommand": "BMCVCommand.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L1 | neighbors=[BharatSyncVelocity, BMCVCommand, MessageManager, NamedTextColor, SecurityManager, ServiceLocator]
- "commands_chatmanagementcommands": "ChatManagementCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatManagementCommands.java:L1 | neighbors=[BharatCore, bukkit, BukkitCommandActor, ChatManagementCommands, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_corecommands": "CoreCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/CoreCommands.java:L1 | neighbors=[BharatCore, bukkit, CoreCommands, Location, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_dndcommand_dndcommand": "DndCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L9 | neighbors=[DndCommand.java, BharatMCSocial, .DndCommand(), .execute(), .hasPermission(), .suggest()]
- "commands_emotecommand_emotecommand": "EmoteCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L13 | neighbors=[EmoteCommand.java, BharatMCSocial, .EmoteCommand(), .execute(), .hasPermission(), .suggest()]
- "commands_ffacommand": "FFACommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/FFACommand.java:L1 | neighbors=[BharatPVP, bukkit, FFACommand, MapManager, Player, World]
- "commands_glowcommand": "GlowCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GlowCommand.java:L1 | neighbors=[BharatCore, GlowCommand, Player, 85d4ed9 Add Data Import/Export feature, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_godadmincommand_godadmincommand": "GodAdminCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GodAdminCommand.java:L13 | neighbors=[GodAdminCommand.java, BharatCore, .addTime(), .checkTime(), .GodAdminCommand(), .removeTime()]
- "commands_historycommand": "HistoryCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/HistoryCommand.java:L1 | neighbors=[BharatPVP, bukkit, HistoryCommand, NamedTextColor, Player, PlayerProfile]
- "commands_ignorecommand_ignorecommand": "IgnoreCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L14 | neighbors=[IgnoreCommand.java, BharatMCSocial, .execute(), .hasPermission(), .IgnoreCommand(), .suggest()]
- "commands_ignorelistcommand_ignorelistcommand": "IgnoreListCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L9 | neighbors=[IgnoreListCommand.java, BharatMCSocial, .execute(), .hasPermission(), .IgnoreListCommand(), .suggest()]
- "commands_lastseencommand_lastseencommand": "LastSeenCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L12 | neighbors=[LastSeenCommand.java, BharatMCSocial, .execute(), .LastSeenCommand(), .leg(), .suggest()]
- "commands_lobbycommand": "LobbyCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/LobbyCommand.java:L1 | neighbors=[bukkit, LobbyCommand, DeluxeHubPlugin, Location, ModuleType, Player]
- "commands_msgcommand_msgcommand": "MsgCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L10 | neighbors=[MsgCommand.java, BharatMCSocial, .execute(), .hasPermission(), .MsgCommand(), .suggest()]
- "commands_namecolorcommand": "NameColorCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NameColorCommand.java:L1 | neighbors=[BharatCore, NameColorCommand, Player, 85d4ed9 Add Data Import/Export feature, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_nickcommand": "NickCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NickCommand.java:L1 | neighbors=[BharatCore, NickCommand, Player, 8020bf4 feat(core): implement vanish pr…, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_partycommand": "PartyCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L1 | neighbors=[BharatPVP, bukkit, PartyCommand, MapManager, Party, Player]
- "commands_playtimecommand": "PlaytimeCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PlaytimeCommand.java:L1 | neighbors=[BharatCore, PlaytimeCommand, OfflinePlayer, Player, PlayerProfile, e77f6ba Permanent backup of BharatMC V5…]
- "commands_profilecommand_profilecommand": "ProfileCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L12 | neighbors=[ProfileCommand.java, BharatMCSocial, .execute(), .leg(), .ProfileCommand(), .suggest()]
- "commands_queuecommand": "QueueCommand.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/QueueCommand.java:L1 | neighbors=[BharatRTP, CommandExecutor, QueueCommand, Player, TabCompleter, Zone]
- "commands_queuecommand_queuecommand": "QueueCommand" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/QueueCommand.java:L15 | neighbors=[QueueCommand.java, BharatRTP, CommandExecutor, .onCommand(), .onTabComplete(), .QueueCommand()]
- "commands_replycommand_replycommand": "ReplyCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L13 | neighbors=[ReplyCommand.java, BharatMCSocial, .execute(), .hasPermission(), .ReplyCommand(), .suggest()]
- "commands_rtpcommand": "RtpCommand.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/RtpCommand.java:L1 | neighbors=[BharatRTP, CommandExecutor, RtpCommand, Player, TabCompleter, Zone]
- "commands_rtpcommand_rtpcommand": "RtpCommand" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/RtpCommand.java:L16 | neighbors=[RtpCommand.java, BharatRTP, CommandExecutor, .onCommand(), .onTabComplete(), .RtpCommand()]
- "commands_shardscommands_shardscommands": "ShardsCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ShardsCommands.java:L12 | neighbors=[ShardsCommands.java, BharatCore, .claim(), .shards(), .shardsAdmin(), .ShardsCommands()]
- "commands_socialcommand_socialcommand": "SocialCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L9 | neighbors=[SocialCommand.java, BharatMCSocial, .execute(), .hasPermission(), .SocialCommand(), .suggest()]
- "commands_warpcommands_warpcommands": "WarpCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WarpCommands.java:L12 | neighbors=[WarpCommands.java, BharatCore, .delWarp(), .setWarp(), .warp(), .WarpCommands()]
- "commands_wildcommand_wildcommand": "WildCommand" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/WildCommand.java:L16 | neighbors=[WildCommand.java, BharatRTP, CommandExecutor, .onCommand(), .onTabComplete(), .WildCommand()]
- "commands_zonecommand_zonecommand": "ZoneCommand" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/ZoneCommand.java:L18 | neighbors=[ZoneCommand.java, BharatRTP, CommandExecutor, .onCommand(), .onTabComplete(), .ZoneCommand()]
- "commit:repo:github.com/brdshado/BharatMC@4b8bdbb12da026f70283eaae214af05d0a85adc3": "4b8bdbb Fix: Add active players to analytics payload and auto-wipe ghost player…" | kind=Commit | source=git | neighbors=[BharatMC, 17b125f feat: timezone from config, 5s …, HotbarItem.java, BharatLogin.java, BharatSync.java, ServerAnalyticsTask.java]
- "commit:repo:github.com/brdshado/BharatMC@67bc0cec9d2498099be123a171ef320163b7d1c1": "67bc0ce feat: implement force_execute flag to bypass offline player and server …" | kind=Commit | source=git | neighbors=[2a040d9 fix: all staff/perk commands ac…, BharatMC, 84057ec Update bmc submodule with lates…, CommandJob.java, CommandJobManager.java, PinataConfigManager.java]
- "commit:repo:github.com/brdshado/BharatMC@84960bbc3efc8adf4a9c8530b17ee03f03a0fca7": "84960bb Fix 1.21.2-1.21.4 held_item_slot and packet IDs causing ViaVersion SET_…" | kind=Commit | source=git | neighbors=[BharatMC, c8cd2a2 feat: shortlink redirection sys…, AbstractProtocolAdapter.java, Modern1212ProtocolAdapter.java, Modern26xProtocolAdapter.java, ProtocolCompatibilityInspectionTest.java]
- "config_configmigrator": "ConfigMigrator.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ConfigMigrator, MigrationFunction, VersionMigration, FileConfiguration, JavaPlugin]
- "config_configmigrator_versionmigration": "VersionMigration" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L220 | neighbors=[ConfigMigrator.java, .apply(), .getSourceVersion(), .getTargetVersion(), .VersionMigration(), MigrationFunction]
- "contract_contractservice": "ContractService.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/contract/ContractService.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BmcBountyPlugin, Bounty, bukkit, ContractService, Player]
- "dependencies_metrics_jsonobjectbuilder": "JsonObjectBuilder" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L721 | neighbors=[Metrics.java, .appendField(), .appendFieldUnescaped(), .appendNull(), .build(), .escape()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L103 | neighbors=[InventoryEditActionsEditManager, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickEditAction(), .getActionSlot(), .getType()]
- "edit_inventoryeditmanager_inventoryeditmanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L78 | neighbors=[InventoryEditManager, .clickInventory(), .setActionItemLore(), .setAutoArmor(), .setCooldown(), .setOneTime()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-022.json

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
