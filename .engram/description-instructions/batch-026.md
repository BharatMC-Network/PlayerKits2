# Node Description Batch 27 of 206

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

- "velocity_websocketclient": "WebSocketClient.java" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Gson, HttpClient, JsonObject, Logger, WebSocketClient]
- "velocity_websocketclient_websocketclient_handlemessage": ".handleMessage()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L273 | neighbors=[WebSocketClient, .handleVotePartyReached(), .handleVotePartyUpdate(), .handleVoteReceived(), .sendMessage(), .sendStatus()]
- "versions_nmsmanager": "NMSManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ItemMeta, ItemStack, NamespacedKey, PlayerKits2, ServerVersion]
- "versions_version_version": "Version" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/Version.java:L6 | neighbors=[Version.java, Method, .addClass(), .addMethod(), .getClassRef(), .getMethodRef()]
- "world_launchpad_launchpad": "Launchpad" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Launchpad.java:L20 | neighbors=[Launchpad.java, Material, Module, .Launchpad(), .onDisable(), .onEnable()]
- "abstractinventory": "AbstractInventory" | kind=code-symbol | neighbors=[MenuAction.java, DeluxeHubCommand.java, CustomGUI.java, CustomGUI, InventoryManager, InventoryTask]
- "actions_broadcastmessageaction": "BroadcastMessageAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/BroadcastMessageAction.java:L1 | neighbors=[Action, BroadcastMessageAction, bukkit, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "actions_consolecommandaction": "ConsoleCommandAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ConsoleCommandAction.java:L1 | neighbors=[Action, ConsoleCommandAction, bukkit, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "actions_menuaction": "MenuAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/MenuAction.java:L1 | neighbors=[AbstractInventory, Action, MenuAction, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "api_playerkitsapi_playerkitsapi": "PlayerKitsAPI" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/api/PlayerKitsAPI.java:L10 | neighbors=[PlayerKitsAPI.java, .getKitCooldown(), .getOneTimeReady(), .getPlugin(), .PlayerKitsAPI(), PlayerKits2]
- "api_socialapiclient": "SocialApiClient.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L1 | neighbors=[SocialApiClient, Gson, Logger, SocialConfig, d4ba41e feat: pure redis social plugin,…, e77f6ba Permanent backup of BharatMC V5…]
- "apiclient": "ApiClient" | kind=code-symbol | neighbors=[ServiceLocator.java, CommandJobManager.java, CommandJobManager, BharatSync.java, BharatSync, BharatSyncVelocity.java]
- "arena_arenamanager_arenamanager": "ArenaManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/ArenaManager.java:L13 | neighbors=[ArenaManager.java, ActiveMatch, .ArenaManager(), .handleIncomingRedisMatch(), .prepareSlimeWorldAsync(), BharatPVP]
- "arena_combatmanager_duelmatch": "DuelMatch" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L111 | neighbors=[CombatManager.java, .DuelMatch(), .getArenaName(), .getMode(), .getStartTime(), Location]
- "bharatcore_bharatcore_bharatcore_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L125 | neighbors=[BharatCore, .getInstance(), .isModuleEnabled(), .registerAllCommands(), .registerPermissions(), .verifyClassIntegrity()]
- "bharatkeyall_bharatkeyall": "BharatKeyall.java" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/BharatKeyall.java:L1 | neighbors=[BharatKeyall, bukkit, JavaPlugin, KeyallManager, 166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…]
- "bountyservice": "BountyService" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, BmcBountyPlugin, BountyCommand.java, BountyCommand, GuiManager.java, GuiManager]
- "coinflip": "CoinFlip" | kind=code-symbol | neighbors=[CoinFlipApi.java, GuiManager.java, GuiListener.java, CoinFlipManager.java, CoinFlipManager, JoinResult]
- "combatmanager": "CombatManager" | kind=code-symbol | neighbors=[BharatCore, LeaveCommand.java, CombatListener.java, CombatListener, BharatPVP, SpectateManager.java]
- "command_bountycommand_bountycommand_add": ".add()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L67 | neighbors=[BountyCommand, .cooldown(), .parseAmount(), .use(), .onCommand(), .onTabComplete()]
- "command_customcommandhandler": "CustomCommandHandler.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommandHandler.java:L1 | neighbors=[CustomCommandHandler, DeluxeHubPlugin, Module, ModuleType, PaperCommandManager, e77f6ba Permanent backup of BharatMC V5…]
- "commands_afkcommand": "AFKCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKCommand.java:L1 | neighbors=[BharatCore, AFKCommand, Location, Player, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_afkzonecommand": "AFKZoneCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKZoneCommand.java:L1 | neighbors=[BharatCore, AFKZoneCommand, Location, Player, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_arenacommand": "ArenaCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L1 | neighbors=[BharatPVP, ArenaCommand, ItemStack, NamedTextColor, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_battlekitcommand": "BattleKitCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L1 | neighbors=[BharatPVP, BattleKitCommand, ItemStack, Material, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_blackmarketcommand": "BlackMarketCommand.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/BlackMarketCommand.java:L1 | neighbors=[BharatPolice, BlackMarketCommand, ConfigManager, Player, PoliceManager, 85d4ed9 Add Data Import/Export feature]
- "commands_chatcolorcommand": "ChatColorCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatColorCommand.java:L1 | neighbors=[BharatCore, ChatColorCommand, Player, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_chatcolorcommand_chatcolorcommand": "ChatColorCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatColorCommand.java:L11 | neighbors=[ChatColorCommand.java, BharatCore, .chatColor(), .ChatColorCommand(), .resetChatColor(), .setChatColor()]
- "commands_chatmanagementcommands_chatmanagementcommands": "ChatManagementCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatManagementCommands.java:L14 | neighbors=[ChatManagementCommands.java, BharatCore, .ChatManagementCommands(), .clearChat(), .clearPlayerChat(), .lockChat()]
- "commands_corecommands_corecommands": "CoreCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/CoreCommands.java:L15 | neighbors=[CoreCommands.java, BharatCore, .CoreCommands(), .debugPerms(), .settings(), .syncCommands()]
- "commands_duelcommand": "DuelCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L1 | neighbors=[BharatPVP, DuelCommand, NamedTextColor, Player, PlayerProfile, e77f6ba Permanent backup of BharatMC V5…]
- "commands_emojicommands": "EmojiCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EmojiCommands.java:L1 | neighbors=[BharatCore, EmojiCommands, ConfigurationSection, Player, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_entitycommands": "EntityCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EntityCommands.java:L1 | neighbors=[BharatCore, bukkit, EntityCommands, World, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_fircommand_fircommand": "FirCommand" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/FirCommand.java:L11 | neighbors=[FirCommand.java, BharatPolice, .FirCommand(), .registerFir(), .setStation(), FirManager]
- "commands_friendcommand": "FriendCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L1 | neighbors=[BharatMCSocial, FriendCommand, LegacyComponentSerializer, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…]
- "commands_glowcommand_glowcommand": "GlowCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GlowCommand.java:L14 | neighbors=[GlowCommand.java, BharatCore, .glow(), .GlowCommand(), .resetGlow(), .setGlow()]
- "commands_godadmincommand": "GodAdminCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GodAdminCommand.java:L1 | neighbors=[BharatCore, GodAdminCommand, Player, PlayerProfile, b228fc5 Sync: SEO improvements and vari…, f18bed0 feat(ticketing): unified multi-…]
- "commands_lastseencommand": "LastSeenCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L1 | neighbors=[BharatMCSocial, LastSeenCommand, LegacyComponentSerializer, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…]
- "commands_leavecommand": "LeaveCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/LeaveCommand.java:L1 | neighbors=[BharatPVP, bukkit, CombatManager, LeaveCommand, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_linkcommand": "LinkCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L1 | neighbors=[BharatMCSocial, LinkCommand, NamedTextColor, Player, SimpleCommand, d4ba41e feat: pure redis social plugin,…]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-026.json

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
