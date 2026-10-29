# Node Description Batch 53 of 206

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

- "cache_placeholdercache_cacheentry": "CacheEntry" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L100 | neighbors=[PlaceholderCache.java, .CacheEntry(), .isExpired()]
- "cache_placeholdercache_cacheentry_isexpired": ".isExpired()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L109 | neighbors=[CacheEntry, .cleanup(), .get()]
- "cache_placeholdercache_placeholdercache_generatekey": ".generateKey()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L92 | neighbors=[PlaceholderCache, .get(), .put()]
- "cache_placeholdercache_placeholdercache_get": ".get()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L32 | neighbors=[PlaceholderCache, .isExpired(), .generateKey()]
- "cachemanager": "CacheManager" | kind=code-symbol | neighbors=[BharatCore, BharatRTP.java, BharatRTP]
- "coinshop_coinshopmanager_coinshopmanager_grantpermission": ".grantPermission()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopManager.java:L219 | neighbors=[CoinShopManager, .executeCommands(), .dispatchLpCli()]
- "coinshop_coinshopmenu_coinshopmenu_loadchatcolors": ".loadChatColors()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMenu.java:L186 | neighbors=[CoinShopMenu, .readColorSection(), .loadItemsForCategory()]
- "coinshop_coinshopmenu_coinshopmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMenu.java:L487 | neighbors=[CoinShopMenu, .open(), .isOwned()]
- "coinshopcategory": "CoinShopCategory" | kind=code-symbol | neighbors=[CoinShopEditorMainMenu, CoinShopMainMenu, CoinShopMenu]
- "color_iridiumcolorapi_iridiumcolorapi_color": ".color()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/IridiumColorAPI.java:L90 | neighbors=[IridiumColorAPI, .createGradient(), .getClosestColor()]
- "color_iridiumcolorapi_iridiumcolorapi_creategradient": ".createGradient()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/IridiumColorAPI.java:L195 | neighbors=[IridiumColorAPI, .color(), .getClosestColor()]
- "color_iridiumcolorapi_iridiumcolorapi_createrainbow": ".createRainbow()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/IridiumColorAPI.java:L172 | neighbors=[IridiumColorAPI, .getClosestColor(), .rainbow()]
- "command_authcommand_authcommand_handle2faoff": ".handle2FAOff()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L469 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handlealts": ".handleAlts()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L635 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleforceaccounttype": ".handleForceAccountType()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L511 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleforceblacklist": ".handleForceBlacklist()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1042 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleforcechangepassword": ".handleForceChangePassword()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L482 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleforcelogin": ".handleForceLogin()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L387 | neighbors=[AuthCommand, .execute(), .releaseAndRedirect()]
- "command_authcommand_authcommand_handleforcepurge": ".handleForcePurge()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L673 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleforceregister": ".handleForceRegister()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L439 | neighbors=[AuthCommand, .execute(), .releaseAndRedirect()]
- "command_authcommand_authcommand_handleforceunblacklist": ".handleForceUnblacklist()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1070 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleunregister": ".handleUnregister()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L402 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_releaseandredirect": ".releaseAndRedirect()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1018 | neighbors=[AuthCommand, .handleForceLogin(), .handleForceRegister()]
- "command_bountycommand_bountycommand_inspect": ".inspect()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L173 | neighbors=[BountyCommand, .stats(), .onCommand()]
- "command_bountycommand_bountycommand_search": ".search()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L158 | neighbors=[BountyCommand, .onCommand(), .use()]
- "command_bountycommand_bountycommand_stats": ".stats()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L112 | neighbors=[BountyCommand, .inspect(), .onCommand()]
- "command_bountycommand_bountycommand_track": ".track()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L139 | neighbors=[BountyCommand, .onCommand(), .use()]
- "command_coinflipcommand_coinflipcommand_handlechallenge": ".handleChallenge()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/command/CoinFlipCommand.java:L145 | neighbors=[CoinFlipCommand, .handleCreate(), .onCommand()]
- "command_coinflipcommand_coinflipcommand_parseamount": ".parseAmount()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L187 | neighbors=[CoinFlipCommand, .handleCreate(), .onCommand()]
- "commandmanager": "CommandManager" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, DeluxeHubPlugin, DeluxeHubCommand.java]
- "commands_battlekitcommand_battlekitcommand_createkit": ".createKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L42 | neighbors=[BattleKitCommand, .createUnbreakable(), .triggerSync()]
- "commands_bharatcorecommand_bharatcorecommand_saveblockedwords": ".saveBlockedWords()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L104 | neighbors=[BharatCoreCommand, .filterAdd(), .filterRemove()]
- "commands_bmccommand_bmccommand_checkandregisteroperation": ".checkAndRegisterOperation()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L919 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins()]
- "commands_bmccommand_bmccommand_handlelinkcommand": ".handleLinkCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L764 | neighbors=[BMCCommand, .generateLinkingCode(), .onCommand()]
- "commands_bmccommand_bmccommand_handlepaycommand": ".handlePayCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L510 | neighbors=[BMCCommand, .updatePlayerDataAndTab(), .onCommand()]
- "commands_bmccommand_bmccommand_hasadminaccess": ".hasAdminAccess()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L39 | neighbors=[BMCCommand, .onCommand(), .onTabComplete()]
- "commands_bmccommand_bmccommand_releasependingoperation": ".releasePendingOperation()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L940 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins()]
- "commands_bmccommand_bmccommand_senderrormessage": ".sendErrorMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L979 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins()]
- "commands_bmcvelocitycommand": "BMCVelocityCommand.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVelocityCommand.java:L1 | neighbors=[BharatSyncVelocity, BMCVelocityCommand, e77f6ba Permanent backup of BharatMC V5…]
- "commands_broadcastcommands_broadcastcommands_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BroadcastCommands.java:L127 | neighbors=[BroadcastCommands, .handleGlobal(), .handleTargeted()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-052.json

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
