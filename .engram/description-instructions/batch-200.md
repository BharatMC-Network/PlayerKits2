# Node Description Batch 201 of 206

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

- "utils_bharatrtpextension_bharatrtpextension_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/BharatRTPExtension.java:L28 | neighbors=[BharatRTPExtension]
- "utils_bharatrtpextension_bharatrtpextension_onplaceholderrequest": ".onPlaceholderRequest()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/BharatRTPExtension.java:L44 | neighbors=[BharatRTPExtension]
- "utils_bharatrtpextension_bharatrtpextension_persist": ".persist()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/BharatRTPExtension.java:L34 | neighbors=[BharatRTPExtension]
- "utils_cc_cc_getsound": ".getSound()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L189 | neighbors=[CC]
- "utils_cc_cc_parse": ".parse()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L27 | neighbors=[CC]
- "utils_cc_cc_parselegacy": ".parseLegacy()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L32 | neighbors=[CC]
- "utils_cc_cc_parsemm": ".parseMM()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L115 | neighbors=[CC]
- "utils_cc_cc_setthememanager": ".setThemeManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L17 | neighbors=[CC]
- "utils_cc_cc_stripall": ".stripAll()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L171 | neighbors=[CC]
- "utils_colorutil_colorutil_color": ".color()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/ColorUtil.java:L12 | neighbors=[ColorUtil]
- "utils_commandutil_commandutil_dispatchconsole": ".dispatchConsole()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CommandUtil.java:L17 | neighbors=[CommandUtil]
- "utils_commandutil_commandutil_dispatchplayer": ".dispatchPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CommandUtil.java:L32 | neighbors=[CommandUtil]
- "utils_dialogmanager_buttondata_buttondata": ".ButtonData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L36 | neighbors=[ButtonData]
- "utils_dialogmanager_dialogmanager_dialogmanager": ".DialogManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L49 | neighbors=[DialogManager]
- "utils_dialogmanager_dialogmanager_onchatinput": ".onChatInput()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L114 | neighbors=[DialogManager]
- "utils_dialogmanager_dialogmanager_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L141 | neighbors=[DialogManager]
- "utils_floodgateutil_floodgateutil_init": ".init()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/FloodgateUtil.java:L14 | neighbors=[FloodgateUtil]
- "utils_guiutils_guiutils_createglass": ".createGlass()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/GuiUtils.java:L15 | neighbors=[GuiUtils]
- "utils_guiutils_guiutils_fillborders": ".fillBorders()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/GuiUtils.java:L31 | neighbors=[GuiUtils]
- "utils_guiutils_guiutils_fillempty": ".fillEmpty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/GuiUtils.java:L43 | neighbors=[GuiUtils]
- "utils_inventoryitem_inventoryitem_amount": ".amount()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L35 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_datavalue": ".dataValue()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L29 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_enchanted": ".enchanted()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L53 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_inventoryitem": ".InventoryItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L22 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_lore": ".lore()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L45 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_name": ".name()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L40 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_ready": ".ready()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L69 | neighbors=[InventoryItem]
- "utils_inventoryitem_inventoryitem_setskull": ".setSkull()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L61 | neighbors=[InventoryItem]
- "utils_inventoryutils_inventoryutils_gettopinventory": ".getTopInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryUtils.java:L21 | neighbors=[InventoryUtils]
- "utils_itembuilder_itembuilder_build": ".build()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/ItemBuilder.java:L34 | neighbors=[ItemBuilder]
- "utils_itembuilder_itembuilder_glow": ".glow()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/ItemBuilder.java:L49 | neighbors=[ItemBuilder]
- "utils_itembuilder_itembuilder_itembuilder": ".ItemBuilder()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/ItemBuilder.java:L14 | neighbors=[ItemBuilder]
- "utils_itembuilder_itembuilder_lore": ".lore()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/ItemBuilder.java:L24 | neighbors=[ItemBuilder]
- "utils_itembuilder_itembuilder_model": ".model()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/ItemBuilder.java:L61 | neighbors=[ItemBuilder]
- "utils_itembuilder_itembuilder_name": ".name()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/ItemBuilder.java:L19 | neighbors=[ItemBuilder]
- "utils_itembuilder_itembuilder_persistentdata": ".persistentData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/ItemBuilder.java:L88 | neighbors=[ItemBuilder]
- "utils_itembuilder_itembuilder_skullowner": ".skullOwner()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/ItemBuilder.java:L68 | neighbors=[ItemBuilder]
- "utils_itemserializer_itemserializer_base64toinventory": ".base64ToInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/ItemSerializer.java:L40 | neighbors=[ItemSerializer]
- "utils_itemserializer_itemserializer_base64toitem": ".base64ToItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/ItemSerializer.java:L88 | neighbors=[ItemSerializer]
- "utils_itemserializer_itemserializer_deserialize": ".deserialize()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/ItemSerializer.java:L23 | neighbors=[ItemSerializer]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-200.json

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
