# Node Description Batch 90 of 206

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

- "hotbar_hotbarmanager_hotbarmanager_registerhotbaritem": ".registerHotbarItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L72 | neighbors=[HotbarManager, .onEnable()]
- "hotbar_hotbarmanager_hotbarmanager_removeitems": ".removeItems()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L104 | neighbors=[HotbarManager, .onDisable()]
- "hotbar_playerhider_playerhider_giveitem": ".giveItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/PlayerHider.java:L136 | neighbors=[PlayerHider, .isHiding()]
- "hotbar_playerhider_playerhider_ishiding": ".isHiding()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/PlayerHider.java:L132 | neighbors=[PlayerHider, .giveItem()]
- "hotbar_playerhider_playerhider_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/PlayerHider.java:L101 | neighbors=[PlayerHider, .toggle()]
- "hotbar_playerhider_playerhider_toggle": ".toggle()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/PlayerHider.java:L71 | neighbors=[PlayerHider, .onInteract()]
- "http_apiclient_apiclient_fetchpendingcommands": ".fetchPendingCommands()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L101 | neighbors=[ApiClient, .parseCommandJobs()]
- "http_apiclient_apiclient_fetchpendingcommandssync": ".fetchPendingCommandsSync()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L189 | neighbors=[ApiClient, .parseCommandJobs()]
- "http_apiclient_apiclient_get": ".get()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ApiClient.java:L315 | neighbors=[ApiClient, .parseCommandJobs()]
- "http_bmccoinapiclient_bmccoinapiclient_testconnection": ".testConnection()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L282 | neighbors=[BMCCoinApiClient, .get()]
- "http_connectionpoolmanager_connectionpoolmanager_connectionpoolmanager": ".ConnectionPoolManager()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ConnectionPoolManager.java:L28 | neighbors=[ConnectionPoolManager, .scheduleCleanupTasks()]
- "http_connectionpoolmanager_connectionpoolmanager_schedulecleanuptasks": ".scheduleCleanupTasks()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ConnectionPoolManager.java:L71 | neighbors=[ConnectionPoolManager, .ConnectionPoolManager()]
- "http_enhancedapiclient_heartbeatrequest": "HeartbeatRequest" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/http/EnhancedApiClient.java:L130 | neighbors=[EnhancedApiClient.java, .HeartbeatRequest()]
- "ignoremanager": "IgnoreManager" | kind=code-symbol | neighbors=[BharatMCSocial.java, BharatMCSocial]
- "impl_twofactorcommand_twofactorcommand_resolvesecret": ".resolveSecret()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L114 | neighbors=[TwoFactorCommand, .executeCommand()]
- "impl_twofactorcommand_twofactorcommand_sendfallbackqr": ".sendFallbackQR()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L118 | neighbors=[TwoFactorCommand, .executeCommand()]
- "integrations_kitintegrationmanager_kitintegrationmanager_isinventoryfull": ".isInventoryFull()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L58 | neighbors=[KitIntegrationManager, .giveKit()]
- "integrations_kitintegrationmanager_kitresult_fail": ".fail()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L74 | neighbors=[.giveKit(), KitResult]
- "integrations_kitintegrationmanager_kitresult_fallback": ".fallback()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L75 | neighbors=[.giveKit(), KitResult]
- "integrations_kitintegrationmanager_kitresult_success": ".success()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L73 | neighbors=[.giveKit(), KitResult]
- "integrations_kitscanner_kitscanner": "KitScanner" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitScanner.java:L17 | neighbors=[KitScanner.java, .serializeItems()]
- "integrations_kitsyncmanager_kitsyncmanager_getproductname": ".getProductName()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L271 | neighbors=[KitSyncManager, .sendToBackend()]
- "integrations_kitsyncmanager_kitsyncmanager_linkkit": ".linkKit()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L64 | neighbors=[KitSyncManager, .saveLinks()]
- "integrations_kitsyncmanager_kitsyncmanager_loadlinks": ".loadLinks()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L45 | neighbors=[KitSyncManager, .KitSyncManager()]
- "integrations_kitsyncmanager_kitsyncmanager_refreshproducts": ".refreshProducts()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L254 | neighbors=[KitSyncManager, .fetchProducts()]
- "integrations_kitsyncmanager_kitsyncmanager_removeslotoverride": ".removeSlotOverride()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L93 | neighbors=[KitSyncManager, .saveLinks()]
- "integrations_kitsyncmanager_kitsyncmanager_setslotoverride": ".setSlotOverride()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L85 | neighbors=[KitSyncManager, .saveLinks()]
- "integrations_kitsyncmanager_kitsyncmanager_unlinkkit": ".unlinkKit()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L72 | neighbors=[KitSyncManager, .saveLinks()]
- "internal_genericcallback": "GenericCallback.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GenericCallback.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, GenericCallback]
- "internal_genericcallback_genericcallback": "GenericCallback" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GenericCallback.java:L3 | neighbors=[GenericCallback.java, .onDone()]
- "internal_givekitinstructions": "GiveKitInstructions.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, GiveKitInstructions]
- "internal_kitposition": "KitPosition.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitPosition.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitPosition]
- "internal_kitvariable": "KitVariable.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitVariable.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitVariable]
- "internal_playerkitsmessageresult": "PlayerKitsMessageResult.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, PlayerKitsMessageResult]
- "internal_simplecallback": "SimpleCallback.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/SimpleCallback.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, SimpleCallback]
- "internal_simplecallback_simplecallback": "SimpleCallback" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/SimpleCallback.java:L3 | neighbors=[SimpleCallback.java, .onDone()]
- "internal_updatecheckerresult": "UpdateCheckerResult.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, UpdateCheckerResult]
- "inventory_clickaction_clickaction": "ClickAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/ClickAction.java:L5 | neighbors=[ClickAction.java, .execute()]
- "inventory_inventorybuilder_inventorybuilder_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryBuilder.java:L44 | neighbors=[InventoryBuilder, .setItem()]
- "inventory_inventorybuilder_inventorybuilder_setitem": ".setItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryBuilder.java:L31 | neighbors=[InventoryBuilder, .getInventory()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-089.json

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
