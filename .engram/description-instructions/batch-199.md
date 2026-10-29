# Node Description Batch 200 of 206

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

- "utility_itemstackbuilder_itemstackbuilder_withdurability": ".withDurability()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L229 | neighbors=[ItemStackBuilder]
- "utility_itemstackbuilder_itemstackbuilder_withtype": ".withType()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L260 | neighbors=[ItemStackBuilder]
- "utility_namespacedkeys_get": "get()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/NamespacedKeys.java:L35 | neighbors=[NamespacedKeys.java]
- "utility_namespacedkeys_keys": "Keys()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/NamespacedKeys.java:L27 | neighbors=[NamespacedKeys.java]
- "utility_placeholderutil_placeholderutil_cleanupcache": ".cleanupCache()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/PlaceholderUtil.java:L159 | neighbors=[PlaceholderUtil]
- "utility_placeholderutil_placeholderutil_clearcache": ".clearCache()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/PlaceholderUtil.java:L152 | neighbors=[PlaceholderUtil]
- "utility_placeholderutil_placeholderutil_clearplayercache": ".clearPlayerCache()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/PlaceholderUtil.java:L145 | neighbors=[PlaceholderUtil]
- "utility_textutil_textutil_fromlist": ".fromList()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/TextUtil.java:L54 | neighbors=[TextUtil]
- "utility_textutil_textutil_getcolor": ".getColor()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/TextUtil.java:L74 | neighbors=[TextUtil]
- "utility_textutil_textutil_joinstring": ".joinString()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/TextUtil.java:L66 | neighbors=[TextUtil]
- "utility_updatechecker_updatechecker_checkforupdate": ".checkForUpdate()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/UpdateChecker.java:L39 | neighbors=[UpdateChecker]
- "utility_updatechecker_updatechecker_updatechecker": ".UpdateChecker()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/UpdateChecker.java:L34 | neighbors=[UpdateChecker]
- "utils_actionutils_actionutils_actionbar": ".actionbar()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L67 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_closeinventory": ".closeInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L142 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_consolecommand": ".consoleCommand()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L30 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_firework": ".firework()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L91 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_message": ".message()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L22 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_playercommand": ".playerCommand()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L35 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_title": ".title()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L74 | neighbors=[ActionUtils]
- "utils_animationutils_animationutils_playcombattag": ".playCombatTag()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/AnimationUtils.java:L126 | neighbors=[AnimationUtils]
- "utils_animationutils_animationutils_playcountdowntick": ".playCountdownTick()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/AnimationUtils.java:L113 | neighbors=[AnimationUtils]
- "utils_animationutils_animationutils_playcrystalpop": ".playCrystalPop()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/AnimationUtils.java:L22 | neighbors=[AnimationUtils]
- "utils_animationutils_animationutils_playdefeatanimation": ".playDefeatAnimation()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/AnimationUtils.java:L98 | neighbors=[AnimationUtils]
- "utils_animationutils_animationutils_playvictoryanimation": ".playVictoryAnimation()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/AnimationUtils.java:L66 | neighbors=[AnimationUtils]
- "utils_animationutils_animationutils_showlowhealthtint": ".showLowHealthTint()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/AnimationUtils.java:L142 | neighbors=[AnimationUtils]
- "utils_base64util_base64util_itemstackfrombase64": ".itemStackFromBase64()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/Base64Util.java:L21 | neighbors=[Base64Util]
- "utils_base64util_base64util_itemstacktobase64": ".itemStackToBase64()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/Base64Util.java:L13 | neighbors=[Base64Util]
- "utils_bctask_bctask_cancel": ".cancel()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/BCTask.java:L4 | neighbors=[BCTask]
- "utils_bedrockformhelper_bedrockformhelper_showsimpleform": ".showSimpleForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/BedrockFormHelper.java:L14 | neighbors=[BedrockFormHelper]
- "utils_bharatmcbanner_bharatmcbanner_bharatmcbanner": ".BharatMCBanner()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L17 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_displaycompletionbanner": ".displayCompletionBanner()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L86 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_displayerrorbanner": ".displayErrorBanner()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L94 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_displaymessagebanner": ".displayMessageBanner()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L101 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_displayprogressstep": ".displayProgressStep()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L108 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_forbackend": ".forBackend()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L130 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_forvelocity": ".forVelocity()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L123 | neighbors=[BharatMCBanner]
- "utils_bharatrtpextension_bharatrtpextension_bharatrtpextension": ".BharatRTPExtension()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/BharatRTPExtension.java:L12 | neighbors=[BharatRTPExtension]
- "utils_bharatrtpextension_bharatrtpextension_canregister": ".canRegister()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/BharatRTPExtension.java:L39 | neighbors=[BharatRTPExtension]
- "utils_bharatrtpextension_bharatrtpextension_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/BharatRTPExtension.java:L22 | neighbors=[BharatRTPExtension]
- "utils_bharatrtpextension_bharatrtpextension_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/BharatRTPExtension.java:L16 | neighbors=[BharatRTPExtension]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-199.json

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
