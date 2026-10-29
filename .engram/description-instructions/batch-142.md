# Node Description Batch 143 of 206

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

- "events_playerauthsuccessevent_playerauthsuccessevent_playerauthsuccessevent": ".PlayerAuthSuccessEvent()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerAuthSuccessEvent.java:L12 | neighbors=[PlayerAuthSuccessEvent]
- "events_playerlogoutevent_playerlogoutevent_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L15 | neighbors=[PlayerLogoutEvent]
- "events_playerlogoutevent_playerlogoutevent_playerlogoutevent": ".PlayerLogoutEvent()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L11 | neighbors=[PlayerLogoutEvent]
- "events_playerregisterevent_playerregisterevent_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L15 | neighbors=[PlayerRegisterEvent]
- "events_playerregisterevent_playerregisterevent_playerregisterevent": ".PlayerRegisterEvent()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L11 | neighbors=[PlayerRegisterEvent]
- "exception": "Exception" | kind=code-symbol | neighbors=[ApiException]
- "exceptions_apiexception_apiexception_apiexception": ".ApiException()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L14 | neighbors=[ApiException]
- "exceptions_apiexception_apiexception_geterrordata": ".getErrorData()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L29 | neighbors=[ApiException]
- "exceptions_apiexception_apiexception_geterrormessage": ".getErrorMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L33 | neighbors=[ApiException]
- "exceptions_apiexception_apiexception_getstatuscode": ".getStatusCode()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L25 | neighbors=[ApiException]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getcurrentbalance": ".getCurrentBalance()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L24 | neighbors=[InsufficientBalanceException]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getplayername": ".getPlayerName()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L20 | neighbors=[InsufficientBalanceException]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getrequestedamount": ".getRequestedAmount()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L28 | neighbors=[InsufficientBalanceException]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_insufficientbalanceexception": ".InsufficientBalanceException()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L12 | neighbors=[InsufficientBalanceException]
- "failedattempt": "FailedAttempt" | kind=code-symbol | neighbors=[SecurityManager]
- "ffa_bountymanager_bountyentry_bountyentry": ".BountyEntry()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L116 | neighbors=[BountyEntry]
- "ffa_bountymanager_bountymanager_bountymanager": ".BountyManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L28 | neighbors=[BountyManager]
- "ffa_bountymanager_bountymanager_clearbounty": ".clearBounty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L84 | neighbors=[BountyManager]
- "ffa_bountymanager_bountymanager_getactivebounties": ".getActiveBounties()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L103 | neighbors=[BountyManager]
- "ffa_bountymanager_bountymanager_getbounty": ".getBounty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L99 | neighbors=[BountyManager]
- "ffa_bountymanager_bountymanager_hasbounty": ".hasBounty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L95 | neighbors=[BountyManager]
- "ffa_bountymanager_bountymanager_processbountykill": ".processBountyKill()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L60 | neighbors=[BountyManager]
- "ffa_ffamanager_ffamanager_ffamanager": ".FFAManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/FFAManager.java:L16 | neighbors=[FFAManager]
- "ffa_ffamanager_ffamanager_getstreak": ".getStreak()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/FFAManager.java:L89 | neighbors=[FFAManager]
- "ffa_ffamanager_ffamanager_handlejoin": ".handleJoin()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/FFAManager.java:L40 | neighbors=[FFAManager]
- "ffa_ffamanager_ffamanager_incrementstreak": ".incrementStreak()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/FFAManager.java:L58 | neighbors=[FFAManager]
- "ffa_ffamanager_ffamanager_joinffa": ".joinFFA()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/FFAManager.java:L20 | neighbors=[FFAManager]
- "ffamanager": "FFAManager" | kind=code-symbol | neighbors=[BharatPVP]
- "flightstate": "FlightState" | kind=code-symbol | neighbors=[PearlPedalHandler]
- "folialib": "FoliaLib" | kind=code-symbol | neighbors=[BharatSync]
- "freezemanager": "FreezeManager" | kind=code-symbol | neighbors=[BharatCore]
- "gamemode_adventurecommand_adventurecommand_adventure": ".adventure()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/AdventureCommand.java:L19 | neighbors=[AdventureCommand]
- "gamemode_adventurecommand_adventurecommand_adventurecommand": ".AdventureCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/AdventureCommand.java:L16 | neighbors=[AdventureCommand]
- "gamemode_creativecommand_creativecommand_creative": ".creative()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/CreativeCommand.java:L19 | neighbors=[CreativeCommand]
- "gamemode_creativecommand_creativecommand_creativecommand": ".CreativeCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/CreativeCommand.java:L16 | neighbors=[CreativeCommand]
- "gamemode_gamemodecommand_gamemodecommand_gamemodecommand": ".GamemodeCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/GamemodeCommand.java:L20 | neighbors=[GamemodeCommand]
- "gamemode_gamemodecommand_gamemodecommand_tabcomplete": ".tabComplete()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/GamemodeCommand.java:L95 | neighbors=[GamemodeCommand]
- "gamemode_spectatorcommand_spectatorcommand_spectator": ".spectator()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/SpectatorCommand.java:L19 | neighbors=[SpectatorCommand]
- "gamemode_spectatorcommand_spectatorcommand_spectatorcommand": ".SpectatorCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/SpectatorCommand.java:L16 | neighbors=[SpectatorCommand]
- "gamemode_survivalcommand_survivalcommand_survival": ".survival()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/SurvivalCommand.java:L19 | neighbors=[SurvivalCommand]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-142.json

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
