# Node Description Batch 61 of 206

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

- "inventory_inventoryitem": "InventoryItem.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryItem.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, InventoryItem, ItemStack]
- "inventory_itemkitinventory": "ItemKitInventory.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ItemKitInventory, KitItem]
- "item_kititem_kititem_removeoffhandfromeditinventory": ".removeOffHandFromEditInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L278 | neighbors=[KitItem, .getLore(), .setLore()]
- "item_kititem_kititem_setlore": ".setLore()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L99 | neighbors=[KitItem, .clone(), .removeOffHandFromEditInventory()]
- "items_customitemservice_customitemservice_applyconfiguredenchantments": ".applyConfiguredEnchantments()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L256 | neighbors=[CustomItemService, .configuredEnchantments(), .createTool()]
- "items_customitemservice_customitemservice_configuredenchantments": ".configuredEnchantments()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L263 | neighbors=[CustomItemService, .applyConfiguredEnchantments(), .enchantmentByName()]
- "items_customitemservice_customitemservice_expireeffects": ".expireEffects()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L194 | neighbors=[CustomItemService, .consumeIfExpired(), .message()]
- "items_customitemservice_customitemservice_getexpiration": ".getExpiration()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L116 | neighbors=[CustomItemService, .isExpired(), .refreshLore()]
- "items_customitemservice_customitemservice_gettooltype": ".getToolType()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L88 | neighbors=[CustomItemService, .isCustomTool(), .refreshLore()]
- "items_customitemservice_customitemservice_isexpired": ".isExpired()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L111 | neighbors=[CustomItemService, .consumeIfExpired(), .getExpiration()]
- "jobs_commandjobmanager_commandjobmanager_cleanupoldjobs": ".cleanupOldJobs()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1046 | neighbors=[CommandJobManager, .forceCleanup(), .performCleanupIfNeeded()]
- "jobs_commandjobmanager_commandjobmanager_executecommandonserver": ".executeCommandOnServer()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L427 | neighbors=[CommandJobManager, .executeCommand(), .routeBroadcastToAllServers()]
- "jobs_commandjobmanager_commandjobmanager_forcecleanup": ".forceCleanup()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1101 | neighbors=[CommandJobManager, .cleanupOldJobs(), .cleanupOldOfflineJobs()]
- "jobs_commandjobmanager_commandjobmanager_handlebroadcastcommand": ".handleBroadcastCommand()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1242 | neighbors=[CommandJobManager, .executeCommand(), .handleDonorAnnouncementCommand()]
- "jobs_commandjobmanager_commandjobmanager_handledonorannouncementcommand": ".handleDonorAnnouncementCommand()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1182 | neighbors=[CommandJobManager, .executeCommand(), .handleBroadcastCommand()]
- "jobs_commandjobmanager_commandjobmanager_handleexecutionfailure": ".handleExecutionFailure()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L839 | neighbors=[CommandJobManager, .executeCommand(), .isVoteCommand()]
- "jobs_commandjobmanager_commandjobmanager_handleofflineplayer": ".handleOfflinePlayer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L329 | neighbors=[CommandJobManager, .isVoteCommand(), .processCommandJob()]
- "jobs_commandjobmanager_commandjobmanager_processdonorannouncement": ".processDonorAnnouncement()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L741 | neighbors=[CommandJobManager, .processBroadcastAnnouncement(), .processBroadcastEvent()]
- "jobs_commandjobmanager_commandjobmanager_processpurchasecompleted": ".processPurchaseCompleted()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L773 | neighbors=[CommandJobManager, .processBroadcastAnnouncement(), .processBroadcastEvent()]
- "keyallmanager": "KeyallManager" | kind=code-symbol | neighbors=[BharatKeyall.java, BharatKeyall, KeyallCommand.java]
- "kitintegrationmanager": "KitIntegrationManager" | kind=code-symbol | neighbors=[BharatCore, BharatSync.java, BharatSync]
- "kititemskulldata": "KitItemSkullData" | kind=code-symbol | neighbors=[KitItem, MigrationManager.java, InventoryItem.java]
- "kits_kitmanager_kitmanager_applyaxepvp": ".applyAxePvp()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L202 | neighbors=[KitManager, .createUnbreakable(), .applyKit()]
- "kits_kitmanager_kitmanager_applyclassic": ".applyClassic()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L215 | neighbors=[KitManager, .createUnbreakable(), .applyKit()]
- "kits_kitmanager_kitmanager_applyffa": ".applyFFA()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L189 | neighbors=[KitManager, .createUnbreakable(), .applyKit()]
- "kits_playerkits2hook_playerkits2hook_initialize": ".initialize()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/PlayerKits2Hook.java:L38 | neighbors=[PlayerKits2Hook, .isEnabled(), .PlayerKits2Hook()]
- "lang_langmanager_langmanager_leg": ".leg()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L143 | neighbors=[LangManager, .get(), .raw()]
- "lang_langmanager_langmanager_resolvelang": ".resolveLang()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L44 | neighbors=[LangManager, .LangManager(), .setLanguage()]
- "lang_langmanager_langmanager_setlanguage": ".setLanguage()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L88 | neighbors=[LangManager, .load(), .resolveLang()]
- "listener_combatlistener_combatlistener_key": ".key()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L66 | neighbors=[CombatListener, .onDamage(), .onDeath()]
- "listener_combatlistener_combatlistener_ondamage": ".onDamage()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L24 | neighbors=[CombatListener, .asPlayer(), .key()]
- "listener_guilistener_guilistener_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L32 | neighbors=[GuiListener, .handleConfirmClick(), .handleMainClick()]
- "listeners_antiexploitlistener_antiexploitlistener_notifyadmins": ".notifyAdmins()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L518 | neighbors=[AntiExploitListener, .onAsyncChat(), .onBlockBreak()]
- "listeners_antiexploitlistener_antiexploitlistener_onplayermove": ".onPlayerMove()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L97 | neighbors=[AntiExploitListener, .isGlobalEnabled(), .kickPlayer()]
- "listeners_antiexploitlistener_antiexploitlistener_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L116 | neighbors=[AntiExploitListener, .isGlobalEnabled(), .kickPlayer()]
- "listeners_arenaadminlistener_arenaadminlistener": "ArenaAdminListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ArenaAdminListener.java:L9 | neighbors=[ArenaAdminListener.java, Listener, .onClick()]
- "listeners_chatlistener_chatlistener_getchatcolor": ".getChatColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L389 | neighbors=[ChatListener, .applyMentions(), .onAsyncChat()]
- "listeners_chatlistener_getchatcolor": "getChatColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L384 | neighbors=[ChatListener.java, .applyMentions(), .onAsyncChat()]
- "listeners_combatlistener_combatlistener_ispvpallowedat": ".isPvpAllowedAt()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L147 | neighbors=[CombatListener, .onMove(), .onTeleport()]
- "listeners_combatlistener_combatlistener_updatehealthtint": ".updateHealthTint()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L99 | neighbors=[CombatListener, .onCombatDamage(), .onHeal()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-060.json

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
