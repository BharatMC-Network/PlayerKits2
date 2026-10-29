# Node Description Batch 39 of 206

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

- "redis_socialeventenvelope_socialeventenvelope": "SocialEventEnvelope" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L14 | neighbors=[SocialEventEnvelope.java, .isTargetedToProxy(), .parse(), .SocialEventEnvelope(), .toString()]
- "redis_socialstreamconsumer": "SocialStreamConsumer.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L1 | neighbors=[57f7de0 Phase 2A: BharatMCSocial - Lett…, d4ba41e feat: pure redis social plugin,…, Logger, SocialStreamConsumer, SocialConfig]
- "redispubsubadapter": "RedisPubSubAdapter" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager.java, RedisMessageListener, RedisSyncManager.java, StoreSyncManager.java]
- "reflection_reflectionutils": "ReflectionUtils.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ReflectionUtils.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, MethodHandle, Player, ReflectionUtils]
- "scheduler_bukkitschedulerimpl": "BukkitSchedulerImpl.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, BukkitTask, Plugin, BukkitSchedulerImpl]
- "scheduler_foliaschedulerimpl": "FoliaSchedulerImpl.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, Plugin, ScheduledTask, FoliaSchedulerImpl]
- "scheduler_pluginscheduler_pluginscheduler": "PluginScheduler" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L6 | neighbors=[PluginScheduler.java, .runTask(), .runTaskForEntity(), .runTaskLater(), .runTaskTimer()]
- "security_securitymanager_securitymanager_validateapikey": ".validateApiKey()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L51 | neighbors=[SecurityManager, .clearFailedAttempts(), .getClientIdentifier(), .isRateLimited(), .recordFailedAttempt()]
- "serverversion": "ServerVersion" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2, KitItemManager.java, NMSManager.java, NMSManager]
- "service_coinflipmanager_coinflipmanager_finish": ".finish()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L155 | neighbors=[CoinFlipManager, .getEconomy(), .play(), .replace(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_geteconomy": ".getEconomy()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/service/CoinFlipManager.java:L50 | neighbors=[CoinFlipManager, .create(), .finish(), .refund(), .reserveForJoin()]
- "service_coinflipmanager_coinflipmanager_loadactiveflips": ".loadActiveFlips()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L364 | neighbors=[CoinFlipManager, .readStoredFlips(), .refund(), .saveActiveFlips(), .loadAndRefundPreviousFlips()]
- "service_coinflipmanager_coinflipmanager_loadandrefundpreviousflips": ".loadAndRefundPreviousFlips()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L277 | neighbors=[CoinFlipManager, .loadActiveFlips(), .readStoredFlips(), .refund(), .saveActiveFlips()]
- "statefulredisconnection": "StatefulRedisConnection" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, RedisManager, SocialRedisManager.java, SocialRedisManager]
- "tasks_inventoryupdatetaskmanager_inventoryupdatetaskmanager": "InventoryUpdateTaskManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L15 | neighbors=[InventoryUpdateTaskManager.java, PlayerKits2, .execute(), .InventoryUpdateTaskManager(), .start()]
- "teammanager": "TeamManager" | kind=code-symbol | neighbors=[BharatCore, TeamCommands.java, TeamCommands, TeamListener.java, TeamListener]
- "ticklistener": "TickListener" | kind=code-symbol | neighbors=[AbstractInventory, PvPMode, TickManager, BuildMode, Parkour]
- "titles_titleapi_titleapi": "TitleAPI" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/libs/titles/TitleAPI.java:L15 | neighbors=[TitleAPI.java, Listener, .getNMSClass(), .sendPacket(), .sendTitle()]
- "tpamanager": "TpaManager" | kind=code-symbol | neighbors=[BharatCore.java, BharatCore, TpaCommands.java, TpaCommands, TpaAcceptMenu.java]
- "ui_leaderboardmanager_leaderboardmanager_refresh": ".refresh()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardManager.java:L43 | neighbors=[LeaderboardManager, .clearHolograms(), .spawnLine(), .setLocation(), .startUpdateTask()]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager_refreshhotbar": ".refreshHotbar()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L70 | neighbors=[LobbyHotbarManager, .handleAuthenticatedJoin(), .onInteract(), .loadDefaultHotbar(), .parseColor()]
- "ui_modeselectorgui": "ModeSelectorGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ModeSelectorGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, LegacyComponentSerializer, Material, Player, ModeSelectorGui]
- "util_authutils_authutils_isfloodgateconnection": ".isFloodgateConnection()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L169 | neighbors=[AuthUtils, .checkBedrockDetailed(), .isBedrockConnection(), .isBedrockPlayer(), .getFloodgatePlayer()]
- "util_authutils_authutils_isfloodgateid": ".isFloodgateId()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L137 | neighbors=[AuthUtils, .checkBedrockDetailed(), .isBedrockConnection(), .isBedrockPlayer(), .isFloodgateUuid()]
- "util_cancellabletask_cancellabletask": "CancellableTask" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/CancellableTask.java:L14 | neighbors=[CancellableTask.java, ScheduledTask, .cancelAll(), .cancelTask(), .runAsync()]
- "util_cooldowns_cooldowns": "Cooldowns" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Cooldowns.java:L7 | neighbors=[Cooldowns.java, .clear(), .isCooling(), .mark(), .remaining()]
- "util_debuglogger": "DebugLogger.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatSync, BharatSyncVelocity, Logger, DebugLogger]
- "util_messagemanager_messagemanager_getmessagelist": ".getMessageList()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L219 | neighbors=[MessageManager, .getNestedValue(), .getPrefixedMessage(), .getRawMessageList(), .replacePrefixPlaceholders()]
- "util_messagemanager_messagemanager_getprefixedmessage": ".getPrefixedMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L623 | neighbors=[MessageManager, .getMessage(), .getMessageList(), .getBMCPrefix(), .sendCustomMessage()]
- "util_messagemanager_messagemanager_getrawmessage": ".getRawMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L102 | neighbors=[MessageManager, .getBMCPrefix(), .getNestedValue(), .replacePrefixPlaceholders(), .sendMessage()]
- "util_messagemanager_messagemanager_sendmessagelist": ".sendMessageList()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L427 | neighbors=[MessageManager, .getMessage(), .getRawMessageList(), .replacePlaceholders(), .sendMessage()]
- "util_playerutil": "PlayerUtil.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/PlayerUtil.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, 8fcf5af chore: cleanup scrap files, upd…, bukkit, Player, PlayerUtil]
- "util_scheduler": "Scheduler.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BmcBountyPlugin, bukkit, Method, Scheduler]
- "utils_bharatrtpextension": "BharatRTPExtension.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/BharatRTPExtension.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, PlaceholderExpansion, Player, BharatRTPExtension]
- "utils_cc": "CC.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CC.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, LegacyComponentSerializer, MiniMessage, CC]
- "utils_colorutil": "ColorUtil.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/ColorUtil.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, ChatColor, Pattern, ColorUtil]
- "utils_commandutil": "CommandUtil.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/CommandUtil.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, Player, CommandUtil]
- "utils_inventoryutils": "InventoryUtils.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryUtils.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Inventory, Method, Player, InventoryUtils]
- "utils_jsonmessage": "JSONMessage.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/JSONMessage.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BaseComponent, ChatColor, Player, JSONMessage]
- "utils_messageutil": "MessageUtil.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/MessageUtil.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, bukkit, Player, MessageUtil]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-038.json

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
