# Node Description Batch 37 of 206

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

- "listeners_guilistener_guilistener_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/GuiListener.java:L24 | neighbors=[GuiListener, .getGuiTitle(), .handleConfirmGuiClick(), .handleQueueGuiClick(), .handleRtpGuiClick()]
- "listeners_knockbacklistener": "KnockbackListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KnockbackListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, Listener, KnockbackListener, Player]
- "listeners_knockbacklistener_knockbacklistener": "KnockbackListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KnockbackListener.java:L10 | neighbors=[KnockbackListener.java, BharatPVP, Listener, .KnockbackListener(), .onCombat()]
- "listeners_pearlpedalhandler_pearlpedalhandler_onprojectilelaunch": ".onProjectileLaunch()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L138 | neighbors=[PearlPedalHandler, .applyCooldown(), .refundUse(), .syncInventory(), .tagProjectile()]
- "listeners_pearlprotectionlistener_pearlprotectionlistener": "PearlProtectionListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PearlProtectionListener.java:L12 | neighbors=[PearlProtectionListener.java, BharatPVP, Listener, .onPearl(), .PearlProtectionListener()]
- "listeners_playerinteractionlistener_playerinteractionlistener": "PlayerInteractionListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerInteractionListener.java:L11 | neighbors=[PlayerInteractionListener.java, BharatPVP, Listener, .onRightClickPlayer(), .PlayerInteractionListener()]
- "listeners_serverlistlistener": "ServerListListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ServerListListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, Listener, ServerListListener]
- "listeners_serverlistlistener_serverlistlistener": "ServerListListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ServerListListener.java:L19 | neighbors=[ServerListListener.java, BharatCore, Listener, .onServerListPing(), .ServerListListener()]
- "listeners_syncmessagelistener_syncmessagelistener": "SyncMessageListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/SyncMessageListener.java:L13 | neighbors=[SyncMessageListener.java, BharatCore, .onPluginMessageReceived(), .SyncMessageListener(), PluginMessageListener]
- "listeners_toolabilitylistener_toolabilitylistener_breakhyperblocks": ".breakHyperBlocks()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L100 | neighbors=[ToolAbilityListener, .breakWithProtection(), .canAbilityBreak(), .plane(), .onBlockBreak()]
- "listeners_toolabilitylistener_toolabilitylistener_handlecropharvest": ".handleCropHarvest()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L199 | neighbors=[ToolAbilityListener, .breakWithProtection(), .isFullyGrownCrop(), .replant(), .onInteract()]
- "listeners_toolabilitylistener_toolabilitylistener_onblockbreak": ".onBlockBreak()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L79 | neighbors=[ToolAbilityListener, .breakHyperBlocks(), .breakTree(), .isLog(), .key()]
- "listeners_wandlistener_wandlistener": "WandListener" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/WandListener.java:L10 | neighbors=[WandListener.java, BharatRTP, Listener, .onInteract(), .WandListener()]
- "login_bharatlogin_bharatlogin_applygraceperiodifeligible": ".applyGracePeriodIfEligible()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1555 | neighbors=[BharatLogin, .debug(), .findServer(), .getMap(), .onServerPreConnect()]
- "login_bharatlogin_bharatlogin_cancelexternallimbotimeout": ".cancelExternalLimboTimeout()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1963 | neighbors=[BharatLogin, .onKickedFromServer(), .onPlayerDisconnect(), .onServerConnected(), .startExternalLimboAuthPrompt()]
- "login_bharatlogin_bharatlogin_checkalreadyonline": ".checkAlreadyOnline()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2251 | neighbors=[BharatLogin, .debug(), .getPlayer(), .getProxyId(), .doPreLogin()]
- "login_bharatlogin_bharatlogin_findauthfallbackserver": ".findAuthFallbackServer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2203 | neighbors=[BharatLogin, .findServer(), .getAuthFallbackServers(), .isAuthFallbackEnabled(), .isServerOnline()]
- "login_bharatlogin_bharatlogin_isauthenticated": ".isAuthenticated()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L713 | neighbors=[BharatLogin, .debug(), .isPlayerInLimbo(), .onKickedFromServer(), .startExternalLimboAuthPrompt()]
- "login_bharatlogin_bharatlogin_onlogin": ".onLogin()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L951 | neighbors=[BharatLogin, .debug(), .getPlayer(), .getProxyId(), .startOwnerHeartbeat()]
- "login_bharatlogin_bharatlogin_onserverpreconnect": ".onServerPreConnect()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1345 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .debug(), .getLimboServerName(), .getPlayer()]
- "login_bharatlogin_bharatlogin_startexternallimboauthprompt": ".startExternalLimboAuthPrompt()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2097 | neighbors=[BharatLogin, .onServerConnected(), .cancelExternalLimboTimeout(), .getMap(), .isAuthenticated()]
- "mainconfigmanager": "MainConfigManager" | kind=code-symbol | neighbors=[MainCommand.java, ConfigsManager, InventoryEditPositionManager.java, InventoryManager.java, KitsManager.java]
- "manager_configmanager_configmanager_get": ".get()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/ConfigManager.java:L18 | neighbors=[ConfigManager, .getMaxAmount(), .getMaxPrice(), .getMinAmount(), .getMinPrice()]
- "manager_configmanager_configmanager_loadsettingsmenuconfig": ".loadSettingsMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L190 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .injectAuctionSettings(), .reload()]
- "manager_economymanager_economymanager_deposit": ".deposit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L54 | neighbors=[EconomyManager, .getBalance(), .logTransaction(), .updateBalanceInDb(), .reverseLastTransactions()]
- "manager_economymanager_economymanager_reverselasttransactions": ".reverseLastTransactions()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L223 | neighbors=[EconomyManager, .deposit(), .logTransaction(), .updateBalanceDirectly(), .withdraw()]
- "manager_economymanager_economymanager_withdraw": ".withdraw()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L85 | neighbors=[EconomyManager, .reverseLastTransactions(), .getBalance(), .logTransaction(), .updateBalanceInDb()]
- "manager_flymanager_flymanager_disablefly": ".disableFly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L447 | neighbors=[FlyManager, .checkFly(), .startTasks(), .tagCombat(), .toggleFly()]
- "manager_flymanager_flymanager_gettotalremaining": ".getTotalRemaining()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L143 | neighbors=[FlyManager, .checkFly(), .getPermissionDailyLimit(), .startTasks(), .toggleFly()]
- "manager_freezemanager": "FreezeManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, FreezeManager, Player]
- "manager_glowmanager_glowmanager_getglowcolor": ".getGlowColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L199 | neighbors=[GlowManager, .GlowManager(), .handleJoin(), .isGlowing(), .restoreGlow()]
- "manager_guimanager": "GUIManager.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/GUIManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BMCOrders, GUIManager, Order, Player]
- "manager_jailmanager_jailmanager_jailplayer": ".jailPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L193 | neighbors=[JailManager, .getJail(), .incrementJailCount(), .saveJailedPlayer(), .toBase64()]
- "manager_keyallmanager_keyallmanager_getnextavailabletarget": ".getNextAvailableTarget()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L640 | neighbors=[KeyallManager, .checkMilestones(), .getChasingTarget(), .startPeriodicTask(), .triggerKeyall()]
- "manager_keyallmanager_keyallmanager_getvalidplayercount": ".getValidPlayerCount()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L61 | neighbors=[KeyallManager, .getChasingTarget(), .getValidPlayers(), .KeyallManager(), .startPeriodicTask()]
- "manager_keyallmanager_keyallmanager_parsesound": ".parseSound()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L315 | neighbors=[KeyallManager, .loadConfig(), .runTimedCountdown(), .startPeriodicTask(), .triggerTimedKeyall()]
- "manager_langmanager": "LangManager.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/LangManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BMCOrders, FileConfiguration, LangManager, YamlConfiguration]
- "manager_nightvisionmanager_nightvisionmanager": "NightVisionManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NightVisionManager.java:L13 | neighbors=[NightVisionManager.java, BharatCore, .NightVisionManager(), .startAntiFlickerTask(), .toggleNightVision()]
- "manager_orderlogger_orderlogger": "OrderLogger" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderLogger.java:L12 | neighbors=[OrderLogger.java, BMCOrders, .log(), .OrderLogger(), SimpleDateFormat]
- "manager_ordermanager_ordermanager_createorder": ".createOrder()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L84 | neighbors=[OrderManager, .formatItemName(), .getActiveOrderCount(), .getMaxOrders(), .hasContainerContents()]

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
