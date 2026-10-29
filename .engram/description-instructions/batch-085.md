# Node Description Batch 86 of 206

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

- "error_errorhandler_errorhandler_getstacktrace": ".getStackTrace()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L173 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorhandler_handleconfigurationerror": ".handleConfigurationError()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L107 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorhandler_handlenetworkerror": ".handleNetworkError()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L114 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorhandler_handleperformanceerror": ".handlePerformanceError()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L135 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorhandler_handlesecurityerror": ".handleSecurityError()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L128 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorhandler_handleunknownerror": ".handleUnknownError()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L142 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorhandler_handlevalidationerror": ".handleValidationError()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L121 | neighbors=[ErrorHandler, .handleError()]
- "error_errorhandler_errorstats_getcount": ".getCount()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L198 | neighbors=[.getErrorStats(), ErrorStats]
- "error_errorhandler_errorstats_getlasterrortime": ".getLastErrorTime()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L206 | neighbors=[.getErrorStats(), ErrorStats]
- "error_errorhandler_errorstats_incrementcount": ".incrementCount()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L189 | neighbors=[.handleError(), ErrorStats]
- "error_errorhandler_errorstats_setlasterror": ".setLastError()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L194 | neighbors=[.handleError(), ErrorStats]
- "error_errorhandler_getdescription": "getDescription()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L32 | neighbors=[ErrorHandler.java, .handleError()]
- "event": "Event" | kind=code-symbol | neighbors=[PlayerAuthenticatedEvent.java, PlayerAuthenticatedEvent]
- "eventloopgroup": "EventLoopGroup" | kind=code-symbol | neighbors=[EmbeddedAuthServer.java, EmbeddedAuthServer]
- "excellentcrateshook": "ExcellentCratesHook" | kind=code-symbol | neighbors=[BharatCore, BharatSync]
- "exceptions_apiexception_apiexception_getcurrentbalance": ".getCurrentBalance()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L50 | neighbors=[ApiException, .getUserFriendlyMessage()]
- "exceptions_apiexception_apiexception_getrequestedamount": ".getRequestedAmount()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L60 | neighbors=[ApiException, .getUserFriendlyMessage()]
- "exceptions_apiexception_apiexception_isinsufficientbalance": ".isInsufficientBalance()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L40 | neighbors=[ApiException, .getUserFriendlyMessage()]
- "exceptions_insufficientbalanceexception": "InsufficientBalanceException.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, InsufficientBalanceException]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getshortfall": ".getShortfall()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L32 | neighbors=[InsufficientBalanceException, .getUserFriendlyMessage()]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getuserfriendlymessage": ".getUserFriendlyMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L36 | neighbors=[InsufficientBalanceException, .getShortfall()]
- "fastboard": "FastBoard" | kind=code-symbol | neighbors=[ScoreboardManager.java, ScoreboardManager]
- "ffa_bountymanager_bountyentry": "BountyEntry" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L111 | neighbors=[BountyManager.java, .BountyEntry()]
- "ffa_bountymanager_bountymanager_calcreward": ".calcReward()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L107 | neighbors=[BountyManager, .checkAndPlaceBounty()]
- "ffa_bountymanager_bountymanager_checkandplacebounty": ".checkAndPlaceBounty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L33 | neighbors=[BountyManager, .calcReward()]
- "ffa_ffamanager_ffamanager_handledeath": ".handleDeath()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/FFAManager.java:L74 | neighbors=[FFAManager, .resetStreak()]
- "ffa_ffamanager_ffamanager_resetstreak": ".resetStreak()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/FFAManager.java:L85 | neighbors=[FFAManager, .handleDeath()]
- "flymanager": "FlyManager" | kind=code-symbol | neighbors=[BharatCore, FlyCommand.java]
- "gamemode_gamemodecommand_gamemodecommand_gamemode": ".gamemode()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/GamemodeCommand.java:L23 | neighbors=[GamemodeCommand, .getGamemode()]
- "gamemode_gamemodecommand_gamemodecommand_getgamemode": ".getGamemode()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/GamemodeCommand.java:L82 | neighbors=[GamemodeCommand, .gamemode()]
- "gui_blackmarketgui_blackmarketgui_blackmarketgui": ".BlackMarketGUI()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/gui/BlackMarketGUI.java:L32 | neighbors=[BlackMarketGUI, .render()]
- "gui_blackmarketgui_blackmarketgui_onclick": ".onClick()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/gui/BlackMarketGUI.java:L106 | neighbors=[BlackMarketGUI, .render()]
- "gui_chatcolormenu_chatcolormenu_hasanyunlocks": ".hasAnyUnlocks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ChatColorMenu.java:L51 | neighbors=[ChatColorMenu, .ChatColorMenu()]
- "gui_chatcolormenu_chatcolormenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ChatColorMenu.java:L343 | neighbors=[ChatColorMenu, .openBedrockForm()]
- "gui_chatcolormenu_chatcolormenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ChatColorMenu.java:L351 | neighbors=[ChatColorMenu, .open()]
- "gui_chatcolormenu_chatcolormenu_populateitems": ".populateItems()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ChatColorMenu.java:L79 | neighbors=[ChatColorMenu, .ChatColorMenu()]
- "gui_confirmcancelmenu_confirmcancelmenu_confirmcancelmenu": ".ConfirmCancelMenu()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmCancelMenu.java:L23 | neighbors=[ConfirmCancelMenu, .buildGui()]
- "gui_confirmcancelmenu_confirmcancelmenu_makebutton": ".makeButton()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmCancelMenu.java:L124 | neighbors=[ConfirmCancelMenu, .buildGui()]
- "gui_confirmcancelmenu_confirmcancelmenu_makeglass": ".makeGlass()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmCancelMenu.java:L133 | neighbors=[ConfirmCancelMenu, .buildGui()]
- "gui_confirmcancelmenu_confirmcancelmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmCancelMenu.java:L29 | neighbors=[ConfirmCancelMenu, .openBedrockForm()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-085.json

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
