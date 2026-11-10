# Node Description Batch 55 of 120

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

- "exceptions_apiexception_apiexception_getcurrentbalance": ".getCurrentBalance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L50 | neighbors=[ApiException, .getUserFriendlyMessage()]
- "exceptions_apiexception_apiexception_getrequestedamount": ".getRequestedAmount()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L60 | neighbors=[ApiException, .getUserFriendlyMessage()]
- "exceptions_apiexception_apiexception_isinsufficientbalance": ".isInsufficientBalance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L40 | neighbors=[ApiException, .getUserFriendlyMessage()]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getshortfall": ".getShortfall()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L32 | neighbors=[InsufficientBalanceException, .getUserFriendlyMessage()]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception_getuserfriendlymessage": ".getUserFriendlyMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L36 | neighbors=[InsufficientBalanceException, .getShortfall()]
- "gui_guimanager_guimanager_material": ".material()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L340 | neighbors=[GuiManager, .decorate()]
- "gui_guimanager_guimanager_openbedrockbounties": ".openBedrockBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L403 | neighbors=[GuiManager, .openBounties()]
- "gui_guimanager_guimanager_openbedrockhistory": ".openBedrockHistory()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L493 | neighbors=[GuiManager, .openHistory()]
- "gui_guimanager_guimanager_openbedrockhunters": ".openBedrockHunters()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L463 | neighbors=[GuiManager, .openHunters()]
- "gui_guimanager_guimanager_openbedrockselfbounty": ".openBedrockSelfBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L536 | neighbors=[GuiManager, .openBedrockMain()]
- "gui_guimanager_guimanager_openbedrockstats": ".openBedrockStats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L523 | neighbors=[GuiManager, .openStats()]
- "gui_guimanager_guimanager_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L285 | neighbors=[GuiManager, .openMain()]
- "gui_guimanager_guimanager_startanimation": ".startAnimation()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L114 | neighbors=[GuiManager, .createAnimationInventory()]
- "gui_guimanager_guimanager_wantedstars": ".wantedStars()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L345 | neighbors=[GuiManager, .wantedLabel()]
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
- "http_enhancedapiclient_heartbeatrequest": "HeartbeatRequest" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/http/EnhancedApiClient.java:L130 | neighbors=[EnhancedApiClient.java, .HeartbeatRequest()]
- "ignoremanager": "IgnoreManager" | kind=code-symbol | neighbors=[BharatMCSocial.java, BharatMCSocial]
- "impl_twofactorcommand_twofactorcommand_resolvesecret": ".resolveSecret()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L114 | neighbors=[TwoFactorCommand, .executeCommand()]
- "impl_twofactorcommand_twofactorcommand_sendfallbackqr": ".sendFallbackQR()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L118 | neighbors=[TwoFactorCommand, .executeCommand()]
- "inetaddress": "InetAddress" | kind=code-symbol | neighbors=[AntiVpnManager.java, CidrRange]
- "integrations_kitintegrationmanager_kitintegrationmanager_isinventoryfull": ".isInventoryFull()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L58 | neighbors=[KitIntegrationManager, .giveKit()]
- "integrations_kitintegrationmanager_kitresult_fail": ".fail()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L74 | neighbors=[.giveKit(), KitResult]
- "integrations_kitintegrationmanager_kitresult_fallback": ".fallback()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L75 | neighbors=[.giveKit(), KitResult]
- "integrations_kitintegrationmanager_kitresult_success": ".success()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L73 | neighbors=[.giveKit(), KitResult]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-054.json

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
