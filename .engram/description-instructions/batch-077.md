# Node Description Batch 78 of 118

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

- "error_errorhandler_errorhandler_clearerrorstats": ".clearErrorStats()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L165 | neighbors=[ErrorHandler]
- "error_errorhandler_errorhandler_errorhandler": ".ErrorHandler()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L55 | neighbors=[ErrorHandler]
- "error_errorhandler_errorhandler_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L63 | neighbors=[ErrorHandler]
- "error_errorhandler_errorseverity": "ErrorSeverity()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L46 | neighbors=[ErrorHandler.java]
- "error_errorhandler_errorstats_getlasterror": ".getLastError()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L202 | neighbors=[ErrorStats]
- "errorstats": "ErrorStats" | kind=code-symbol | neighbors=[ErrorHandler]
- "events_playerauthsuccessevent_playerauthsuccessevent_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerAuthSuccessEvent.java:L16 | neighbors=[PlayerAuthSuccessEvent]
- "events_playerauthsuccessevent_playerauthsuccessevent_playerauthsuccessevent": ".PlayerAuthSuccessEvent()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerAuthSuccessEvent.java:L12 | neighbors=[PlayerAuthSuccessEvent]
- "events_playerlogoutevent_playerlogoutevent_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L15 | neighbors=[PlayerLogoutEvent]
- "events_playerlogoutevent_playerlogoutevent_playerlogoutevent": ".PlayerLogoutEvent()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L11 | neighbors=[PlayerLogoutEvent]
- "events_playerregisterevent_playerregisterevent_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L15 | neighbors=[PlayerRegisterEvent]
- "events_playerregisterevent_playerregisterevent_playerregisterevent": ".PlayerRegisterEvent()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L11 | neighbors=[PlayerRegisterEvent]
- "excellentcrateshook": "ExcellentCratesHook" | kind=code-symbol | neighbors=[BharatSync]
- "exception": "Exception" | kind=code-symbol | neighbors=[ApiException]
- "exceptions_apiexception_apiexception_apiexception": ".ApiException()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L14 | neighbors=[ApiException]
- "exceptions_apiexception_apiexception_geterrordata": ".getErrorData()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L29 | neighbors=[ApiException]
- "exceptions_apiexception_apiexception_geterrormessage": ".getErrorMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L33 | neighbors=[ApiException]
- "exceptions_apiexception_apiexception_getstatuscode": ".getStatusCode()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L25 | neighbors=[ApiException]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getcurrentbalance": ".getCurrentBalance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L24 | neighbors=[InsufficientBalanceException]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getplayername": ".getPlayerName()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L20 | neighbors=[InsufficientBalanceException]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getrequestedamount": ".getRequestedAmount()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L28 | neighbors=[InsufficientBalanceException]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_insufficientbalanceexception": ".InsufficientBalanceException()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L12 | neighbors=[InsufficientBalanceException]
- "extract_jsx": "extract_jsx.py" | kind=code-symbol | source=extract_jsx.py:L1 | neighbors=[93f0350 feat(achievements): move achiev…]
- "failedattempt": "FailedAttempt" | kind=code-symbol | neighbors=[SecurityManager]
- "folialib": "FoliaLib" | kind=code-symbol | neighbors=[BharatSync]
- "gui_bountymenuholder_bountymenuholder_bountymenuholder": ".BountyMenuHolder()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L11 | neighbors=[BountyMenuHolder]
- "gui_bountymenuholder_bountymenuholder_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L28 | neighbors=[BountyMenuHolder]
- "gui_bountymenuholder_bountymenuholder_page": ".page()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L20 | neighbors=[BountyMenuHolder]
- "gui_bountymenuholder_bountymenuholder_setinventory": ".setInventory()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L24 | neighbors=[BountyMenuHolder]
- "gui_bountymenuholder_bountymenuholder_type": ".type()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L16 | neighbors=[BountyMenuHolder]
- "gui_coinflipholder_coinflipholder_bind": ".bind()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L44 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_coinflipholder": ".CoinFlipHolder()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L17 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_getboundcoinflip": ".getBoundCoinFlip()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L48 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_getcoinflipid": ".getCoinFlipId()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L40 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L23 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_getpage": ".getPage()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L36 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_gettype": ".getType()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L32 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_setinventory": ".setInventory()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L28 | neighbors=[CoinFlipHolder]
- "gui_guimanager_guimanager_closeall": ".closeAll()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L171 | neighbors=[GuiManager]
- "gui_guimanager_guimanager_currentviewers": ".currentViewers()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L227 | neighbors=[GuiManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-077.json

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
