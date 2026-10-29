# Node Description Batch 113 of 206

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

- "util_enchantloreformatter_enchantloreformatter_toroman": ".toRoman()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/EnchantLoreFormatter.java:L64 | neighbors=[EnchantLoreFormatter, .format()]
- "util_loggerutil": "LoggerUtil.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/LoggerUtil.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, LoggerUtil]
- "util_messagemanager_messagemanager_messagemanager": ".MessageManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L25 | neighbors=[MessageManager, .loadMessages()]
- "util_messagemanager_messagemanager_reload": ".reload()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L709 | neighbors=[MessageManager, .loadMessages()]
- "util_messagemanager_messagemanager_reloadmessages": ".reloadMessages()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/MessageManager.java:L91 | neighbors=[MessageManager, .loadMessages()]
- "util_minimessageutil_minimessageutil_parse": ".parse()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L34 | neighbors=[MiniMessageUtil, .parseLegacyOrMiniMessage()]
- "util_minimessageutil_minimessageutil_sendtitlecomponents": ".sendTitleComponents()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L937 | neighbors=[MiniMessageUtil, .sendTitle()]
- "util_redirectutil_redirectutil_buildcandidatelist": ".buildCandidateList()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/RedirectUtil.java:L60 | neighbors=[RedirectUtil, .releaseAndRedirect()]
- "util_redirectutil_redirectutil_trynextcandidate": ".tryNextCandidate()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/RedirectUtil.java:L109 | neighbors=[RedirectUtil, .releaseAndRedirect()]
- "util_scheduler_scheduler_runtask": ".runTask()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L32 | neighbors=[Scheduler, .runTaskForEntity()]
- "util_scheduler_scheduler_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L92 | neighbors=[Scheduler, .runTask()]
- "util_text_text_color": ".color()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L14 | neighbors=[Text, .strip()]
- "util_text_text_strip": ".strip()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L18 | neighbors=[Text, .color()]
- "util_timeutil_timeutil_multiplier": ".multiplier()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/TimeUtil.java:L87 | neighbors=[TimeUtil, .parseDurationMillis()]
- "util_timeutil_timeutil_toexpirationtimestamp": ".toExpirationTimestamp()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/TimeUtil.java:L51 | neighbors=[TimeUtil, .parseDurationMillis()]
- "utility_defaultfontinfo_getboldlength": "getBoldLength()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/DefaultFontInfo.java:L125 | neighbors=[DefaultFontInfo.java, getLength()]
- "utility_defaultfontinfo_getcharacter": "getCharacter()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/DefaultFontInfo.java:L117 | neighbors=[DefaultFontInfo.java, getDefaultFontInfo()]
- "utility_defaultfontinfo_getdefaultfontinfo": "getDefaultFontInfo()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/DefaultFontInfo.java:L110 | neighbors=[DefaultFontInfo.java, getCharacter()]
- "utility_defaultfontinfo_getlength": "getLength()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/DefaultFontInfo.java:L121 | neighbors=[DefaultFontInfo.java, getBoldLength()]
- "utility_itemstackbuilder_itemstackbuilder_addpartialdata": ".addPartialData()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L291 | neighbors=[ItemStackBuilder, .getItemStack()]
- "utility_itemstackbuilder_itemstackbuilder_setskullowner": ".setSkullOwner()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L185 | neighbors=[ItemStackBuilder, .getItemStack()]
- "utility_itemstackbuilder_itemstackbuilder_withamount": ".withAmount()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L152 | neighbors=[ItemStackBuilder, .getItemStack()]
- "utility_itemstackbuilder_itemstackbuilder_withflags": ".withFlags()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L157 | neighbors=[ItemStackBuilder, .getItemStack()]
- "utility_itemstackbuilder_itemstackbuilder_withlore": ".withLore()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L199 | neighbors=[ItemStackBuilder, .getItemStack()]
- "utility_itemstackbuilder_itemstackbuilder_withname": ".withName()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L164 | neighbors=[ItemStackBuilder, .getItemStack()]
- "utility_namespacedkeys_getkey": "getKey()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/NamespacedKeys.java:L31 | neighbors=[NamespacedKeys.java, .registerKeys()]
- "utility_namespacedkeys_namespacedkeys_registerkeys": ".registerKeys()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/NamespacedKeys.java:L40 | neighbors=[NamespacedKeys, getKey()]
- "utility_placeholderutil_placeholderutil_replaceluckpermsplaceholders": ".replaceLuckPermsPlaceholders()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/PlaceholderUtil.java:L90 | neighbors=[PlaceholderUtil, .setPlaceholders()]
- "utility_placeholderutil_placeholderutil_setplaceholdersnoplayer": ".setPlaceholdersNoPlayer()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/PlaceholderUtil.java:L80 | neighbors=[PlaceholderUtil, .setPlaceholders()]
- "utility_textutil_textutil_color": ".color()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/TextUtil.java:L12 | neighbors=[TextUtil, .getCenteredMessage()]
- "utility_textutil_textutil_getcenteredmessage": ".getCenteredMessage()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/TextUtil.java:L16 | neighbors=[TextUtil, .color()]
- "utils_actionutils_actionutils_getsoundbyname": ".getSoundByName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L57 | neighbors=[ActionUtils, .playSound()]
- "utils_actionutils_actionutils_playsound": ".playSound()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L39 | neighbors=[ActionUtils, .getSoundByName()]
- "utils_bctask": "BCTask.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/BCTask.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BCTask]
- "utils_bctask_bctask": "BCTask" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/BCTask.java:L3 | neighbors=[BCTask.java, .cancel()]
- "utils_bedrockformhelper_bedrockformhelper": "BedrockFormHelper" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/BedrockFormHelper.java:L12 | neighbors=[BedrockFormHelper.java, .showSimpleForm()]
- "utils_bharatmcbanner": "BharatMCBanner.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_displaymainbanner": ".displayMainBanner()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L27 | neighbors=[BharatMCBanner, .displayFullStartupSequence()]
- "utils_bharatmcbanner_bharatmcbanner_displaystartupbanner": ".displayStartupBanner()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L79 | neighbors=[BharatMCBanner, .displayFullStartupSequence()]
- "utils_bharatmcbanner_bharatmcbanner_displayversionbanner": ".displayVersionBanner()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L59 | neighbors=[BharatMCBanner, .displayFullStartupSequence()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-112.json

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
