# Node Description Batch 37 of 118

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

- "gui_guitype": "GuiType.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiType.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "hooks_bharatcorehook_bharatcorehook_setup": ".setup()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L25 | neighbors=[BharatCoreHook, .BharatCoreHook(), .isEnabled()]
- "hooks_excellentcrateshook_excellentcrateshook_initialize": ".initialize()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L39 | neighbors=[ExcellentCratesHook, .ExcellentCratesHook(), .isEnabled()]
- "hooks_playerkits2hook_playerkits2hook_getkitnames": ".getKitNames()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L96 | neighbors=[PlayerKits2Hook, .getKitItems(), .isEnabled()]
- "hooks_playerkits2hook_playerkits2hook_initialize": ".initialize()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L45 | neighbors=[PlayerKits2Hook, .isEnabled(), .PlayerKits2Hook()]
- "http_bmccoinapiclient_bmccoinapiclient_getasync": ".getAsync()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L144 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint()]
- "http_bmccoinapiclient_bmccoinapiclient_post": ".post()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L191 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint()]
- "http_bmccoinapiclient_bmccoinapiclient_postasync": ".postAsync()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L235 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint()]
- "impl_twofactorcommand_twofactorcommand_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L40 | neighbors=[TwoFactorCommand, .resolveSecret(), .sendFallbackQR()]
- "integrations_kitsyncmanager_kitsyncmanager_fetchproducts": ".fetchProducts()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L213 | neighbors=[KitSyncManager, .KitSyncManager(), .refreshProducts()]
- "integrations_kitsyncmanager_kitsyncmanager_sendtobackend": ".sendToBackend()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L181 | neighbors=[KitSyncManager, .getProductName(), .syncKit()]
- "integrations_kitsyncmanager_kitsyncmanager_startautosynctask": ".startAutoSyncTask()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L171 | neighbors=[KitSyncManager, .KitSyncManager(), .syncKit()]
- "integrations_kitsyncmanager_kitsyncmanager_synckit": ".syncKit()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L115 | neighbors=[KitSyncManager, .startAutoSyncTask(), .sendToBackend()]
- "internal_genericcallback": "GenericCallback.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GenericCallback.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, GenericCallback, e77f6ba Permanent backup of BharatMC V5…]
- "internal_givekitinstructions": "GiveKitInstructions.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, GiveKitInstructions, e77f6ba Permanent backup of BharatMC V5…]
- "internal_kitposition": "KitPosition.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitPosition.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitPosition, e77f6ba Permanent backup of BharatMC V5…]
- "internal_kitvariable": "KitVariable.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitVariable.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitVariable, e77f6ba Permanent backup of BharatMC V5…]
- "internal_playerkitsmessageresult": "PlayerKitsMessageResult.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, PlayerKitsMessageResult, e77f6ba Permanent backup of BharatMC V5…]
- "internal_simplecallback": "SimpleCallback.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/SimpleCallback.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, SimpleCallback, e77f6ba Permanent backup of BharatMC V5…]
- "internal_updatecheckerresult": "UpdateCheckerResult.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, UpdateCheckerResult, e77f6ba Permanent backup of BharatMC V5…]
- "inventory_kitinventory": "KitInventory.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitInventory, e77f6ba Permanent backup of BharatMC V5…]
- "inventorymanager": "InventoryManager" | kind=code-symbol | neighbors=[PlayerKits2, PlayerListener.java, InventoryRequirementsManager]
- "item_kititem_kititem_removeoffhandfromeditinventory": ".removeOffHandFromEditInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L278 | neighbors=[KitItem, .getLore(), .setLore()]
- "item_kititem_kititem_setlore": ".setLore()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L99 | neighbors=[KitItem, .clone(), .removeOffHandFromEditInventory()]
- "item_kititembannerdata": "KitItemBannerData.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBannerData.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItemBannerData, e77f6ba Permanent backup of BharatMC V5…]
- "item_kititembookdata": "KitItemBookData.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItemBookData, e77f6ba Permanent backup of BharatMC V5…]
- "item_kititemcustommodelcomponentdata": "KitItemCustomModelComponentData.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItemCustomModelComponentData, e77f6ba Permanent backup of BharatMC V5…]
- "item_kititemfireworkdata": "KitItemFireworkData.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItemFireworkData, e77f6ba Permanent backup of BharatMC V5…]
- "item_kititempotiondata": "KitItemPotionData.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItemPotionData, e77f6ba Permanent backup of BharatMC V5…]
- "item_kititemskulldata": "KitItemSkullData.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItemSkullData, e77f6ba Permanent backup of BharatMC V5…]
- "item_kititemtrimdata": "KitItemTrimData.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemTrimData.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItemTrimData, e77f6ba Permanent backup of BharatMC V5…]
- "jedispubsub": "JedisPubSub" | kind=code-symbol | neighbors=[RedisManager.java, RedisSyncManager.java, RedisSyncManager]
- "jobs_commandjobmanager_commandjobmanager_cleanupoldjobs": ".cleanupOldJobs()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1046 | neighbors=[CommandJobManager, .forceCleanup(), .performCleanupIfNeeded()]
- "jobs_commandjobmanager_commandjobmanager_executecommandonserver": ".executeCommandOnServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L427 | neighbors=[CommandJobManager, .executeCommand(), .routeBroadcastToAllServers()]
- "jobs_commandjobmanager_commandjobmanager_forcecleanup": ".forceCleanup()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1101 | neighbors=[CommandJobManager, .cleanupOldJobs(), .cleanupOldOfflineJobs()]
- "jobs_commandjobmanager_commandjobmanager_handlebroadcastcommand": ".handleBroadcastCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1242 | neighbors=[CommandJobManager, .executeCommand(), .handleDonorAnnouncementCommand()]
- "jobs_commandjobmanager_commandjobmanager_handledonorannouncementcommand": ".handleDonorAnnouncementCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1182 | neighbors=[CommandJobManager, .executeCommand(), .handleBroadcastCommand()]
- "jobs_commandjobmanager_commandjobmanager_handleexecutionfailure": ".handleExecutionFailure()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L839 | neighbors=[CommandJobManager, .executeCommand(), .isVoteCommand()]
- "jobs_commandjobmanager_commandjobmanager_handleofflineplayer": ".handleOfflinePlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L329 | neighbors=[CommandJobManager, .isVoteCommand(), .processCommandJob()]
- "jobs_commandjobmanager_commandjobmanager_processdonorannouncement": ".processDonorAnnouncement()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L741 | neighbors=[CommandJobManager, .processBroadcastAnnouncement(), .processBroadcastEvent()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-036.json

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
