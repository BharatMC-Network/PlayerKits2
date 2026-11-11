# Node Description Batch 20 of 121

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

- "login_bharatlogin_bharatlogin_applygraceperiodifeligible": ".applyGracePeriodIfEligible()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1601 | neighbors=[BharatLogin, .debug(), .findServer(), .getMap(), .onServerPreConnect()]
- "login_bharatlogin_bharatlogin_cancelexternallimbotimeout": ".cancelExternalLimboTimeout()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2000 | neighbors=[BharatLogin, .onKickedFromServer(), .onPlayerDisconnect(), .onServerConnected(), .startExternalLimboAuthPrompt()]
- "login_bharatlogin_bharatlogin_checkalreadyonline": ".checkAlreadyOnline()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2288 | neighbors=[BharatLogin, .debug(), .getPlayer(), .getProxyId(), .doPreLogin()]
- "login_bharatlogin_bharatlogin_findauthfallbackserver": ".findAuthFallbackServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2240 | neighbors=[BharatLogin, .findServer(), .getAuthFallbackServers(), .isAuthFallbackEnabled(), .isServerOnline()]
- "login_bharatlogin_bharatlogin_isauthenticated": ".isAuthenticated()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L759 | neighbors=[BharatLogin, .debug(), .isPlayerInLimbo(), .onKickedFromServer(), .startExternalLimboAuthPrompt()]
- "login_bharatlogin_bharatlogin_isdebugenabled": ".isDebugEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2260 | neighbors=[BharatLogin, .debug(), .loadConfig(), .onProxyInitialize(), .reloadConfig()]
- "login_bharatlogin_bharatlogin_isembeddedauthenabled": ".isEmbeddedAuthEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2207 | neighbors=[BharatLogin, .getMap(), .onPlayerChooseInitialServer(), .onProxyInitialize(), .onServerConnected()]
- "login_bharatlogin_bharatlogin_onlogin": ".onLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L997 | neighbors=[BharatLogin, .debug(), .getPlayer(), .getProxyId(), .startOwnerHeartbeat()]
- "login_bharatlogin_bharatlogin_onserverpreconnect": ".onServerPreConnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1391 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .debug(), .getLimboServerName(), .getPlayer()]
- "login_bharatlogin_bharatlogin_startexternallimboauthprompt": ".startExternalLimboAuthPrompt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2134 | neighbors=[BharatLogin, .onServerConnected(), .cancelExternalLimboTimeout(), .getMap(), .isAuthenticated()]
- "mainconfigmanager": "MainConfigManager" | kind=code-symbol | neighbors=[MainCommand.java, ConfigsManager, InventoryEditPositionManager.java, InventoryManager.java, KitsManager.java]
- "managers_messagerouter_messagerouter_deliverunencryptedmessage": ".deliverUnencryptedMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L409 | neighbors=[MessageRouter, .isPurged(), .sendActionBar(), .sendChat(), .routePrivateMessage()]
- "managers_messagerouter_messagerouter_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L366 | neighbors=[MessageRouter, .deliverDecryptedMessageToPlayer(), .deliverUnencryptedMessage(), .routePrivateMessage(), .sendActionBarAndChat()]
- "managers_messagesmanager": "MessagesManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, MessagesManager, Pattern, e77f6ba Permanent backup of BharatMC V5…, ChatColor]
- "messages_backendmessagesender_backendmessagesender_sendmessagetoallonlineplayers": ".sendMessageToAllOnlinePlayers()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L159 | neighbors=[BackendMessageSender, .sendMessagesToAllOnlinePlayers(), .sendMessagesToAllOnlinePlayersDelayed(), .sendMessage(), .sendMessageToAllOnlinePlayersDelayed()]
- "pattern": "Pattern" | kind=code-symbol | neighbors=[AntiVpnManager.java, MessagesManager.java, ItemUtils.java, CommandValidator.java, CommandValidator]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getplayerbalance": ".getPlayerBalance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L417 | neighbors=[ComprehensivePlaceholderExpansion, .formatCoins(), .getCacheDuration(), .triggerBackgroundBalanceRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_gettopcoinholder": ".getTopCoinHolder()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L984 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder(), .formatCoins(), .getCacheDuration(), .triggerBackgroundLeaderboardCoinsRefre…]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_syncnpcs": ".syncNpcs()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1280 | neighbors=[ComprehensivePlaceholderExpansion, .triggerBackgroundLeaderboardCoinsRefre…, .triggerBackgroundLeaderboardDonatorsRe…, .triggerBackgroundLeaderboardVotersRefr…, .triggerBackgroundMonthlyDonatorsRefres…]
- "placeholders_placeholdermanager_placeholdermanager_getcacheddata": ".getCachedData()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L344 | neighbors=[PlaceholderManager, .getPlayerPackages(), .getPlayerRank(), .getServerTotalCoins(), .getTotalPlayersWithCoins()]
- "pluginscheduler": "PluginScheduler" | kind=code-symbol | neighbors=[CoinFlipPlugin.java, CoinFlipPlugin, BukkitSchedulerImpl, FoliaSchedulerImpl, SchedulerProvider]
- "presentation_generateauthimages_generateauthimages_createauthimage": ".createAuthImage()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L157 | neighbors=[GenerateAuthImages, .drawCommandBox(), .drawCompactKeybind(), .drawInfoBadge(), .main()]
- "presentation_generatediagnosticimage": "GenerateDiagnosticImage.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateDiagnosticImage.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Color, GenerateDiagnosticImage, c3dabcb fix(protocol): remove redundant…, BufferedImage]
- "protocol_joingamecompatibilitytest": "JoinGameCompatibilityTest.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/JoinGameCompatibilityTest.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, JoinGameCompatibilityTest, ProtocolVersion, c3dabcb fix(protocol): remove redundant…]
- "protocol_protocoladapterregistry_protocoladapterregistry": "ProtocolAdapterRegistry" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapterRegistry.java:L15 | neighbors=[ProtocolAdapterRegistry.java, .get(), .ProtocolAdapterRegistry(), ProtocolAdapter, ProtocolVersion]
- "redis_socialeventenvelope_socialeventenvelope": "SocialEventEnvelope" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L14 | neighbors=[SocialEventEnvelope.java, .isTargetedToProxy(), .parse(), .SocialEventEnvelope(), .toString()]
- "redis_socialredismanager_socialredismanager_withconnection": ".withConnection()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L64 | neighbors=[SocialRedisManager, .bufferSocialMessage(), .ensureConsumerGroupExists(), .generateLinkCodeDirect(), .isPlayerWebOnline()]
- "redis_socialstreamconsumer_socialstreamconsumer_processmessage": ".processMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L124 | neighbors=[SocialStreamConsumer, .consumeLoop(), .ack(), .handleDiscordLinkedNotification(), .handleDmDelivery()]
- "scheduler_pluginscheduler_pluginscheduler": "PluginScheduler" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L6 | neighbors=[PluginScheduler.java, .runTask(), .runTaskForEntity(), .runTaskLater(), .runTaskTimer()]
- "scripts_core_bm25_score": ".score()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L323 | neighbors=[BM25, .tokenize(), _passes_threshold(), Score all documents against query, _search_csv_detailed()]
- "scripts_core_bm25_vocabulary": ".vocabulary()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L345 | neighbors=[BM25, _query_coverage(), All indexed terms, for suggestion/typo-…, _rewrite_query_for_domain(), _suggest_terms()]
- "scripts_core_domain_keywords": "_domain_keywords()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L564 | neighbors=[core.py, detect_domain(), _file_signature(), _load_product_keywords(), _rewrite_query_for_domain()]
- "scripts_core_legacy_successor_guidance": "_legacy_successor_guidance()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L938 | neighbors=[core.py, _normalize(), search(), Prefer the explicit successor row for a…, search_stack()]
- "scripts_core_load_csv": "_load_csv()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L381 | neighbors=[core.py, _load_csv_snapshot(), _load_product_keywords(), _load_rows_or_empty(), Load CSV rows from a stable, signature-…]
- "scripts_core_load_csv_snapshot": "_load_csv_snapshot()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L363 | neighbors=[core.py, _load_csv(), _file_signature(), Return rows and the verified signature …, _search_csv_detailed()]
- "scripts_core_load_rows_or_empty": "_load_rows_or_empty()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L705 | neighbors=[core.py, _load_csv(), Load rows for optional identity routing…, search(), search_stack()]
- "scripts_core_query_coverage": "_query_coverage()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L406 | neighbors=[core.py, _passes_threshold(), .tokenize(), .vocabulary(), _search_csv_detailed()]
- "scripts_core_row_identities": "_row_identities()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L525 | neighbors=[core.py, _exact_row_identity(), Return non-empty public identities from…, _style_identity(), _suggest_identities()]
- "scripts_core_stack_query_requests_legacy": "_stack_query_requests_legacy()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L848 | neighbors=[core.py, Whether a stack query explicitly target…, _normalize(), search(), _stack_row_filter()]
- "scripts_core_stack_row_filter": "_stack_row_filter()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L888 | neighbors=[core.py, Choose one coherent applicability gener…, search_stack(), _normalize(), _stack_query_requests_legacy()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-019.json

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
