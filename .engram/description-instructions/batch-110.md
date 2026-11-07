# Node Description Batch 111 of 118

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

- "utils_inventoryitem_inventoryitem_inventoryitem": ".InventoryItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L22 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_lore": ".lore()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L45 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_name": ".name()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L40 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_ready": ".ready()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L69 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_setskull": ".setSkull()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L61 | neighbors=[InventoryItem]
- "utils_inventoryutils_inventoryutils_gettopinventory": ".getTopInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryUtils.java:L21 | neighbors=[InventoryUtils]
- "utils_itemutils_itemutils_createitemfromid": ".createItemFromID()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L46 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_getarmortrimdata": ".getArmorTrimData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L700 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_getbookdata": ".getBookData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L634 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_getfireworkdata": ".getFireworkData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L409 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_getnbt": ".getNBT()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L79 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_getpotiondata": ".getPotionData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L225 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_getskulldata": ".getSkullData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L87 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_gettagstringitem": ".getTagStringItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L68 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_removetagitem": ".removeTagItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L75 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_setarmortrimdata": ".setArmorTrimData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L723 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_setbookdata": ".setBookData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L667 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_setnbt": ".setNBT()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L83 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_setpotiondata": ".setPotionData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L275 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_setskulldata": ".setSkullData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L160 | neighbors=[ItemUtils]
- "utils_itemutils_itemutils_settagstringitem": ".setTagStringItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L64 | neighbors=[ItemUtils]
- "utils_jsonmessage_jsonmessage_hover": ".hover()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/JSONMessage.java:L26 | neighbors=[JSONMessage]
- "utils_jsonmessage_jsonmessage_jsonmessage": ".JSONMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/JSONMessage.java:L20 | neighbors=[JSONMessage]
- "utils_jsonmessage_jsonmessage_send": ".send()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/JSONMessage.java:L50 | neighbors=[JSONMessage]
- "utils_jsonmessage_jsonmessage_setexecutecommand": ".setExecuteCommand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/JSONMessage.java:L45 | neighbors=[JSONMessage]
- "utils_jsonmessage_jsonmessage_setsuggestcommand": ".setSuggestCommand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/JSONMessage.java:L40 | neighbors=[JSONMessage]
- "utils_minimessageutils_minimessageutils_actionbar": ".actionbar()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L41 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_createinventory": ".createInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L49 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_message": ".message()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L45 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_messageprefix": ".messagePrefix()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L26 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_setcommonitemlore": ".setCommonItemLore()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L57 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_setcommonitemlorelegacy": ".setCommonItemLoreLegacy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L67 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_setcommonitemname": ".setCommonItemName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L53 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_setcommonitemnamelegacy": ".setCommonItemNameLegacy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L63 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_setitemlore": ".setItemLore()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L77 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_setitemname": ".setItemName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L73 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_setrequirementsmessage": ".setRequirementsMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L86 | neighbors=[MiniMessageUtils]
- "utils_minimessageutils_minimessageutils_title": ".title()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L34 | neighbors=[MiniMessageUtils]
- "utils_otherutils_otherutils_addrangetolist": ".addRangeToList()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L97 | neighbors=[OtherUtils]
- "utils_otherutils_otherutils_getfireworkcolorfromname": ".getFireworkColorFromName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L74 | neighbors=[OtherUtils]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-110.json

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
