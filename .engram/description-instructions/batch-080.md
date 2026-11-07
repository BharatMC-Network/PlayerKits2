# Node Description Batch 81 of 118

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

- "inventory_inventoryplayer_inventoryplayer_restoresavedinventorycontents": ".restoreSavedInventoryContents()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L51 | neighbors=[InventoryPlayer]
- "inventory_inventoryplayer_inventoryplayer_saveinventorycontents": ".saveInventoryContents()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L59 | neighbors=[InventoryPlayer]
- "inventory_inventoryplayer_inventoryplayer_setinventoryname": ".setInventoryName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L31 | neighbors=[InventoryPlayer]
- "inventory_inventoryplayer_inventoryplayer_setkitname": ".setKitName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L47 | neighbors=[InventoryPlayer]
- "inventory_inventoryplayer_inventoryplayer_setplayer": ".setPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L23 | neighbors=[InventoryPlayer]
- "inventory_inventoryplayer_inventoryplayer_setpreviousinventoryname": ".setPreviousInventoryName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L39 | neighbors=[InventoryPlayer]
- "inventory_itemkitinventory_itemkitinventory_getclickactions": ".getClickActions()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L79 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_getitem": ".getItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L47 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_getopeninventory": ".getOpenInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L55 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_getslots": ".getSlots()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L39 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_getslotsstring": ".getSlotsString()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L71 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_gettype": ".getType()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L63 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_itemkitinventory": ".ItemKitInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L16 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_setclickactions": ".setClickActions()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L83 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_setitem": ".setItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L51 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_setopeninventory": ".setOpenInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L59 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_setslots": ".setSlots()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L43 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_setslotsstring": ".setSlotsString()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L75 | neighbors=[ItemKitInventory]
- "inventory_itemkitinventory_itemkitinventory_settype": ".setType()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L67 | neighbors=[ItemKitInventory]
- "inventory_kitinventory_kitinventory_addkititemonslot": ".addKitItemOnSlot()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L69 | neighbors=[KitInventory]
- "inventory_kitinventory_kitinventory_getitems": ".getItems()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L44 | neighbors=[KitInventory]
- "inventory_kitinventory_kitinventory_getname": ".getName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L20 | neighbors=[KitInventory]
- "inventory_kitinventory_kitinventory_gettitle": ".getTitle()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L36 | neighbors=[KitInventory]
- "inventory_kitinventory_kitinventory_kitinventory": ".KitInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L13 | neighbors=[KitInventory]
- "inventory_kitinventory_kitinventory_setitems": ".setItems()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L48 | neighbors=[KitInventory]
- "inventory_kitinventory_kitinventory_setname": ".setName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L24 | neighbors=[KitInventory]
- "inventory_kitinventory_kitinventory_setslots": ".setSlots()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L32 | neighbors=[KitInventory]
- "inventory_kitinventory_kitinventory_settitle": ".setTitle()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L40 | neighbors=[KitInventory]
- "inventoryconfigmanager": "InventoryConfigManager" | kind=code-symbol | neighbors=[ConfigsManager]
- "inventoryeditactionseditmanager": "InventoryEditActionsEditManager" | kind=code-symbol | neighbors=[InventoryEditActionsManager]
- "inventoryeditdisplaymanager": "InventoryEditDisplayManager" | kind=code-symbol | neighbors=[InventoryEditManager]
- "inventoryeditkititemsmanager": "InventoryEditKitItemsManager" | kind=code-symbol | neighbors=[InventoryEditManager]
- "inventoryeditpositionmanager": "InventoryEditPositionManager" | kind=code-symbol | neighbors=[InventoryEditManager]
- "inventoryeditrequirementsmanager": "InventoryEditRequirementsManager" | kind=code-symbol | neighbors=[InventoryEditManager]
- "item_kititem_kititem_getamount": ".getAmount()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L79 | neighbors=[KitItem]
- "item_kititem_kititem_getattributes": ".getAttributes()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L175 | neighbors=[KitItem]
- "item_kititem_kititem_getbannerdata": ".getBannerData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L207 | neighbors=[KitItem]
- "item_kititem_kititem_getbookdata": ".getBookData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L215 | neighbors=[KitItem]
- "item_kititem_kititem_getbookenchants": ".getBookEnchants()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L159 | neighbors=[KitItem]
- "item_kititem_kititem_getcandestroy": ".getCanDestroy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L183 | neighbors=[KitItem]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-080.json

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
