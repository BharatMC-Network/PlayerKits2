# Node Description Batch 30 of 206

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

- "internal_updatecheckerresult_updatecheckerresult": "UpdateCheckerResult" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L3 | neighbors=[UpdateCheckerResult.java, .error(), .getLatestVersion(), .isError(), .noErrors(), .UpdateCheckerResult()]
- "inventory_inventorymanager": "InventoryManager.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, DeluxeHubPlugin, InventoryManager, Player, YamlConfiguration]
- "inventorymanager": "InventoryManager" | kind=code-symbol | neighbors=[PlayerKits2, DeluxeHubPlugin.java, DeluxeHubPlugin, DeluxeHubCommand.java, PlayerListener.java, InventoryRequirementsManager]
- "jobs_commandjobmanager_commandjobmanager_isvotecommand": ".isVoteCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L312 | neighbors=[CommandJobManager, .handleExecutionFailure(), .handleExecutionSuccess(), .handleOfflinePlayer(), .onPlayerJoin(), .processCommandJob()]
- "jobs_commandjobmanager_offlineplayerjob_getjob": ".getJob()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1025 | neighbors=[.cleanupOldOfflineJobs(), .getQueuedJobsCountForPlayer(), .onPlayerJoin(), .onServerSwitch(), .shutdown(), OfflinePlayerJob]
- "kb_knockbackmanager_knockbackmanager": "KnockbackManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kb/KnockbackManager.java:L10 | neighbors=[KnockbackManager.java, BharatPVP, .applyKnockback(), .KnockbackManager(), .loadDefaults(), KBProfile]
- "kits_kitmanager_kitmanager_createunbreakable": ".createUnbreakable()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L317 | neighbors=[KitManager, .applyAxePvp(), .applyClassic(), .applyDefaultArmor(), .applyFFA(), .applyNodebuff()]
- "listener_combatlistener": "CombatListener.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BmcBountyPlugin, bukkit, Listener, CombatListener, Player]
- "listener_playerlistener": "PlayerListener.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BmcBountyPlugin, Listener, PlayerListener, Player, Scheduler]
- "listener_playerlistener_playerlistener": "PlayerListener" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L11 | neighbors=[PlayerListener.java, BmcBountyPlugin, Listener, .onJoin(), .onQuit(), .PlayerListener()]
- "listeners_antiexploitlistener_antiexploitlistener_onasyncchat": ".onAsyncChat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L254 | neighbors=[AntiExploitListener, .getConfig(), .isCheckEnabled(), .isGlobalEnabled(), .kickPlayer(), .notifyAdmins()]
- "listeners_antiexploitlistener_antiexploitlistener_onblockbreak": ".onBlockBreak()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L284 | neighbors=[AntiExploitListener, .getConfig(), .isCheckEnabled(), .isGlobalEnabled(), .kickPlayer(), .notifyAdmins()]
- "listeners_chatinputlistener": "ChatInputListener.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/listeners/ChatInputListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BMCOrders, Listener, ChatInputListener, NewOrderMenu, Player]
- "listeners_chatinputlistener_chatinputlistener": "ChatInputListener" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/listeners/ChatInputListener.java:L12 | neighbors=[ChatInputListener.java, BMCOrders, Listener, .ChatInputListener(), .onChat(), .parseNumber()]
- "listeners_commandlistener": "CommandListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CommandListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, Listener, CommandListener, Player]
- "listeners_commandlistener_commandlistener": "CommandListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CommandListener.java:L14 | neighbors=[CommandListener.java, BharatCore, Listener, .CommandListener(), .onCommand(), .onTabComplete()]
- "listeners_donationwebhooklistener_donationwebhooklistener": "DonationWebhookListener" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L13 | neighbors=[DonationWebhookListener.java, BharatSync, Listener, .DonationWebhookListener(), .onServerCommand(), .processDonationWebhook()]
- "listeners_fastmechanicslistener_fastmechanicslistener": "FastMechanicsListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FastMechanicsListener.java:L19 | neighbors=[FastMechanicsListener.java, BharatCore, Listener, .FastMechanicsListener(), .onAnchorInteract(), .onCrystalInteract()]
- "listeners_ffalistener": "FFAListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/FFAListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, Listener, FFAListener, MapManager, Player]
- "listeners_killeffectlistener": "KillEffectListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KillEffectListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, Listener, KillEffectListener, Player, PlayerProfile]
- "listeners_kiteditorlistener_kiteditorlistener": "KitEditorListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KitEditorListener.java:L13 | neighbors=[KitEditorListener.java, BharatPVP, Listener, .KitEditorListener(), .onInteract(), .saveKit()]
- "listeners_nicklistener_nicklistener": "NickListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/NickListener.java:L9 | neighbors=[NickListener.java, BharatCore, Listener, .NickListener(), .onJoin(), .onQuit()]
- "listeners_pearlpedalhandler_pearlpedalhandler_islocked": ".isLocked()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L405 | neighbors=[PearlPedalHandler, .onDrop(), .onInteract(), .onInventoryClick(), .onInventoryDrag(), .onSwapHands()]
- "listeners_playerinteractionlistener": "PlayerInteractionListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerInteractionListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, EquipmentSlot, Listener, PlayerInteractionListener, Player]
- "listeners_serverswitchlistener_serverswitchlistener": "ServerSwitchListener" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L14 | neighbors=[ServerSwitchListener.java, BharatSyncVelocity, CommandJobManager, .onPluginMessage(), .onServerPostConnect(), .ServerSwitchListener()]
- "listeners_syncmessagelistener": "SyncMessageListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/SyncMessageListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, SyncMessageListener, Player, PlayerProfile, PluginMessageListener]
- "listeners_teamstatslistener": "TeamStatsListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamStatsListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, Listener, TeamStatsListener, Player, Team]
- "listeners_teleportlistener": "TeleportListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeleportListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, Listener, TeleportListener, Location, Player]
- "listeners_toolabilitylistener_toolabilitylistener_breaktree": ".breakTree()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L135 | neighbors=[ToolAbilityListener, .breakWithProtection(), .canAbilityBreak(), .isLog(), .key(), .onBlockBreak()]
- "listeners_toolabilitylistener_toolabilitylistener_breakwithprotection": ".breakWithProtection()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L223 | neighbors=[ToolAbilityListener, .breakHyperBlocks(), .breakTree(), .canAbilityBreak(), .key(), .handleCropHarvest()]
- "listeners_toolabilitylistener_toolabilitylistener_handlecultivate": ".handleCultivate()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L171 | neighbors=[ToolAbilityListener, .canTill(), .cropForSeed(), .removeOne(), .seedInHands(), .onInteract()]
- "listeners_voteremindermanager": "VoteReminderManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L1 | neighbors=[c8edcde Fix VoteReminder async and use …, BharatSync, JsonObject, Listener, VoteReminderManager, Player]
- "listeners_voteremindermanager_voteremindermanager": "VoteReminderManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L13 | neighbors=[VoteReminderManager.java, BharatSync, Listener, .onPlayerJoin(), .triggerReminder(), .VoteReminderManager()]
- "listeners_wandlistener": "WandListener.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/WandListener.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, Action, BharatRTP, EquipmentSlot, Listener, WandListener]
- "login_bharatlogin_bharatlogin_doprelogin": ".doPreLogin()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L475 | neighbors=[BharatLogin, .checkAlreadyOnline(), .debug(), .fetchPremiumUUID(), .getMap(), .onPreLogin()]
- "login_bharatlogin_bharatlogin_findinitialserver": ".findInitialServer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1924 | neighbors=[BharatLogin, .findServer(), .getLimboServerName(), .isServerOnline(), .onKickedFromServer(), .onPlayerChooseInitialServer()]
- "login_bharatlogin_bharatlogin_findserver": ".findServer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1898 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .findAuthFallbackServer(), .findInitialServer(), .getLimboServerName(), .isServerOnline()]
- "login_bharatlogin_bharatlogin_isserveronline": ".isServerOnline()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1886 | neighbors=[BharatLogin, .findAuthFallbackServer(), .findInitialServer(), .findServer(), .onKickedFromServer(), .onPlayerChooseInitialServer()]
- "login_bharatlogin_bharatlogin_onproxyinitialize": ".onProxyInitialize()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L158 | neighbors=[BharatLogin, .getMap(), .getProxyId(), .isDebugEnabled(), .isEmbeddedAuthEnabled(), .loadConfig()]
- "manager_afkmanager": "AFKManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, Listener, AFKManager, Player]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-029.json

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
