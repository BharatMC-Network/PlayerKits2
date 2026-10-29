# Node Description Batch 123 of 206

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

- "cache_placeholdercache_placeholdercache_clearplayer": ".clearPlayer()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L65 | neighbors=[PlaceholderCache]
- "cache_placeholdercache_placeholdercache_placeholdercache": ".PlaceholderCache()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L17 | neighbors=[PlaceholderCache]
- "cache_placeholdercache_placeholdercache_size": ".size()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L81 | neighbors=[PlaceholderCache]
- "cacheentry": "CacheEntry" | kind=code-symbol | neighbors=[PlaceholderCache]
- "camerapath": "CameraPath" | kind=code-symbol | neighbors=[ArenaTemplate]
- "chatcolormanager": "ChatColorManager" | kind=code-symbol | neighbors=[BharatCore]
- "clickaction": "ClickAction" | kind=code-symbol | neighbors=[InventoryItem]
- "coinflip_coinflipplugin_coinflipplugin_getapi": ".getApi()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L134 | neighbors=[CoinFlipPlugin]
- "coinflip_coinflipplugin_coinflipplugin_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L119 | neighbors=[CoinFlipPlugin]
- "coinflip_coinflipplugin_coinflipplugin_reloadcoinflip": ".reloadCoinFlip()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L126 | neighbors=[CoinFlipPlugin]
- "coinshop_chatpromptmanager_chatpromptmanager_chatpromptmanager": ".ChatPromptManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/ChatPromptManager.java:L27 | neighbors=[ChatPromptManager]
- "coinshop_chatpromptmanager_chatpromptmanager_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/ChatPromptManager.java:L116 | neighbors=[ChatPromptManager]
- "coinshop_chatpromptmanager_chatpromptmanager_startloreedit": ".startLoreEdit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/ChatPromptManager.java:L31 | neighbors=[ChatPromptManager]
- "coinshop_chatpromptmanager_chatpromptmanager_startpriceedit": ".startPriceEdit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/ChatPromptManager.java:L41 | neighbors=[ChatPromptManager]
- "coinshop_coinshopcategory": "CoinShopCategory.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCategory.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…]
- "coinshop_coinshopcommand_coinshopcommand_coinshopcommand": ".CoinShopCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L33 | neighbors=[CoinShopCommand]
- "coinshop_coinshopcommand_coinshopcommand_oncoinshop": ".onCoinShop()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L37 | neighbors=[CoinShopCommand]
- "coinshop_coinshopcommand_coinshopcommand_onedit": ".onEdit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L47 | neighbors=[CoinShopCommand]
- "coinshop_coinshopcommand_coinshopcommand_onitemeditlore": ".onItemEditLore()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L186 | neighbors=[CoinShopCommand]
- "coinshop_coinshopcommand_coinshopcommand_onitemlistcmds": ".onItemListCmds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L325 | neighbors=[CoinShopCommand]
- "coinshop_coinshopeditorcategorymenu_coinshopeditorcategorymenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorCategoryMenu.java:L120 | neighbors=[CoinShopEditorCategoryMenu]
- "coinshop_coinshopeditorcategorymenu_coinshopeditorcategorymenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorCategoryMenu.java:L123 | neighbors=[CoinShopEditorCategoryMenu]
- "coinshop_coinshopeditorcategorymenu_coinshopeditorcategorymenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorCategoryMenu.java:L73 | neighbors=[CoinShopEditorCategoryMenu]
- "coinshop_coinshopeditoritemmenu_coinshopeditoritemmenu_coinshopeditoritemmenu": ".CoinShopEditorItemMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorItemMenu.java:L30 | neighbors=[CoinShopEditorItemMenu]
- "coinshop_coinshopeditoritemmenu_coinshopeditoritemmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorItemMenu.java:L61 | neighbors=[CoinShopEditorItemMenu]
- "coinshop_coinshopeditoritemmenu_coinshopeditoritemmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorItemMenu.java:L64 | neighbors=[CoinShopEditorItemMenu]
- "coinshop_coinshopeditoritemmenu_coinshopeditoritemmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorItemMenu.java:L36 | neighbors=[CoinShopEditorItemMenu]
- "coinshop_coinshopeditormainmenu_coinshopeditormainmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorMainMenu.java:L73 | neighbors=[CoinShopEditorMainMenu]
- "coinshop_coinshopeditormainmenu_coinshopeditormainmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorMainMenu.java:L76 | neighbors=[CoinShopEditorMainMenu]
- "coinshop_coinshopeditormainmenu_coinshopeditormainmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorMainMenu.java:L53 | neighbors=[CoinShopEditorMainMenu]
- "coinshop_coinshopmainmenu_coinshopmainmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMainMenu.java:L119 | neighbors=[CoinShopMainMenu]
- "coinshop_coinshopmainmenu_coinshopmainmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMainMenu.java:L122 | neighbors=[CoinShopMainMenu]
- "coinshop_coinshopmanager_coinshopmanager_coinshopmanager": ".CoinShopManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopManager.java:L41 | neighbors=[CoinShopManager]
- "coinshop_coinshopmenu_coinshopmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMenu.java:L432 | neighbors=[CoinShopMenu]
- "coinshop_coinshopmessagelistener_coinshopmessagelistener_coinshopmessagelistener": ".CoinShopMessageListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMessageListener.java:L34 | neighbors=[CoinShopMessageListener]
- "coinshop_coinshopmessagelistener_coinshopmessagelistener_onpluginmessagereceived": ".onPluginMessageReceived()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMessageListener.java:L54 | neighbors=[CoinShopMessageListener]
- "coinshop_coinshopmessagelistener_coinshopmessagelistener_registerpending": ".registerPending()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMessageListener.java:L48 | neighbors=[CoinShopMessageListener]
- "coinshopmanager": "CoinShopManager" | kind=code-symbol | neighbors=[BharatCore]
- "coinshopmessagelistener": "CoinShopMessageListener" | kind=code-symbol | neighbors=[BharatCore]
- "color_iridiumcolorapi_iridiumcolorapi_process": ".process()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/IridiumColorAPI.java:L64 | neighbors=[IridiumColorAPI]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-122.json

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
