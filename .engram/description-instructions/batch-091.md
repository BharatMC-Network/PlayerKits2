# Node Description Batch 92 of 121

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

- "messages_messagesender_messagesender_sendmessages": ".sendMessages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L24 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L92 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendtoserver": ".sendToServer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L46 | neighbors=[MessageSender]
- "messages_velocitymessagesender_velocitymessagesender_getservername": ".getServerName()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L266 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_isplayeronline": ".isPlayerOnline()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L261 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L220 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L234 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_velocitymessagesender": ".VelocityMessageSender()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L44 | neighbors=[VelocityMessageSender]
- "messagesconfigmanager": "MessagesConfigManager" | kind=code-symbol | neighbors=[ConfigsManager]
- "metricsbase": "MetricsBase" | kind=code-symbol | neighbors=[Metrics]
- "migrationmanager": "MigrationManager" | kind=code-symbol | neighbors=[PlayerKits2]
- "model_bounty_bounty_bounty": ".Bounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L14 | neighbors=[Bounty]
- "model_bounty_bounty_getamount": ".getAmount()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L33 | neighbors=[Bounty]
- "model_bounty_bounty_getcreatedat": ".getCreatedAt()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L49 | neighbors=[Bounty]
- "model_bounty_bounty_getcreatorname": ".getCreatorName()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L57 | neighbors=[Bounty]
- "model_bounty_bounty_gettargetid": ".getTargetId()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L21 | neighbors=[Bounty]
- "model_bounty_bounty_gettargetkills": ".getTargetKills()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L65 | neighbors=[Bounty]
- "model_bounty_bounty_gettargetname": ".getTargetName()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L25 | neighbors=[Bounty]
- "model_bounty_bounty_getupdatedat": ".getUpdatedAt()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L41 | neighbors=[Bounty]
- "model_bounty_bounty_setamount": ".setAmount()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L37 | neighbors=[Bounty]
- "model_bounty_bounty_setcreatedat": ".setCreatedAt()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L53 | neighbors=[Bounty]
- "model_bounty_bounty_setcreatorname": ".setCreatorName()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L61 | neighbors=[Bounty]
- "model_bounty_bounty_settargetkills": ".setTargetKills()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L69 | neighbors=[Bounty]
- "model_bounty_bounty_settargetname": ".setTargetName()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L29 | neighbors=[Bounty]
- "model_bounty_bounty_setupdatedat": ".setUpdatedAt()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L45 | neighbors=[Bounty]
- "model_coinflip_coinflip_coinflip": ".CoinFlip()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L16 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_getamount": ".getAmount()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L37 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_getcreatedat": ".getCreatedAt()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L41 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_getcreatorname": ".getCreatorName()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L33 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_getcreatoruuid": ".getCreatorUuid()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L29 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_getid": ".getId()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L25 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_getjoinername": ".getJoinerName()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L49 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_getjoineruuid": ".getJoinerUuid()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L45 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_getstatus": ".getStatus()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L53 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_iscreator": ".isCreator()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L57 | neighbors=[CoinFlip]
- "model_coinflip_coinflip_markrunning": ".markRunning()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L61 | neighbors=[CoinFlip]
- "model_commonconfig_commonconfig_commonconfig": ".CommonConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L22 | neighbors=[CommonConfig]
- "model_commonconfig_commonconfig_getroute": ".getRoute()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L103 | neighbors=[CommonConfig]
- "model_commonconfig_commonconfig_isfirsttime": ".isFirstTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L107 | neighbors=[CommonConfig]
- "model_commonconfig_commonconfig_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L70 | neighbors=[CommonConfig]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-091.json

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
