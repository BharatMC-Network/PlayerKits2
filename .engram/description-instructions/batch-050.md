# Node Description Batch 51 of 206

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

- "util_authutils_authutils_isbedrockconnection": ".isBedrockConnection()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L285 | neighbors=[AuthUtils, .isBedrockUsername(), .isFloodgateConnection(), .isFloodgateId()]
- "util_authutils_authutils_isbedrockplayer": ".isBedrockPlayer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L205 | neighbors=[AuthUtils, .isBedrockUsername(), .isFloodgateConnection(), .isFloodgateId()]
- "util_authutils_authutils_isbedrockusername": ".isBedrockUsername()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L190 | neighbors=[AuthUtils, .checkBedrockDetailed(), .isBedrockConnection(), .isBedrockPlayer()]
- "util_debuglogger_debuglogger_warning": ".warning()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L34 | neighbors=[DebugLogger, .logSecurity(), .logWarningWithContext(), .security()]
- "util_items_items": "Items" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Items.java:L12 | neighbors=[Items.java, .head(), .item(), .Items()]
- "util_messagemanager_messagemanager_broadcastmessage": ".broadcastMessage()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/MessageManager.java:L167 | neighbors=[MessageManager, .getMessage(), .replacePlaceholders(), .sendMessage()]
- "util_messagemanager_messagemanager_getmessagenoprefix": ".getMessageNoPrefix()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L304 | neighbors=[MessageManager, .getMessage(), .getNestedValue(), .replacePrefixPlaceholders()]
- "util_messagemanager_messagemanager_replaceplaceholders": ".replacePlaceholders()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/MessageManager.java:L232 | neighbors=[MessageManager, .broadcastMessage(), .sendMessage(), .sendMessageList()]
- "util_minimessageutil_minimessageutil_sendactionbarcomponent": ".sendActionBarComponent()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L752 | neighbors=[MiniMessageUtil, .sendActionBar(), .sendActionBarComponentPacket(), .sendActionBarPacket()]
- "util_minimessageutil_minimessageutil_sendcomponenttoplayer": ".sendComponentToPlayer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L458 | neighbors=[MiniMessageUtil, .broadcast(), .sendComponentPacket(), .sendMessage()]
- "util_playerutil_playerutil": "PlayerUtil" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/PlayerUtil.java:L6 | neighbors=[PlayerUtil.java, .getBareName(), .getPlayerWithVariations(), .isPlayerMatching()]
- "util_redirectutil_redirectutil": "RedirectUtil" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/RedirectUtil.java:L11 | neighbors=[RedirectUtil.java, .buildCandidateList(), .releaseAndRedirect(), .tryNextCandidate()]
- "util_text": "Text.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, ChatColor, DecimalFormat, Text]
- "utils_bharatmcbanner_bharatmcbanner_displayfullstartupsequence": ".displayFullStartupSequence()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L115 | neighbors=[BharatMCBanner, .displayMainBanner(), .displayStartupBanner(), .displayVersionBanner()]
- "utils_dialogmanager_dialogmanager_isnativesupported": ".isNativeSupported()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/DialogManager.java:L153 | neighbors=[DialogManager, .showButtonList(), .showConfirmationDialog(), .showTextInput()]
- "utils_floodgateutil": "FloodgateUtil.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/FloodgateUtil.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, Player, FloodgateUtil]
- "utils_floodgateutil_floodgateutil": "FloodgateUtil" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/FloodgateUtil.java:L10 | neighbors=[FloodgateUtil.java, .init(), .isBedrockPlayer(), .sendForm()]
- "utils_locationutil_locationutil_checksafety": ".checkSafety()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/LocationUtil.java:L120 | neighbors=[LocationUtil, .getNetherY(), .findInLoadedChunks(), .searchInBatches()]
- "utils_schedulerutil_teamhometask_start": ".start()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L142 | neighbors=[TeamHomeTask, .runGlobalTimer(), .cancel(), .teleport()]
- "utils_teamgui_teamgui_openbedrockadmininspect": ".openBedrockAdminInspect()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1648 | neighbors=[TeamGUI, .openAdminInspect(), .openMailbox(), .openTeamInfo()]
- "utils_teamgui_teamgui_openbedrocknoteamgui": ".openBedrockNoTeamGUI()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L69 | neighbors=[TeamGUI, .openTeamList(), .openTeamTop(), .openNoTeamGUI()]
- "utils_teamgui_teamgui_openbedrockteamprogression": ".openBedrockTeamProgression()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1188 | neighbors=[TeamGUI, .openBedrockConfirmPurchase(), .openTeamInfo(), .openTeamProgression()]
- "utils_teamgui_teamgui_opendisbandconfirmation": ".openDisbandConfirmation()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L600 | neighbors=[TeamGUI, .openBedrockTeamInfo(), .createItem(), .openBedrockDisbandConfirmation()]
- "utils_teamgui_teamgui_openmailbox": ".openMailbox()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L992 | neighbors=[TeamGUI, .openBedrockAdminInspect(), .openBedrockTeamInfo(), .openBedrockMailbox()]
- "utils_teamgui_teamgui_openteamcolor": ".openTeamColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L933 | neighbors=[TeamGUI, .openBedrockTeamInfo(), .createItem(), .openBedrockTeamColor()]
- "utils_teamgui_teamgui_openteamhomes": ".openTeamHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L871 | neighbors=[TeamGUI, .openBedrockTeamInfo(), .createItem(), .openBedrockTeamHomes()]
- "utils_teamgui_teamgui_openteamlogs": ".openTeamLogs()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L912 | neighbors=[TeamGUI, .openBedrockTeamInfo(), .createItem(), .openBedrockTeamLogs()]
- "utils_teamgui_teamgui_openteamwarps": ".openTeamWarps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L830 | neighbors=[TeamGUI, .openBedrockTeamInfo(), .createItem(), .openBedrockTeamWarps()]
- "validation_commandvalidator": "CommandValidator.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Pattern, CommandValidator, ValidationResult]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_onproxyinitialization": ".onProxyInitialization()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L71 | neighbors=[BharatMCVoteVelocity, .initializeWebSocket(), .loadConfig(), .registerNuVotifierListener()]
- "velocity_websocketclient_websocketclient_connect": ".connect()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L70 | neighbors=[WebSocketClient, .scheduleReconnect(), .sendStatus(), .initialize()]
- "velocity_websocketclient_websocketclient_schedulereconnect": ".scheduleReconnect()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L114 | neighbors=[WebSocketClient, .connect(), .onClose(), .onError()]
- "velocity_websocketclient_websocketclient_sendstatus": ".sendStatus()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L165 | neighbors=[WebSocketClient, .connect(), .handleMessage(), .sendMessage()]
- "verify_pkbaseerror_pkbaseerror": "PKBaseError" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKBaseError.java:L8 | neighbors=[PKBaseError.java, .getFixedErrorText(), .PKBaseError(), .sendMessage()]
- "verify_pkinvaliditem_pkinvaliditem": "PKInvalidItem" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInvalidItem.java:L9 | neighbors=[PKInvalidItem.java, PKBaseError, .PKInvalidItem(), .sendMessage()]
- "verify_pkinventorydefaultnotexistserror_pkinventorydefaultnotexistserror": "PKInventoryDefaultNotExistsError" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryDefaultNotExistsError.java:L9 | neighbors=[PKInventoryDefaultNotExistsError.java, PKBaseError, .PKInventoryDefaultNotExistsError(), .sendMessage()]
- "verify_pkinventoryinvalidkiterror_pkinventoryinvalidkiterror": "PKInventoryInvalidKitError" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidKitError.java:L9 | neighbors=[PKInventoryInvalidKitError.java, PKBaseError, .PKInventoryInvalidKitError(), .sendMessage()]
- "verify_pkinventoryinvalidsloterror_pkinventoryinvalidsloterror": "PKInventoryInvalidSlotError" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidSlotError.java:L9 | neighbors=[PKInventoryInvalidSlotError.java, PKBaseError, .PKInventoryInvalidSlotError(), .sendMessage()]
- "verify_pkinventorynotexistserror_pkinventorynotexistserror": "PKInventoryNotExistsError" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryNotExistsError.java:L9 | neighbors=[PKInventoryNotExistsError.java, PKBaseError, .PKInventoryNotExistsError(), .sendMessage()]
- "verify_pkkitactionerror_pkkitactionerror": "PKKitActionError" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKKitActionError.java:L9 | neighbors=[PKKitActionError.java, PKBaseError, .PKKitActionError(), .sendMessage()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-050.json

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
