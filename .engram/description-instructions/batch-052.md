# Node Description Batch 53 of 118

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

- "error_errorhandler_errorhandler_handleperformanceerror": ".handlePerformanceError()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L135 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorhandler_handlesecurityerror": ".handleSecurityError()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L128 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorhandler_handleunknownerror": ".handleUnknownError()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L142 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorhandler_handlevalidationerror": ".handleValidationError()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L121 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorstats_getcount": ".getCount()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L198 | neighbors=[.getErrorStats(), ErrorStats]
- "error_errorhandler_errorstats_getlasterrortime": ".getLastErrorTime()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L206 | neighbors=[.getErrorStats(), ErrorStats]
- "error_errorhandler_errorstats_incrementcount": ".incrementCount()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L189 | neighbors=[.handleError(), ErrorStats]
- "error_errorhandler_errorstats_setlasterror": ".setLastError()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L194 | neighbors=[.handleError(), ErrorStats]
- "error_errorhandler_getdescription": "getDescription()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L32 | neighbors=[ErrorHandler.java, .handleError()]
- "eventloopgroup": "EventLoopGroup" | kind=code-symbol | neighbors=[EmbeddedAuthServer.java, EmbeddedAuthServer]
- "exceptions_apiexception_apiexception_getcurrentbalance": ".getCurrentBalance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L50 | neighbors=[ApiException, .getUserFriendlyMessage()]
- "exceptions_apiexception_apiexception_getrequestedamount": ".getRequestedAmount()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L60 | neighbors=[ApiException, .getUserFriendlyMessage()]
- "exceptions_apiexception_apiexception_isinsufficientbalance": ".isInsufficientBalance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L40 | neighbors=[ApiException, .getUserFriendlyMessage()]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getshortfall": ".getShortfall()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L32 | neighbors=[InsufficientBalanceException, .getUserFriendlyMessage()]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getuserfriendlymessage": ".getUserFriendlyMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L36 | neighbors=[InsufficientBalanceException, .getShortfall()]
- "gui_guimanager_guimanager_material": ".material()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L302 | neighbors=[GuiManager, .decorate()]
- "gui_guimanager_guimanager_openbedrockbounties": ".openBedrockBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L363 | neighbors=[GuiManager, .openBounties()]
- "gui_guimanager_guimanager_openbedrockhistory": ".openBedrockHistory()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L453 | neighbors=[GuiManager, .openHistory()]
- "gui_guimanager_guimanager_openbedrockhunters": ".openBedrockHunters()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L423 | neighbors=[GuiManager, .openHunters()]
- "gui_guimanager_guimanager_openbedrockstats": ".openBedrockStats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L483 | neighbors=[GuiManager, .openStats()]
- "gui_guimanager_guimanager_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L285 | neighbors=[GuiManager, .openMain()]
- "gui_guimanager_guimanager_startanimation": ".startAnimation()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L114 | neighbors=[GuiManager, .createAnimationInventory()]
- "gui_guimanager_guimanager_wantedstars": ".wantedStars()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L307 | neighbors=[GuiManager, .wantedLabel()]
- "gui_menutype": "MenuType.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/MenuType.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "guitype": "GuiType" | kind=code-symbol | neighbors=[CoinFlipHolder, GuiListener.java]
- "hooks_bharatcorehook_bharatcorehook_bharatcorehook": ".BharatCoreHook()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L19 | neighbors=[BharatCoreHook, .setup()]
- "hooks_bharatcorehook_bharatcorehook_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L47 | neighbors=[BharatCoreHook, .setup()]
- "hooks_excellentcrateshook_excellentcrateshook_excellentcrateshook": ".ExcellentCratesHook()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L33 | neighbors=[ExcellentCratesHook, .initialize()]
- "hooks_excellentcrateshook_excellentcrateshook_givekey": ".giveKey()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L120 | neighbors=[ExcellentCratesHook, .giveKeyOffline()]
- "hooks_excellentcrateshook_excellentcrateshook_givekeyoffline": ".giveKeyOffline()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L141 | neighbors=[ExcellentCratesHook, .giveKey()]
- "hooks_excellentcrateshook_excellentcrateshook_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L89 | neighbors=[ExcellentCratesHook, .initialize()]
- "hooks_playerkits2hook_playerkits2hook_givekit": ".giveKit()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L262 | neighbors=[PlayerKits2Hook, .isEnabled()]
- "hooks_playerkits2hook_playerkits2hook_playerkits2hook": ".PlayerKits2Hook()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L39 | neighbors=[PlayerKits2Hook, .initialize()]
- "hooks_playerkits2hook_playerkits2hook_reconstructfromkititem": ".reconstructFromKitItem()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L209 | neighbors=[PlayerKits2Hook, .getKitItems()]
- "http_apiclient_apiclient_fetchpendingcommands": ".fetchPendingCommands()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L101 | neighbors=[ApiClient, .parseCommandJobs()]
- "http_apiclient_apiclient_fetchpendingcommandssync": ".fetchPendingCommandsSync()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L189 | neighbors=[ApiClient, .parseCommandJobs()]
- "http_apiclient_apiclient_get": ".get()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ApiClient.java:L315 | neighbors=[ApiClient, .parseCommandJobs()]
- "http_bmccoinapiclient_bmccoinapiclient_testconnection": ".testConnection()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L282 | neighbors=[BMCCoinApiClient, .get()]
- "http_connectionpoolmanager_connectionpoolmanager_connectionpoolmanager": ".ConnectionPoolManager()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ConnectionPoolManager.java:L28 | neighbors=[ConnectionPoolManager, .scheduleCleanupTasks()]
- "http_connectionpoolmanager_connectionpoolmanager_schedulecleanuptasks": ".scheduleCleanupTasks()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ConnectionPoolManager.java:L71 | neighbors=[ConnectionPoolManager, .ConnectionPoolManager()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-052.json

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
