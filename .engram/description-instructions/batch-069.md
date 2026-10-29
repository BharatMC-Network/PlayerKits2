# Node Description Batch 70 of 206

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

- "util_ratelimiter_ratelimiter": "RateLimiter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/RateLimiter.java:L9 | neighbors=[RateLimiter.java, Cache, .tryConsume()]
- "util_redirectutil_redirectutil_releaseandredirect": ".releaseAndRedirect()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/RedirectUtil.java:L13 | neighbors=[RedirectUtil, .buildCandidateList(), .tryNextCandidate()]
- "util_threadmanager": "ThreadManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/ThreadManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatSync, ThreadManager]
- "util_timeutil": "TimeUtil.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/TimeUtil.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Pattern, TimeUtil]
- "util_timeutil_timeutil_parsedurationmillis": ".parseDurationMillis()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/TimeUtil.java:L13 | neighbors=[TimeUtil, .multiplier(), .toExpirationTimestamp()]
- "utility_itemstackbuilder_itemstackbuilder_setcustommodeldata": ".setCustomModelData()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L178 | neighbors=[ItemStackBuilder, .getItemStack(), .withCustomModelData()]
- "utility_itemstackbuilder_itemstackbuilder_withcustommodeldata": ".withCustomModelData()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L222 | neighbors=[ItemStackBuilder, .getItemStack(), .setCustomModelData()]
- "utility_itemstackbuilder_itemstackbuilder_withenchantment": ".withEnchantment()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L241 | neighbors=[ItemStackBuilder, .getItemStack(), .withGlow()]
- "utility_itemstackbuilder_itemstackbuilder_withglow": ".withGlow()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L253 | neighbors=[ItemStackBuilder, .getItemStack(), .withEnchantment()]
- "utility_namespacedkeys_namespacedkeys": "NamespacedKeys" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/NamespacedKeys.java:L7 | neighbors=[NamespacedKeys.java, NamespacedKey, .registerKeys()]
- "utility_placeholderutil_placeholderutil_setplaceholders": ".setPlaceholders()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/PlaceholderUtil.java:L23 | neighbors=[PlaceholderUtil, .replaceLuckPermsPlaceholders(), .setPlaceholdersNoPlayer()]
- "utility_textutil": "TextUtil.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/TextUtil.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Color, TextUtil]
- "utils_base64util": "Base64Util.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/Base64Util.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ItemStack, Base64Util]
- "utils_base64util_base64util": "Base64Util" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/Base64Util.java:L12 | neighbors=[Base64Util.java, .itemStackFromBase64(), .itemStackToBase64()]
- "utils_bedrockformhelper": "BedrockFormHelper.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/BedrockFormHelper.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, Player, BedrockFormHelper]
- "utils_cc_cc_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L149 | neighbors=[CC, .parseMixed(), .toLegacy()]
- "utils_colorutil_colorutil": "ColorUtil" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/ColorUtil.java:L8 | neighbors=[ColorUtil.java, Pattern, .color()]
- "utils_commandutil_commandutil": "CommandUtil" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CommandUtil.java:L10 | neighbors=[CommandUtil.java, .dispatchConsole(), .dispatchPlayer()]
- "utils_dialogmanager_buttondata": "ButtonData" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L32 | neighbors=[DialogManager.java, NamedTextColor, .ButtonData()]
- "utils_dialogmanager_dialogmanager_showtextinput": ".showTextInput()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L60 | neighbors=[DialogManager, .chatFallback(), .isNativeSupported()]
- "utils_itemutils_itemutils_getattributebyname": ".getAttributeByName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L765 | neighbors=[ItemUtils, .addDummyAttribute(), .setAttributes()]
- "utils_locationutil_locationutil_findinloadedchunks": ".findInLoadedChunks()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/LocationUtil.java:L37 | neighbors=[LocationUtil, .checkSafety(), .findSafeLocation()]
- "utils_locationutil_locationutil_findsafelocation": ".findSafeLocation()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/LocationUtil.java:L18 | neighbors=[LocationUtil, .findInLoadedChunks(), .searchInBatches()]
- "utils_locationutil_locationutil_searchinbatches": ".searchInBatches()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/LocationUtil.java:L66 | neighbors=[LocationUtil, .findSafeLocation(), .checkSafety()]
- "utils_order": "Order.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/Order.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ItemStack, Order]
- "utils_papihook": "PAPIHook.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/PAPIHook.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, Player, PAPIHook]
- "utils_schedulerutil_teamhometask_teleport": ".teleport()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L181 | neighbors=[TeamHomeTask, .start(), .runEntityTask()]
- "utils_teamgui_teamgui_openadmininspect": ".openAdminInspect()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1050 | neighbors=[TeamGUI, .createItem(), .openBedrockAdminInspect()]
- "utils_teamgui_teamgui_openbedrockconfirmpurchase": ".openBedrockConfirmPurchase()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1346 | neighbors=[TeamGUI, .openTeamProgression(), .openBedrockTeamProgression()]
- "utils_teamgui_teamgui_openbedrockdisbandconfirmation": ".openBedrockDisbandConfirmation()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L507 | neighbors=[TeamGUI, .openTeamInfo(), .openDisbandConfirmation()]
- "utils_teamgui_teamgui_openbedrockmemberstats": ".openBedrockMemberStats()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1625 | neighbors=[TeamGUI, .openTeamInfo(), .openMemberStats()]
- "utils_teamgui_teamgui_openbedrockteamallies": ".openBedrockTeamAllies()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L469 | neighbors=[TeamGUI, .openTeamInfo(), .openTeamAllies()]
- "utils_teamgui_teamgui_openbedrockteamcolor": ".openBedrockTeamColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1553 | neighbors=[TeamGUI, .openTeamInfo(), .openTeamColor()]
- "utils_teamgui_teamgui_openbedrockteamlist": ".openBedrockTeamList()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1121 | neighbors=[TeamGUI, .openTeamInfo(), .openTeamList()]
- "utils_teamgui_teamgui_openbedrockteamlogs": ".openBedrockTeamLogs()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1532 | neighbors=[TeamGUI, .openTeamInfo(), .openTeamLogs()]
- "utils_teamgui_teamgui_opennoteamgui": ".openNoTeamGUI()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L46 | neighbors=[TeamGUI, .createItem(), .openBedrockNoTeamGUI()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_registernuvotifierlistener": ".registerNuVotifierListener()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L190 | neighbors=[BharatMCVoteVelocity, .onProxyInitialization(), .handleVotifierEvent()]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_onproxyinitialization": ".onProxyInitialization()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L69 | neighbors=[BharatSyncVelocity, .registerServer(), .startScheduledTask()]
- "velocity_voteremindermanager_remindermessage": "ReminderMessage" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L17 | neighbors=[VoteReminderManager.java, .ReminderMessage(), VoteReminderManager]
- "velocity_voteremindermanager_voteremindermanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L48 | neighbors=[VoteReminderManager, .copyDefaultConfig(), .startTask()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-069.json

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
