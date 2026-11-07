# Node Description Batch 82 of 118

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

- "inventoryeditkititemsmanager": "InventoryEditKitItemsManager" | kind=code-symbol | neighbors=[InventoryEditManager]
- "inventoryeditpositionmanager": "InventoryEditPositionManager" | kind=code-symbol | neighbors=[InventoryEditManager]
- "inventoryeditrequirementsmanager": "InventoryEditRequirementsManager" | kind=code-symbol | neighbors=[InventoryEditManager]
- "item_kititem_kititem_getamount": ".getAmount()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L79 | neighbors=[KitItem]
- "item_kititem_kititem_getattributes": ".getAttributes()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L175 | neighbors=[KitItem]
- "item_kititem_kititem_getbannerdata": ".getBannerData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L207 | neighbors=[KitItem]
- "item_kititem_kititem_getbookdata": ".getBookData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L215 | neighbors=[KitItem]
- "item_kititem_kititem_getbookenchants": ".getBookEnchants()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L159 | neighbors=[KitItem]
- "item_kititem_kititem_getcandestroy": ".getCanDestroy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L183 | neighbors=[KitItem]
- "item_kititem_kititem_getcanplace": ".getCanPlace()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L191 | neighbors=[KitItem]
- "item_kititem_kititem_getcolor": ".getColor()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L135 | neighbors=[KitItem]
- "item_kititem_kititem_getcustommodelcomponentdata": ".getCustomModelComponentData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L231 | neighbors=[KitItem]
- "item_kititem_kititem_getcustommodeldata": ".getCustomModelData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L111 | neighbors=[KitItem]
- "item_kititem_kititem_getdurability": ".getDurability()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L103 | neighbors=[KitItem]
- "item_kititem_kititem_getenchants": ".getEnchants()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L119 | neighbors=[KitItem]
- "item_kititem_kititem_getfireworkdata": ".getFireworkData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L199 | neighbors=[KitItem]
- "item_kititem_kititem_getflags": ".getFlags()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L127 | neighbors=[KitItem]
- "item_kititem_kititem_getid": ".getId()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L71 | neighbors=[KitItem]
- "item_kititem_kititem_getmodel": ".getModel()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L254 | neighbors=[KitItem]
- "item_kititem_kititem_getname": ".getName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L87 | neighbors=[KitItem]
- "item_kititem_kititem_getnbt": ".getNbt()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L167 | neighbors=[KitItem]
- "item_kititem_kititem_getoriginalitem": ".getOriginalItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L63 | neighbors=[KitItem]
- "item_kititem_kititem_getpotiondata": ".getPotionData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L151 | neighbors=[KitItem]
- "item_kititem_kititem_getpreviewslot": ".getPreviewSlot()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L270 | neighbors=[KitItem]
- "item_kititem_kititem_getskulldata": ".getSkullData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L143 | neighbors=[KitItem]
- "item_kititem_kititem_gettooltipstyle": ".getTooltipStyle()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L246 | neighbors=[KitItem]
- "item_kititem_kititem_gettrimdata": ".getTrimData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L223 | neighbors=[KitItem]
- "item_kititem_kititem_ishidetooltip": ".isHideTooltip()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L238 | neighbors=[KitItem]
- "item_kititem_kititem_isoffhand": ".isOffhand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L262 | neighbors=[KitItem]
- "item_kititem_kititem_kititem": ".KitItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L49 | neighbors=[KitItem]
- "item_kititem_kititem_setcanplace": ".setCanPlace()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L195 | neighbors=[KitItem]
- "item_kititem_kititem_setid": ".setId()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L75 | neighbors=[KitItem]
- "item_kititem_kititem_setoriginalitem": ".setOriginalItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L67 | neighbors=[KitItem]
- "item_kititembannerdata_kititembannerdata_clone": ".clone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBannerData.java:L28 | neighbors=[KitItemBannerData]
- "item_kititembannerdata_kititembannerdata_getbasecolor": ".getBaseColor()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBannerData.java:L21 | neighbors=[KitItemBannerData]
- "item_kititembannerdata_kititembannerdata_getpatterns": ".getPatterns()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBannerData.java:L15 | neighbors=[KitItemBannerData]
- "item_kititembannerdata_kititembannerdata_kititembannerdata": ".KitItemBannerData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBannerData.java:L10 | neighbors=[KitItemBannerData]
- "item_kititembannerdata_kititembannerdata_setbasecolor": ".setBaseColor()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBannerData.java:L24 | neighbors=[KitItemBannerData]
- "item_kititembannerdata_kititembannerdata_setpatterns": ".setPatterns()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBannerData.java:L18 | neighbors=[KitItemBannerData]
- "item_kititembookdata_kititembookdata_clone": ".clone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L44 | neighbors=[KitItemBookData]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-081.json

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
