# Node Description Batch 69 of 206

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

- "ui_kitselectorgui_kitselectorgui": "KitSelectorGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/KitSelectorGui.java:L11 | neighbors=[KitSelectorGui.java, LegacyComponentSerializer, .open()]
- "ui_leaderboardmanager_leaderboardmanager_startupdatetask": ".startUpdateTask()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardManager.java:L37 | neighbors=[LeaderboardManager, .LeaderboardManager(), .refresh()]
- "ui_modeselectorgui_modeselectorgui": "ModeSelectorGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ModeSelectorGui.java:L11 | neighbors=[ModeSelectorGui.java, LegacyComponentSerializer, .open()]
- "ui_scoreboardmanager_scoreboardmanager_scoreboardmanager": ".ScoreboardManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ScoreboardManager.java:L30 | neighbors=[ScoreboardManager, .loadConfig(), .startUpdater()]
- "ui_scoreboardmanager_scoreboardmanager_updateboard": ".updateBoard()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ScoreboardManager.java:L150 | neighbors=[ScoreboardManager, .startUpdater(), .renderBoard()]
- "ui_settingsgui_settingsgui": "SettingsGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/SettingsGui.java:L14 | neighbors=[SettingsGui.java, .createItem(), .open()]
- "ui_tiersdashboardgui_tiersdashboardgui": "TiersDashboardGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/TiersDashboardGui.java:L12 | neighbors=[TiersDashboardGui.java, LegacyComponentSerializer, .open()]
- "ui_trimeditorgui_trimeditorgui_openpatternselector": ".openPatternSelector()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/TrimEditorGui.java:L29 | neighbors=[TrimEditorGui, .openArmorSelector(), .openMaterialSelector()]
- "ui_tutorialgui_tutorialgui": "TutorialGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/TutorialGui.java:L12 | neighbors=[TutorialGui.java, LegacyComponentSerializer, .open()]
- "util_asyncsaver_savetask_savenow": ".saveNow()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L74 | neighbors=[.flushAll(), SaveTask, .schedule()]
- "util_asyncsaver_savetask_schedule": ".schedule()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L59 | neighbors=[.scheduleSave(), SaveTask, .saveNow()]
- "util_authdebug": "AuthDebug.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L1 | neighbors=[b420254 Fix 1.21.11 Auth-Limbo visual p…, Logger, AuthDebug]
- "util_authutils_authutils_verifyjpremiumsha256": ".verifyJPremiumSHA256()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L108 | neighbors=[AuthUtils, .sha256(), .verifyPassword()]
- "util_authutils_authutils_verifypassword": ".verifyPassword()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L83 | neighbors=[AuthUtils, .verifyJPremiumSHA256(), .verifyPasswordAsync()]
- "util_chat": "Chat.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/Chat.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ChatColor, Chat]
- "util_chat_chat": "Chat" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/Chat.java:L7 | neighbors=[Chat.java, .Chat(), .color()]
- "util_debuglogger_debuglogger_coins": ".coins()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/DebugLogger.java:L159 | neighbors=[DebugLogger, .info(), .coinsDebug()]
- "util_debuglogger_debuglogger_coinsdebug": ".coinsDebug()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/DebugLogger.java:L166 | neighbors=[DebugLogger, .coins(), .debug()]
- "util_debuglogger_debuglogger_command": ".command()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L388 | neighbors=[DebugLogger, .info(), .commandDebug()]
- "util_debuglogger_debuglogger_commanddebug": ".commandDebug()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L395 | neighbors=[DebugLogger, .command(), .debug()]
- "util_debuglogger_debuglogger_donorannouncement": ".donorAnnouncement()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L403 | neighbors=[DebugLogger, .info(), .donorAnnouncementDebug()]
- "util_debuglogger_debuglogger_donorannouncementdebug": ".donorAnnouncementDebug()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L410 | neighbors=[DebugLogger, .debug(), .donorAnnouncement()]
- "util_debuglogger_debuglogger_verification": ".verification()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/DebugLogger.java:L144 | neighbors=[DebugLogger, .info(), .verificationDebug()]
- "util_debuglogger_debuglogger_verificationdebug": ".verificationDebug()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/DebugLogger.java:L151 | neighbors=[DebugLogger, .debug(), .verification()]
- "util_enchantloreformatter": "EnchantLoreFormatter.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/EnchantLoreFormatter.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, NamespacedKey, EnchantLoreFormatter]
- "util_enchantloreformatter_enchantloreformatter_format": ".format()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/EnchantLoreFormatter.java:L25 | neighbors=[EnchantLoreFormatter, .prettyName(), .toRoman()]
- "util_enchantloreformatter_enchantloreformatter_prettyname": ".prettyName()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/EnchantLoreFormatter.java:L36 | neighbors=[EnchantLoreFormatter, .format(), .titleCase()]
- "util_loggerutil_loggerutil": "LoggerUtil" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/LoggerUtil.java:L8 | neighbors=[LoggerUtil.java, .createDebugLogger(), .createErrorLogger()]
- "util_messagemanager_messagemanager_copydefaultmessages": ".copyDefaultMessages()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/MessageManager.java:L60 | neighbors=[MessageManager, .getMessage(), .loadMessages()]
- "util_messagemanager_messagemanager_sendcustommessage": ".sendCustomMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L579 | neighbors=[MessageManager, .getPrefixedMessage(), .sendMessage()]
- "util_minimessageutil_minimessageutil_broadcast": ".broadcast()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L74 | neighbors=[MiniMessageUtil, .sendComponentToPlayer(), .sendMessage()]
- "util_minimessageutil_minimessageutil_createactionbarpacket": ".createActionBarPacket()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L1069 | neighbors=[MiniMessageUtil, .getNMSClass(), .sendActionBarPacket()]
- "util_minimessageutil_minimessageutil_createchatcomponent": ".createChatComponent()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L1061 | neighbors=[MiniMessageUtil, .getNMSClass(), .sendActionBarPacket()]
- "util_minimessageutil_minimessageutil_parselegacyorminimessage": ".parseLegacyOrMiniMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L919 | neighbors=[MiniMessageUtil, .parse(), .sendTitle()]
- "util_minimessageutil_minimessageutil_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L640 | neighbors=[MiniMessageUtil, .sendActionBarComponent(), .sendActionBarPacket()]
- "util_minimessageutil_minimessageutil_sendactionbarcomponentpacket": ".sendActionBarComponentPacket()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L795 | neighbors=[MiniMessageUtil, .sendActionBarComponent(), .getNMSClass()]
- "util_minimessageutil_minimessageutil_sendcomponentpacket": ".sendComponentPacket()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L552 | neighbors=[MiniMessageUtil, .getNMSClass(), .sendComponentToPlayer()]
- "util_minimessageutil_minimessageutil_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L135 | neighbors=[MiniMessageUtil, .broadcast(), .sendComponentToPlayer()]
- "util_minimessageutil_minimessageutil_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L894 | neighbors=[MiniMessageUtil, .parseLegacyOrMiniMessage(), .sendTitleComponents()]
- "util_ratelimiter": "RateLimiter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/RateLimiter.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, Cache, RateLimiter]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-068.json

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
