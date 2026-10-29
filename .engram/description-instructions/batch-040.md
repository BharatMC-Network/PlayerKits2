# Node Description Batch 41 of 206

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

- "api_socialapiclient_socialapiclient_signrequest": ".signRequest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L411 | neighbors=[SocialApiClient, .delete(), .get(), .post()]
- "apiexception": "ApiException" | kind=code-symbol | neighbors=[BMCCommand.java, InsufficientBalanceException, BMCCoinApiClient.java, PlaceholderManager.java]
- "arena_arenamanager_activematch": "ActiveMatch" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/ArenaManager.java:L77 | neighbors=[ArenaManager.java, .ActiveMatch(), Location, World]
- "arena_combatmanager_combatmanager_endmatch": ".endMatch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L447 | neighbors=[CombatManager, .getMatch(), .handleForfeit(), .handleOOB()]
- "arena_combatmanager_combatmanager_handleoob": ".handleOOB()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L74 | neighbors=[CombatManager, .endMatch(), .replaceWorld(), .startBoundsTask()]
- "arena_combatmanager_combatmanager_startboundstask": ".startBoundsTask()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L36 | neighbors=[CombatManager, .CombatManager(), .handleOOB(), .isInside()]
- "arena_combattagmanager": "CombatTagManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatTagManager.java:L1 | neighbors=[CombatTagManager, BharatPVP, Player, e77f6ba Permanent backup of BharatMC V5…]
- "arena_mapmanager_mapmanager_mapmanager": ".MapManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L64 | neighbors=[MapManager, .cleanupOrphanedMaps(), .loadTemplatesFromDatabase(), .setupSlimeWorld()]
- "bharatcore_bharatcore_bharatcore_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L68 | neighbors=[BharatCore, .getLandsManager(), .onEnable(), .onLoad()]
- "bharatcore_bharatcore_bharatcore_registerdynamicpermissions": ".registerDynamicPermissions()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L1166 | neighbors=[BharatCore, .isModuleEnabled(), .registerPerm(), .registerPermissions()]
- "bharathub_deluxehubplugin_deluxehubplugin_getcommandmanager": ".getCommandManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L270 | neighbors=[DeluxeHubPlugin, .onCommand(), .onTabComplete(), .reload()]
- "bharathub_deluxehubplugin_deluxehubplugin_reload": ".reload()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L198 | neighbors=[DeluxeHubPlugin, .onEnable(), .getCommandManager(), .onDisable()]
- "blackmarketitem": "BlackMarketItem" | kind=code-symbol | neighbors=[BlackMarketGUI.java, BlackMarketGUI, BlackMarketManager.java, BlackMarketManager]
- "bounty_bmcbountyplugin_bmcbountyplugin_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L33 | neighbors=[BmcBountyPlugin, .registerCommands(), .registerListeners(), .registerPlaceholderApi()]
- "broadcast_broadcastmanager_broadcastmanager_saveeventstofile": ".saveEventsToFile()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L64 | neighbors=[BroadcastManager, .broadcastEvent(), .clearEventCache(), .syncEvent()]
- "broadcast_broadcastmanager_broadcastmanager_startautobroadcast": ".startAutoBroadcast()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L166 | neighbors=[BroadcastManager, .BroadcastManager(), .reload(), .broadcastCachedEvent()]
- "bukkittask": "BukkitTask" | kind=code-symbol | neighbors=[KeyallManager, VisualManager.java, VisualManager, BukkitSchedulerImpl.java]
- "coinflipapi": "CoinFlipApi" | kind=code-symbol | neighbors=[BMCCoinFlip.java, BMCCoinFlip, CoinFlipPlugin.java, CoinFlipPlugin]
- "coinshop_coinshopmanager_coinshopmanager_executecommands": ".executeCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopManager.java:L170 | neighbors=[CoinShopManager, .grantPermission(), .replacePlaceholders(), .purchase()]
- "coinshop_coinshopmanager_coinshopmanager_purchase": ".purchase()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopManager.java:L72 | neighbors=[CoinShopManager, .executeCommands(), .getBalance(), .logTransaction()]
- "coinshop_coinshopmenu_coinshopmenu_isowned": ".isOwned()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMenu.java:L356 | neighbors=[CoinShopMenu, .onClick(), .open(), .openBedrockForm()]
- "coinshop_coinshopmenu_coinshopmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMenu.java:L302 | neighbors=[CoinShopMenu, .buildItem(), .isOwned(), .openBedrockForm()]
- "color_iridiumcolorapi": "IridiumColorAPI.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/IridiumColorAPI.java:L1 | neighbors=[ChatColor, IridiumColorAPI, Pattern, e77f6ba Permanent backup of BharatMC V5…]
- "command_coinflipcommand_coinflipcommand_handlecreate": ".handleCreate()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L128 | neighbors=[CoinFlipCommand, .handleChallenge(), .parseAmount(), .onCommand()]
- "command_commandmanager_commandmanager_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L37 | neighbors=[CommandManager, .registerCommand(), .reloadCustomCommands(), .reload()]
- "command_customcommandloader": "CustomCommandLoader.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommandLoader.java:L1 | neighbors=[BaseCommand, CustomCommandLoader, Player, e77f6ba Permanent backup of BharatMC V5…]
- "command_usercommandrouter": "UserCommandRouter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L1 | neighbors=[BharatLogin, UserCommandRouter, SimpleCommand, 85d4ed9 Add Data Import/Export feature]
- "commandjob": "CommandJob" | kind=code-symbol | neighbors=[ApiClient.java, OfflinePlayerJob, OrderInfo, RedisSyncManager.java]
- "commands_admincommand": "AdminCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L1 | neighbors=[BharatPVP, AdminCommand, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_afkcommand_afkcommand": "AFKCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKCommand.java:L10 | neighbors=[AFKCommand.java, BharatCore, .afk(), .AFKCommand()]
- "commands_bharatcorecommand": "BharatCoreCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L1 | neighbors=[BharatCore, BharatCoreCommand, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_bmccommand_bmccommand_createplaceholders": ".createPlaceholders()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L948 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins(), .notifyPlayerCoinChange()]
- "commands_bmcvelocitycommand_bmcvelocitycommand": "BMCVelocityCommand" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVelocityCommand.java:L16 | neighbors=[BMCVelocityCommand.java, BharatSyncVelocity, .BMCVelocityCommand(), .createCommand()]
- "commands_broadcastcommands_broadcastcommands_handletargeted": ".handleTargeted()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BroadcastCommands.java:L66 | neighbors=[BroadcastCommands, .getMessage(), .sendTargetedTitle(), .onCommand()]
- "commands_buildcommand": "BuildCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BuildCommand.java:L1 | neighbors=[BharatPVP, BuildCommand, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_buildcommand_buildcommand": "BuildCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BuildCommand.java:L9 | neighbors=[BuildCommand.java, BharatPVP, .BuildCommand(), .toggleBuild()]
- "commands_cosmeticscommand_cosmeticscommand": "CosmeticsCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/CosmeticsCommand.java:L7 | neighbors=[CosmeticsCommand.java, .cosmetics(), .killEffects(), .killMessages()]
- "commands_entitycommands_entitycommands": "EntityCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EntityCommands.java:L15 | neighbors=[EntityCommands.java, BharatCore, .EntityCommands(), .killAll()]
- "commands_filtercommand": "FilterCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FilterCommand.java:L1 | neighbors=[BharatCore, FilterCommand, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_kitsavecommand_kitsavecommand": "KitSaveCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/KitSaveCommand.java:L11 | neighbors=[KitSaveCommand.java, BharatPVP, .KitSaveCommand(), .saveKit()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-040.json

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
