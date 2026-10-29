# Node Description Batch 46 of 206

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

- "http_bmccoinapiclient_bmccoinapiclient_get": ".get()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L85 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint(), .testConnection()]
- "impl_crackedcommand_crackedcommand": "CrackedCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/CrackedCommand.java:L8 | neighbors=[CrackedCommand.java, BaseAuthCommand, .CrackedCommand(), .executeCommand()]
- "impl_logincommand_logincommand": "LoginCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LoginCommand.java:L9 | neighbors=[LoginCommand.java, BaseAuthCommand, .executeCommand(), .LoginCommand()]
- "impl_logoutcommand_logoutcommand": "LogoutCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LogoutCommand.java:L8 | neighbors=[LogoutCommand.java, BaseAuthCommand, .executeCommand(), .LogoutCommand()]
- "impl_registercommand_registercommand": "RegisterCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/RegisterCommand.java:L10 | neighbors=[RegisterCommand.java, BaseAuthCommand, .executeCommand(), .RegisterCommand()]
- "impl_supportcommand": "SupportCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/SupportCommand.java:L1 | neighbors=[b420254 Fix 1.21.11 Auth-Limbo visual p…, SupportCommand, Player, SimpleCommand]
- "impl_unregistercommand_unregistercommand": "UnregisterCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/UnregisterCommand.java:L9 | neighbors=[UnregisterCommand.java, BaseAuthCommand, .executeCommand(), .UnregisterCommand()]
- "integration_luckpermshook": "LuckPermsHook.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/integration/LuckPermsHook.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, LuckPermsHook, Player]
- "integrations_kitsyncmanager_kitsyncmanager_kitsyncmanager": ".KitSyncManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L34 | neighbors=[KitSyncManager, .fetchProducts(), .loadLinks(), .startAutoSyncTask()]
- "inventory_abstractinventory_abstractinventory_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L87 | neighbors=[AbstractInventory, .onTick(), .openInventory(), .refreshInventory()]
- "inventory_abstractinventory_abstractinventory_refreshinventory": ".refreshInventory()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L97 | neighbors=[AbstractInventory, .onTick(), .openInventory(), .getInventory()]
- "inventory_inventorylistener_inventorylistener": "InventoryListener" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryListener.java:L12 | neighbors=[InventoryListener.java, .onInventoryClick(), .onInventoryDrag(), Listener]
- "inventory_inventoryplayer": "InventoryPlayer.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, InventoryPlayer, ItemStack, Player]
- "inventory_inventorytask": "InventoryTask.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryTask.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, InventoryTask, Player]
- "items_customitem_customitem": "CustomItem" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/items/CustomItem.java:L11 | neighbors=[CustomItem.java, HotbarItem, .CustomItem(), .onInteract()]
- "items_customitemservice_customitemservice_createtool": ".createTool()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L55 | neighbors=[CustomItemService, .applyConfiguredEnchantments(), .material(), .refreshLore()]
- "jailmanager": "JailManager" | kind=code-symbol | neighbors=[BharatCore, JailCommands.java, JailMenu.java, JailListener.java]
- "jedispubsub": "JedisPubSub" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager.java, RedisSyncManager.java, RedisSyncManager]
- "jobs_commandjob": "CommandJob.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L1 | neighbors=[67bc0ce feat: implement force_execute f…, e77f6ba Permanent backup of BharatMC V5…, CommandJob, JsonObject]
- "jobs_commandjobmanager_commandjobmanager_buildsuccessmessagekey": ".buildSuccessMessageKey()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1201 | neighbors=[CommandJobManager, .extractVoteId(), .handleExecutionSuccess(), .onPlayerJoin()]
- "jobs_commandjobmanager_commandjobmanager_checkpendingcommandsforplayer": ".checkPendingCommandsForPlayer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L894 | neighbors=[CommandJobManager, .processCommandJob(), .onPlayerJoin(), .onServerSwitch()]
- "jobs_commandjobmanager_commandjobmanager_fetchandprocessjobs": ".fetchAndProcessJobs()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L73 | neighbors=[CommandJobManager, .getOnlinePlayersData(), .performCleanupIfNeeded(), .processCommandJob()]
- "jobs_commandjobmanager_commandjobmanager_findplayerwithvariations": ".findPlayerWithVariations()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L332 | neighbors=[CommandJobManager, .executeCommand(), .onServerSwitch(), .processCommandJob()]
- "jobs_commandjobmanager_commandjobmanager_handleexecutionsuccess": ".handleExecutionSuccess()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L659 | neighbors=[CommandJobManager, .executeCommand(), .buildSuccessMessageKey(), .isVoteCommand()]
- "jobs_commandjobmanager_commandjobmanager_performcleanupifneeded": ".performCleanupIfNeeded()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1034 | neighbors=[CommandJobManager, .fetchAndProcessJobs(), .cleanupOldJobs(), .cleanupOldOfflineJobs()]
- "jobs_commandjobmanager_commandjobmanager_processbroadcastevent": ".processBroadcastEvent()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L589 | neighbors=[CommandJobManager, .processDonorAnnouncement(), .processPurchaseCompleted(), .routeBroadcastToRegisteredServers()]
- "jobs_commandjobmanager_commandjobmanager_routebroadcasttoregisteredservers": ".routeBroadcastToRegisteredServers()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L660 | neighbors=[CommandJobManager, .processBroadcastAnnouncement(), .processBroadcastEvent(), .sendBroadcastMessageToServer()]
- "kb_knockbackmanager": "KnockbackManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kb/KnockbackManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, KnockbackManager, Player]
- "kititemmanager": "KitItemManager" | kind=code-symbol | neighbors=[PlayerKits2, InventoryConfigManager.java, KitsConfigManager.java, InventoryEditKitItemsManager.java]
- "kits_kitmanager_kitmanager_applydefaultarmor": ".applyDefaultArmor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L137 | neighbors=[KitManager, .createUnbreakable(), .applyKit(), .applyNodebuff()]
- "kits_kitmanager_kitmanager_applynodebuff": ".applyNodebuff()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L156 | neighbors=[KitManager, .applyKit(), .applyDefaultArmor(), .createUnbreakable()]
- "kits_playerkits2hook_playerkits2hook_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/PlayerKits2Hook.java:L70 | neighbors=[PlayerKits2Hook, .getKitNames(), .giveKit(), .initialize()]
- "lamp": "Lamp" | kind=code-symbol | neighbors=[BharatCore.java, BharatCore, BharatPolice.java, BharatPolice]
- "lang_langmanager": "LangManager.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, LangManager, LegacyComponentSerializer, Logger]
- "langmanager": "LangManager" | kind=code-symbol | neighbors=[BMCOrders.java, BMCOrders, BharatMCSocial.java, BharatMCSocial]
- "listeners_antiexploitlistener_antiexploitlistener_onbookedit": ".onBookEdit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L207 | neighbors=[AntiExploitListener, .handlePunishment(), .isCheckEnabled(), .isGlobalEnabled()]
- "listeners_antiexploitlistener_antiexploitlistener_onentitydamage": ".onEntityDamage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L380 | neighbors=[AntiExploitListener, .handlePunishment(), .isCheckEnabled(), .isGlobalEnabled()]
- "listeners_antiexploitlistener_antiexploitlistener_onplayerinteract": ".onPlayerInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L471 | neighbors=[AntiExploitListener, .handlePunishment(), .isCheckEnabled(), .isGlobalEnabled()]
- "listeners_antiexploitlistener_antiexploitlistener_onsignchange": ".onSignChange()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L239 | neighbors=[AntiExploitListener, .handlePunishment(), .isCheckEnabled(), .isGlobalEnabled()]
- "listeners_arenaadminlistener": "ArenaAdminListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ArenaAdminListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Listener, ArenaAdminListener, Player]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-045.json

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
