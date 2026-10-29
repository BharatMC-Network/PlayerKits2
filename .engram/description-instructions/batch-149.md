# Node Description Batch 150 of 206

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

- "internal_playerkitsmessageresult_playerkitsmessageresult_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L14 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_iserror": ".isError()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L22 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_isproceedtobuy": ".isProceedToBuy()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L38 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_playerkitsmessageresult": ".PlayerKitsMessageResult()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L9 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_seterror": ".setError()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L26 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_setmessage": ".setMessage()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L18 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_setproceedtobuy": ".setProceedToBuy()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L42 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_success": ".success()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L30 | neighbors=[PlayerKitsMessageResult]
- "internal_simplecallback_simplecallback_ondone": ".onDone()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/SimpleCallback.java:L5 | neighbors=[SimpleCallback]
- "internal_updatecheckerresult_updatecheckerresult_error": ".error()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L25 | neighbors=[UpdateCheckerResult]
- "internal_updatecheckerresult_updatecheckerresult_getlatestversion": ".getLatestVersion()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L13 | neighbors=[UpdateCheckerResult]
- "internal_updatecheckerresult_updatecheckerresult_iserror": ".isError()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L17 | neighbors=[UpdateCheckerResult]
- "internal_updatecheckerresult_updatecheckerresult_noerrors": ".noErrors()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L21 | neighbors=[UpdateCheckerResult]
- "internal_updatecheckerresult_updatecheckerresult_updatecheckerresult": ".UpdateCheckerResult()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L8 | neighbors=[UpdateCheckerResult]
- "inventories_customgui_customgui_customgui": ".CustomGUI()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/inventories/CustomGUI.java:L17 | neighbors=[CustomGUI]
- "inventories_customgui_customgui_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/inventories/CustomGUI.java:L68 | neighbors=[CustomGUI]
- "inventories_customgui_customgui_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/inventories/CustomGUI.java:L22 | neighbors=[CustomGUI]
- "inventory_abstractinventory_abstractinventory_abstractinventory": ".AbstractInventory()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L37 | neighbors=[AbstractInventory]
- "inventory_abstractinventory_abstractinventory_disable": ".disable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L198 | neighbors=[AbstractInventory]
- "inventory_abstractinventory_abstractinventory_getopeninventories": ".getOpenInventories()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L184 | neighbors=[AbstractInventory]
- "inventory_abstractinventory_abstractinventory_getplugin": ".getPlugin()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L89 | neighbors=[AbstractInventory]
- "inventory_abstractinventory_abstractinventory_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L85 | neighbors=[AbstractInventory]
- "inventory_abstractinventory_abstractinventory_oninventoryclose": ".onInventoryClose()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L188 | neighbors=[AbstractInventory]
- "inventory_abstractinventory_abstractinventory_setinventoryrefresh": ".setInventoryRefresh()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L51 | neighbors=[AbstractInventory]
- "inventory_clickaction_clickaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/ClickAction.java:L6 | neighbors=[ClickAction]
- "inventory_inventorybuilder_inventorybuilder_geticon": ".getIcon()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryBuilder.java:L36 | neighbors=[InventoryBuilder]
- "inventory_inventorybuilder_inventorybuilder_geticons": ".getIcons()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryBuilder.java:L40 | neighbors=[InventoryBuilder]
- "inventory_inventorybuilder_inventorybuilder_getsize": ".getSize()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryBuilder.java:L23 | neighbors=[InventoryBuilder]
- "inventory_inventorybuilder_inventorybuilder_gettitle": ".getTitle()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryBuilder.java:L27 | neighbors=[InventoryBuilder]
- "inventory_inventorybuilder_inventorybuilder_inventorybuilder": ".InventoryBuilder()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryBuilder.java:L17 | neighbors=[InventoryBuilder]
- "inventory_inventoryitem_inventoryitem_addclickaction": ".addClickAction()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryItem.java:L18 | neighbors=[InventoryItem]
- "inventory_inventoryitem_inventoryitem_getclickactions": ".getClickActions()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryItem.java:L23 | neighbors=[InventoryItem]
- "inventory_inventoryitem_inventoryitem_getitemstack": ".getItemStack()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryItem.java:L27 | neighbors=[InventoryItem]
- "inventory_inventoryitem_inventoryitem_inventoryitem": ".InventoryItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryItem.java:L13 | neighbors=[InventoryItem]
- "inventory_inventorylistener_inventorylistener_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryListener.java:L14 | neighbors=[InventoryListener]
- "inventory_inventorylistener_inventorylistener_oninventorydrag": ".onInventoryDrag()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryListener.java:L46 | neighbors=[InventoryListener]
- "inventory_inventorymanager_inventorymanager_addinventory": ".addInventory()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryManager.java:L80 | neighbors=[InventoryManager]
- "inventory_inventorymanager_inventorymanager_getinventories": ".getInventories()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryManager.java:L84 | neighbors=[InventoryManager]
- "inventory_inventorymanager_inventorymanager_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryManager.java:L88 | neighbors=[InventoryManager]
- "inventory_inventorymanager_inventorymanager_inventorymanager": ".InventoryManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryManager.java:L20 | neighbors=[InventoryManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-149.json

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
