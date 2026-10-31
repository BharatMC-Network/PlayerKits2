# Node Description Batch 78 of 115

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

- "internal_playerkitsmessageresult_playerkitsmessageresult_error": ".error()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L34 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L14 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_iserror": ".isError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L22 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_isproceedtobuy": ".isProceedToBuy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L38 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_playerkitsmessageresult": ".PlayerKitsMessageResult()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L9 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_seterror": ".setError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L26 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_setmessage": ".setMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L18 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_setproceedtobuy": ".setProceedToBuy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L42 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_success": ".success()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L30 | neighbors=[PlayerKitsMessageResult]
- "internal_simplecallback_simplecallback_ondone": ".onDone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/SimpleCallback.java:L5 | neighbors=[SimpleCallback]
- "internal_updatecheckerresult_updatecheckerresult_error": ".error()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L25 | neighbors=[UpdateCheckerResult]
- "internal_updatecheckerresult_updatecheckerresult_getlatestversion": ".getLatestVersion()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L13 | neighbors=[UpdateCheckerResult]
- "internal_updatecheckerresult_updatecheckerresult_iserror": ".isError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L17 | neighbors=[UpdateCheckerResult]
- "internal_updatecheckerresult_updatecheckerresult_noerrors": ".noErrors()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L21 | neighbors=[UpdateCheckerResult]
- "internal_updatecheckerresult_updatecheckerresult_updatecheckerresult": ".UpdateCheckerResult()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L8 | neighbors=[UpdateCheckerResult]
- "inventory_inventoryplayer_inventoryplayer_getinventoryname": ".getInventoryName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L27 | neighbors=[InventoryPlayer]
- "inventory_inventoryplayer_inventoryplayer_getkitname": ".getKitName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L43 | neighbors=[InventoryPlayer]
- "inventory_inventoryplayer_inventoryplayer_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L19 | neighbors=[InventoryPlayer]
- "inventory_inventoryplayer_inventoryplayer_getpreviousinventoryname": ".getPreviousInventoryName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L35 | neighbors=[InventoryPlayer]
- "inventory_inventoryplayer_inventoryplayer_inventoryplayer": ".InventoryPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L14 | neighbors=[InventoryPlayer]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-077.json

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
