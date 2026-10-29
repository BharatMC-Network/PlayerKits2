# Node Description Batch 203 of 206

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

- "utils_nativedialog_nativedialog_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/NativeDialog.java:L131 | neighbors=[NativeDialog]
- "utils_nativedialog_nativedialog_showbuttonlist": ".showButtonList()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/NativeDialog.java:L65 | neighbors=[NativeDialog]
- "utils_nativedialog_nativedialog_showconfirmationdialog": ".showConfirmationDialog()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/NativeDialog.java:L100 | neighbors=[NativeDialog]
- "utils_nativedialog_nativedialog_showtextinput": ".showTextInput()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/NativeDialog.java:L33 | neighbors=[NativeDialog]
- "utils_order_order_getclaimableamount": ".getClaimableAmount()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/Order.java:L53 | neighbors=[Order]
- "utils_order_order_getpaidsofar": ".getPaidSoFar()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/Order.java:L45 | neighbors=[Order]
- "utils_order_order_gettotalprice": ".getTotalPrice()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/Order.java:L41 | neighbors=[Order]
- "utils_order_order_isexpired": ".isExpired()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/Order.java:L29 | neighbors=[Order]
- "utils_order_order_isfulfilled": ".isFulfilled()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/Order.java:L33 | neighbors=[Order]
- "utils_otherutils_otherutils_addrangetolist": ".addRangeToList()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L97 | neighbors=[OtherUtils]
- "utils_otherutils_otherutils_getfireworkcolorfromname": ".getFireworkColorFromName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L74 | neighbors=[OtherUtils]
- "utils_otherutils_otherutils_gettime": ".getTime()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L40 | neighbors=[OtherUtils]
- "utils_otherutils_otherutils_islegacy": ".isLegacy()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L22 | neighbors=[OtherUtils]
- "utils_otherutils_otherutils_isnew": ".isNew()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L14 | neighbors=[OtherUtils]
- "utils_otherutils_otherutils_istrimnew": ".isTrimNew()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L31 | neighbors=[OtherUtils]
- "utils_otherutils_otherutils_replaceglobalvariables": ".replaceGlobalVariables()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L85 | neighbors=[OtherUtils]
- "utils_papihook_papihook_setplaceholders": ".setPlaceholders()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/PAPIHook.java:L7 | neighbors=[PAPIHook]
- "utils_playerutils_playerutils_getallinventorycontents": ".getAllInventoryContents()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/PlayerUtils.java:L16 | neighbors=[PlayerUtils]
- "utils_playerutils_playerutils_getusedslots": ".getUsedSlots()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/PlayerUtils.java:L38 | neighbors=[PlayerUtils]
- "utils_playerutils_playerutils_hascooldownbypasspermission": ".hasCooldownBypassPermission()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/PlayerUtils.java:L63 | neighbors=[PlayerUtils]
- "utils_playerutils_playerutils_hasonetimebypasspermission": ".hasOneTimeBypassPermission()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/PlayerUtils.java:L67 | neighbors=[PlayerUtils]
- "utils_playerutils_playerutils_isplayerkitsadmin": ".isPlayerKitsAdmin()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/PlayerUtils.java:L59 | neighbors=[PlayerUtils]
- "utils_playerutils_playerutils_passcondition": ".passCondition()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/PlayerUtils.java:L71 | neighbors=[PlayerUtils]
- "utils_schedulerutil_schedulerutil_runasync": ".runAsync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L16 | neighbors=[SchedulerUtil]
- "utils_schedulerutil_schedulerutil_runasynctimer": ".runAsyncTimer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L27 | neighbors=[SchedulerUtil]
- "utils_schedulerutil_schedulerutil_runentitydelayed": ".runEntityDelayed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L103 | neighbors=[SchedulerUtil]
- "utils_schedulerutil_schedulerutil_runentitytimer": ".runEntityTimer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L90 | neighbors=[SchedulerUtil]
- "utils_schedulerutil_schedulerutil_runglobaldelayed": ".runGlobalDelayed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L57 | neighbors=[SchedulerUtil]
- "utils_schedulerutil_schedulerutil_synccommands": ".syncCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L198 | neighbors=[SchedulerUtil]
- "utils_schedulerutil_teamhometask_teamhometask": ".TeamHomeTask()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L135 | neighbors=[TeamHomeTask]
- "utils_serverversion_serverversiongreaterequalthan": "serverVersionGreaterEqualThan()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ServerVersion.java:L38 | neighbors=[ServerVersion.java]
- "utils_teamgui_teammenuholder_teammenuholder": ".TeamMenuHolder()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L30 | neighbors=[TeamMenuHolder]
- "utils_timeutil_timeutil_parsetime": ".parseTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TimeUtil.java:L4 | neighbors=[TimeUtil]
- "validation_commandvalidator_commandvalidator_getallowedcommandprefixes": ".getAllowedCommandPrefixes()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L156 | neighbors=[CommandValidator]
- "validation_commandvalidator_commandvalidator_iscommandallowed": ".isCommandAllowed()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L163 | neighbors=[CommandValidator]
- "validation_commandvalidator_commandvalidator_sanitizecommand": ".sanitizeCommand()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L103 | neighbors=[CommandValidator]
- "validation_commandvalidator_validationresult_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L192 | neighbors=[ValidationResult]
- "validation_commandvalidator_validationresult_isvalid": ".isValid()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L188 | neighbors=[ValidationResult]
- "validation_commandvalidator_validationresult_tostring": ".toString()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L196 | neighbors=[ValidationResult]
- "validation_commandvalidator_validationresult_validationresult": ".ValidationResult()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L183 | neighbors=[ValidationResult]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-202.json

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
