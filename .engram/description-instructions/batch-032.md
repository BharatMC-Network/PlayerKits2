# Node Description Batch 33 of 206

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

- "velocity_voteremindermanager": "VoteReminderManager.java" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Logger, ProxyServer, ScheduledTask, ReminderMessage, VoteReminderManager]
- "versions_nmsmanager_nmsmanager_getnbtcompound": ".getNBTCompound()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L394 | neighbors=[NMSManager, .getTagStringItem(), .removeTagItem(), .setAttributes(), .setNBT(), .setTagStringItem()]
- "actions_actionbaraction": "ActionbarAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ActionbarAction.java:L1 | neighbors=[Action, ActionbarAction, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "actions_closeinventoryaction": "CloseInventoryAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/CloseInventoryAction.java:L1 | neighbors=[Action, CloseInventoryAction, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "actions_commandaction": "CommandAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/CommandAction.java:L1 | neighbors=[Action, CommandAction, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "actions_messageaction": "MessageAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/MessageAction.java:L1 | neighbors=[Action, MessageAction, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "actions_potioneffectaction": "PotionEffectAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/PotionEffectAction.java:L1 | neighbors=[Action, PotionEffectAction, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "actions_proxyaction": "ProxyAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ProxyAction.java:L1 | neighbors=[Action, ProxyAction, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "actions_titleaction": "TitleAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/TitleAction.java:L1 | neighbors=[Action, TitleAction, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "api_coinflipapi": "CoinFlipApi.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/api/CoinFlipApi.java:L1 | neighbors=[CoinFlipApi, CoinFlip, CoinFlipManager, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "api_coinflipapi_coinflipapi": "CoinFlipApi" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/api/CoinFlipApi.java:L10 | neighbors=[CoinFlipApi.java, .CoinFlipApi(), .getActiveCoinFlips(), .getCoinFlip(), CoinFlipManager]
- "api_expansionplayerkits": "ExpansionPlayerKits.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L1 | neighbors=[ExpansionPlayerKits, PlaceholderExpansion, Player, PlayerKits2, e77f6ba Permanent backup of BharatMC V5…]
- "arena_mapmanager_arenatemplate": "ArenaTemplate" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L19 | neighbors=[MapManager.java, .ArenaTemplate(), .isInSafeZone(), CameraPath, Location]
- "armorstand": "ArmorStand" | kind=code-symbol | neighbors=[VisualManager.java, VisualManager, ArmorStandName.java, LeaderboardManager.java, LeaderboardManager]
- "bharatcore_bharatcore_bharatcore_ismoduleenabled": ".isModuleEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L832 | neighbors=[BharatCore, .onEnable(), .registerAllCommands(), .registerDynamicPermissions(), .registerPermissions()]
- "bharatcore_bharatcore_bharatcore_registerallcommands": ".registerAllCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L852 | neighbors=[BharatCore, .onEnable(), .isModuleEnabled(), .registerCommand(), .registerModule()]
- "bharatcore_bharatcore_bharatcore_registerpermissions": ".registerPermissions()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L1052 | neighbors=[BharatCore, .onEnable(), .isModuleEnabled(), .registerDynamicPermissions(), .registerPerm()]
- "bharathub_deluxehubplugin_deluxehubplugin_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L73 | neighbors=[DeluxeHubPlugin, .getConfigManager(), .IsCompatible(), .printBharatHubBanner(), .reload()]
- "bharatmcapi": "BharatMCAPI" | kind=code-symbol | neighbors=[BharatMCAPIImpl, BharatMCAPIImpl.java, BharatMCAPIImpl, BharatSync.java, BharatSync]
- "bmctools_bmctoolsplugin": "BMCToolsPlugin.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/BMCToolsPlugin.java:L1 | neighbors=[BMCToolsPlugin, CustomItemService, ExpirationTracker, JavaPlugin, e77f6ba Permanent backup of BharatMC V5…]
- "bufferedimage": "BufferedImage" | kind=code-symbol | neighbors=[JoinLeaveListener.java, CacheManager, AuthPresentationManager.java, GenerateAuthImages.java, GenerateDiagnosticImage.java]
- "bukkitcommandactor": "BukkitCommandActor" | kind=code-symbol | neighbors=[BharatCore.java, BharatCore, BharatPolice.java, BharatPolice, ChatManagementCommands.java]
- "channel": "Channel" | kind=code-symbol | neighbors=[EmbeddedAuthChannelInitializer.java, EmbeddedAuthServer.java, EmbeddedAuthServer, EmbeddedAuthSession.java, EmbeddedAuthSession]
- "color_iridiumcolorapi_iridiumcolorapi_getclosestcolor": ".getClosestColor()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/IridiumColorAPI.java:L224 | neighbors=[IridiumColorAPI, .color(), .createGradient(), .createRainbow(), .getColor()]
- "command_bountycommand_bountycommand_use": ".use()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L207 | neighbors=[BountyCommand, .add(), .onCommand(), .search(), .track()]
- "command_customcommandloader_customcommandloader": "CustomCommandLoader" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommandLoader.java:L9 | neighbors=[CustomCommandLoader.java, BaseCommand, .CustomCommandLoader(), .onDefault(), CustomCommandHandler]
- "commands_arenacommand_arenacommand_triggersync": ".triggerSync()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L142 | neighbors=[ArenaCommand, .saveMeta(), .savePart(), .setCam(), .setSafezone()]
- "commands_battlekitcommand_battlekitcommand_triggersync": ".triggerSync()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L342 | neighbors=[BattleKitCommand, .createKit(), .deleteKit(), .setInv(), .updateMeta()]
- "commands_bmccommand_bmccommand_notifyplayercoinchange": ".notifyPlayerCoinChange()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L988 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins(), .createPlaceholders(), .parseBalanceFromResponse()]
- "commands_bmccommand_bmccommand_updateplayerdataandtab": ".updatePlayerDataAndTab()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1609 | neighbors=[BMCCommand, .handleGiveCoins(), .handlePayCommand(), .handleTakeCoins(), .clearAllPlaceholderCaches()]
- "commands_buildmodecommand_buildmodecommand": "BuildModeCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/BuildModeCommand.java:L19 | neighbors=[BuildModeCommand.java, .buildMode(), .BuildModeCommand(), .remove(), DeluxeHubPlugin]
- "commands_chatcommands": "ChatCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatCommands.java:L1 | neighbors=[BharatCore, bukkit, ChatCommands, Player, 85d4ed9 Add Data Import/Export feature]
- "commands_deluxehubcommand_deluxehubcommand": "DeluxeHubCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/DeluxeHubCommand.java:L27 | neighbors=[DeluxeHubCommand.java, .DeluxeHubCommand(), .main(), .tabComplete(), DeluxeHubPlugin]
- "commands_dndcommand": "DndCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L1 | neighbors=[BharatMCSocial, DndCommand, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…]
- "commands_emojicommands_emojicommands": "EmojiCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EmojiCommands.java:L14 | neighbors=[EmojiCommands.java, BharatCore, .EmojiCommands(), .listEmojis(), .showEmojiInfo()]
- "commands_emotecommand": "EmoteCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L1 | neighbors=[BharatMCSocial, EmoteCommand, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…]
- "commands_ffacommand_ffacommand": "FFACommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/FFACommand.java:L12 | neighbors=[FFACommand.java, BharatPVP, .defaultFfa(), .FFACommand(), .joinFFA()]
- "commands_fircommand": "FirCommand.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/FirCommand.java:L1 | neighbors=[BharatPolice, FirCommand, FirManager, Player, 85d4ed9 Add Data Import/Export feature]
- "commands_helpcommand": "HelpCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/HelpCommand.java:L1 | neighbors=[BharatPVP, HelpCommand, NamedTextColor, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_helpcommand_helpcommand": "HelpCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/HelpCommand.java:L12 | neighbors=[HelpCommand.java, BharatPVP, .HelpCommand(), .sendHelpLine(), .showHelp()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-032.json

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
