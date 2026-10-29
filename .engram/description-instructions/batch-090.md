# Node Description Batch 91 of 206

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

- "inventory_inventorymanager_inventorymanager_loadcustommenus": ".loadCustomMenus()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryManager.java:L34 | neighbors=[InventoryManager, .onEnable()]
- "inventory_inventorymanager_inventorymanager_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryManager.java:L24 | neighbors=[InventoryManager, .loadCustomMenus()]
- "inventory_kitinventory": "KitInventory.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitInventory]
- "inventory_kitinventory_kitinventory_addkititemonfirstemptyslot": ".addKitItemOnFirstEmptySlot()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L52 | neighbors=[KitInventory, .getSlots()]
- "inventory_kitinventory_kitinventory_getslots": ".getSlots()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L28 | neighbors=[KitInventory, .addKitItemOnFirstEmptySlot()]
- "inventorybuilder": "InventoryBuilder" | kind=code-symbol | neighbors=[CustomGUI.java, CustomGUI]
- "inventoryeditactionsmanager": "InventoryEditActionsManager" | kind=code-symbol | neighbors=[InventoryEditActionsEditManager, InventoryEditManager]
- "inventoryrequirementsmanager": "InventoryRequirementsManager" | kind=code-symbol | neighbors=[InventoryManager, MiniMessageUtils.java]
- "inventorysnapshot": "InventorySnapshot" | kind=code-symbol | neighbors=[CombatManager, ViewInvCommand.java]
- "inventoryupdatetaskmanager": "InventoryUpdateTaskManager" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2]
- "item_kititem_kititem_getlore": ".getLore()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L95 | neighbors=[KitItem, .removeOffHandFromEditInventory()]
- "item_kititem_kititem_setamount": ".setAmount()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L83 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setattributes": ".setAttributes()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L179 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setbannerdata": ".setBannerData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L211 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setbookdata": ".setBookData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L219 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setbookenchants": ".setBookEnchants()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L163 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setcandestroy": ".setCanDestroy()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L187 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setcolor": ".setColor()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L139 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setcustommodelcomponentdata": ".setCustomModelComponentData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L235 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setcustommodeldata": ".setCustomModelData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L115 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setdurability": ".setDurability()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L107 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setenchants": ".setEnchants()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L123 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setfireworkdata": ".setFireworkData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L203 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setflags": ".setFlags()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L131 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_sethidetooltip": ".setHideTooltip()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L242 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setmodel": ".setModel()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L258 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setname": ".setName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L91 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setnbt": ".setNbt()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L171 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setoffhand": ".setOffhand()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L266 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setpotiondata": ".setPotionData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L155 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setpreviewslot": ".setPreviewSlot()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L274 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_setskulldata": ".setSkullData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L147 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_settooltipstyle": ".setTooltipStyle()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L250 | neighbors=[KitItem, .clone()]
- "item_kititem_kititem_settrimdata": ".setTrimData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L227 | neighbors=[KitItem, .clone()]
- "item_kititembannerdata": "KitItemBannerData.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBannerData.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitItemBannerData]
- "item_kititembookdata": "KitItemBookData.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitItemBookData]
- "item_kititemcustommodelcomponentdata": "KitItemCustomModelComponentData.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitItemCustomModelComponentData]
- "item_kititemfireworkdata": "KitItemFireworkData.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitItemFireworkData]
- "item_kititempotiondata": "KitItemPotionData.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitItemPotionData]
- "item_kititemskulldata": "KitItemSkullData.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitItemSkullData]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-090.json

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
