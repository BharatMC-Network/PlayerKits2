# Node Description Batch 114 of 206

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

- "utils_cc_cc_broadcast": ".broadcast()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L143 | neighbors=[CC, .parseMixed()]
- "utils_cc_cc_parsemmlines": ".parseMMLines()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L125 | neighbors=[CC, .parseMixed()]
- "utils_cc_cc_send": ".send()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L132 | neighbors=[CC, .parseMixed()]
- "utils_cc_cc_tolegacy": ".toLegacy()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L120 | neighbors=[CC, .sendActionBar()]
- "utils_cc_cc_translate": ".translate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L41 | neighbors=[CC, .parseMixed()]
- "utils_dialogmanager_dialogmanager_chatfallback": ".chatFallback()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L163 | neighbors=[DialogManager, .showTextInput()]
- "utils_dialogmanager_dialogmanager_showbuttonlist": ".showButtonList()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L81 | neighbors=[DialogManager, .isNativeSupported()]
- "utils_dialogmanager_dialogmanager_showconfirmationdialog": ".showConfirmationDialog()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L95 | neighbors=[DialogManager, .isNativeSupported()]
- "utils_floodgateutil_floodgateutil_isbedrockplayer": ".isBedrockPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/FloodgateUtil.java:L27 | neighbors=[FloodgateUtil, .sendForm()]
- "utils_floodgateutil_floodgateutil_sendform": ".sendForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/FloodgateUtil.java:L38 | neighbors=[FloodgateUtil, .isBedrockPlayer()]
- "utils_inventoryutils_inventoryutils": "InventoryUtils" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryUtils.java:L10 | neighbors=[InventoryUtils.java, .getTopInventory()]
- "utils_itemutils_itemutils_adddummyattribute": ".addDummyAttribute()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L620 | neighbors=[ItemUtils, .getAttributeByName()]
- "utils_itemutils_itemutils_getattributename": ".getAttributeName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L775 | neighbors=[ItemUtils, .getAttributes()]
- "utils_itemutils_itemutils_getattributes": ".getAttributes()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L523 | neighbors=[ItemUtils, .getAttributeName()]
- "utils_itemutils_itemutils_getbannerdata": ".getBannerData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L325 | neighbors=[ItemUtils, .getBannerPatternName()]
- "utils_itemutils_itemutils_getbannerpatternbyname": ".getBannerPatternByName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L755 | neighbors=[ItemUtils, .setBannerData()]
- "utils_itemutils_itemutils_getbannerpatternname": ".getBannerPatternName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L744 | neighbors=[ItemUtils, .getBannerData()]
- "utils_itemutils_itemutils_getfireworkeffect": ".getFireworkEffect()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L501 | neighbors=[ItemUtils, .setFireworkData()]
- "utils_itemutils_itemutils_setattributes": ".setAttributes()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L562 | neighbors=[ItemUtils, .getAttributeByName()]
- "utils_itemutils_itemutils_setbannerdata": ".setBannerData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L365 | neighbors=[ItemUtils, .getBannerPatternByName()]
- "utils_itemutils_itemutils_setfireworkdata": ".setFireworkData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L471 | neighbors=[ItemUtils, .getFireworkEffect()]
- "utils_locationutil_locationutil_getnethery": ".getNetherY()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/LocationUtil.java:L160 | neighbors=[LocationUtil, .checkSafety()]
- "utils_messageutil_messageutil_loadprefix": ".loadPrefix()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/MessageUtil.java:L18 | neighbors=[MessageUtil, .MessageUtil()]
- "utils_messageutil_messageutil_messageutil": ".MessageUtil()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/MessageUtil.java:L13 | neighbors=[MessageUtil, .loadPrefix()]
- "utils_order_order_getremainingamount": ".getRemainingAmount()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/Order.java:L37 | neighbors=[Order, .getRemainingPayout()]
- "utils_order_order_getremainingpayout": ".getRemainingPayout()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/Order.java:L49 | neighbors=[Order, .getRemainingAmount()]
- "utils_papihook_papihook": "PAPIHook" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/PAPIHook.java:L6 | neighbors=[PAPIHook.java, .setPlaceholders()]
- "utils_schedulerutil_schedulerutil_runentitytask": ".runEntityTask()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L116 | neighbors=[SchedulerUtil, .teleport()]
- "utils_schedulerutil_schedulerutil_runglobaltask": ".runGlobalTask()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L70 | neighbors=[SchedulerUtil, .runSync()]
- "utils_schedulerutil_schedulerutil_runglobaltimer": ".runGlobalTimer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L77 | neighbors=[SchedulerUtil, .start()]
- "utils_schedulerutil_schedulerutil_runsync": ".runSync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L46 | neighbors=[SchedulerUtil, .runGlobalTask()]
- "utils_schedulerutil_teamhometask_cancel": ".cancel()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L189 | neighbors=[TeamHomeTask, .start()]
- "utils_serverversion": "ServerVersion.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ServerVersion.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, serverVersionGreaterEqualThan()]
- "utils_teamgui_teamgui_openbedrockmanagehome": ".openBedrockManageHome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1508 | neighbors=[TeamGUI, .openBedrockTeamHomes()]
- "utils_teamgui_teamgui_openbedrockmanagewarp": ".openBedrockManageWarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1428 | neighbors=[TeamGUI, .openBedrockTeamWarps()]
- "utils_teamgui_teamgui_openbedrocksethomename": ".openBedrockSetHomeName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1491 | neighbors=[TeamGUI, .openBedrockTeamHomes()]
- "utils_teamgui_teamgui_openbedrocksetwarpname": ".openBedrockSetWarpName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1404 | neighbors=[TeamGUI, .openBedrockTeamWarps()]
- "utils_teamgui_teamgui_openbedrockteamtop": ".openBedrockTeamTop()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1162 | neighbors=[TeamGUI, .openTeamTop()]
- "utils_teamgui_teamgui_openbedrocktransferconfirm": ".openBedrockTransferConfirm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1743 | neighbors=[TeamGUI, .openBedrockMemberManager()]
- "utils_teamgui_teammenuholder_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L31 | neighbors=[.openBedrockMailbox(), TeamMenuHolder]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-113.json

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
