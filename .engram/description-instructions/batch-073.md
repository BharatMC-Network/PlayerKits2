# Node Description Batch 74 of 206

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

- "cache_placeholdercache_placeholdercache_cleanup": ".cleanup()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L88 | neighbors=[PlaceholderCache, .isExpired()]
- "cache_placeholdercache_placeholdercache_put": ".put()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L55 | neighbors=[PlaceholderCache, .generateKey()]
- "cacheddata": "CachedData" | kind=code-symbol | neighbors=[ComprehensivePlaceholderExpansion, PlaceholderManager]
- "channelidentifier": "ChannelIdentifier" | kind=code-symbol | neighbors=[BharatSyncVelocity.java, BharatSyncVelocity]
- "channelinboundhandleradapter": "ChannelInboundHandlerAdapter" | kind=code-symbol | neighbors=[EmbeddedAuthSession.java, EmbeddedAuthSession]
- "channelinitializer": "ChannelInitializer" | kind=code-symbol | neighbors=[EmbeddedAuthChannelInitializer.java, EmbeddedAuthChannelInitializer]
- "coinflip_coinflipplugin_coinflipplugin_getscheduler": ".getScheduler()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L138 | neighbors=[CoinFlipPlugin, .onEnable()]
- "coinflip_coinflipplugin_coinflipplugin_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L25 | neighbors=[CoinFlipPlugin, .getScheduler()]
- "coinflipstatus": "CoinFlipStatus" | kind=code-symbol | neighbors=[CoinFlip, CoinFlipManager.java]
- "coinshop_chatpromptmanager_chatpromptmanager_onchat": ".onChat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/ChatPromptManager.java:L50 | neighbors=[ChatPromptManager, .saveConfig()]
- "coinshop_chatpromptmanager_chatpromptmanager_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/ChatPromptManager.java:L121 | neighbors=[ChatPromptManager, .onChat()]
- "coinshop_coinshopcommand_coinshopcommand_onadditem": ".onAddItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L54 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_oncategorycreate": ".onCategoryCreate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L86 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_oncategorydelete": ".onCategoryDelete()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L199 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_oncategoryseticon": ".onCategorySetIcon()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L109 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_oncategorysetname": ".onCategorySetName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L214 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_oncategorysetslot": ".onCategorySetSlot()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L131 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_oncategorysettitle": ".onCategorySetTitle()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L230 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_onitemaddcmd": ".onItemAddCmd()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L292 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_onitemclearcmds": ".onItemClearCmds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L310 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_onitemdelete": ".onItemDelete()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L246 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_onitemseticon": ".onItemSetIcon()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L163 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_onitemsetname": ".onItemSetName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L261 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_onitemsetpermission": ".onItemSetPermission()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L277 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopcommand_coinshopcommand_onitemsetprice": ".onItemSetPrice()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L147 | neighbors=[CoinShopCommand, .saveConfig()]
- "coinshop_coinshopeditorcategorymenu_coinshopeditorcategorymenu_coinshopeditorcategorymenu": ".CoinShopEditorCategoryMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorCategoryMenu.java:L42 | neighbors=[CoinShopEditorCategoryMenu, .loadItems()]
- "coinshop_coinshopeditorcategorymenu_coinshopeditorcategorymenu_loaditems": ".loadItems()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorCategoryMenu.java:L50 | neighbors=[CoinShopEditorCategoryMenu, .CoinShopEditorCategoryMenu()]
- "coinshop_coinshopeditormainmenu_coinshopeditormainmenu_coinshopeditormainmenu": ".CoinShopEditorMainMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorMainMenu.java:L30 | neighbors=[CoinShopEditorMainMenu, .loadCategories()]
- "coinshop_coinshopeditormainmenu_coinshopeditormainmenu_loadcategories": ".loadCategories()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorMainMenu.java:L37 | neighbors=[CoinShopEditorMainMenu, .CoinShopEditorMainMenu()]
- "coinshop_coinshopitem": "CoinShopItem.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopItem.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "coinshop_coinshopmainmenu_coinshopmainmenu_coinshopmainmenu": ".CoinShopMainMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMainMenu.java:L35 | neighbors=[CoinShopMainMenu, .loadCategories()]
- "coinshop_coinshopmainmenu_coinshopmainmenu_loadcategories": ".loadCategories()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMainMenu.java:L42 | neighbors=[CoinShopMainMenu, .CoinShopMainMenu()]
- "coinshop_coinshopmainmenu_coinshopmainmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMainMenu.java:L61 | neighbors=[CoinShopMainMenu, .openBedrockForm()]
- "coinshop_coinshopmainmenu_coinshopmainmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMainMenu.java:L152 | neighbors=[CoinShopMainMenu, .open()]
- "coinshop_coinshopmanager_coinshopmanager_dispatchlpcli": ".dispatchLpCli()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopManager.java:L268 | neighbors=[CoinShopManager, .grantPermission()]
- "coinshop_coinshopmanager_coinshopmanager_getbalance": ".getBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopManager.java:L50 | neighbors=[CoinShopManager, .purchase()]
- "coinshop_coinshopmanager_coinshopmanager_logtransaction": ".logTransaction()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopManager.java:L277 | neighbors=[CoinShopManager, .purchase()]
- "coinshop_coinshopmanager_coinshopmanager_replaceplaceholders": ".replacePlaceholders()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopManager.java:L202 | neighbors=[CoinShopManager, .executeCommands()]
- "coinshop_coinshopmenu_coinshopmenu_builditem": ".buildItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMenu.java:L382 | neighbors=[CoinShopMenu, .open()]
- "coinshop_coinshopmenu_coinshopmenu_coinshopmenu": ".CoinShopMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMenu.java:L64 | neighbors=[CoinShopMenu, .loadItemsForCategory()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-073.json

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
