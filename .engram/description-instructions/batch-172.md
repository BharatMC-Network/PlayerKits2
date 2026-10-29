# Node Description Batch 173 of 206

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

- "messages_messagesender_messagesender_senddelayedmessage": ".sendDelayedMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L63 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_senddelayedmessages": ".sendDelayedMessages()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L72 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L16 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendmessages": ".sendMessages()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L24 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L92 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendtoserver": ".sendToServer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L46 | neighbors=[MessageSender]
- "messages_velocitymessagesender_velocitymessagesender_getservername": ".getServerName()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L266 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_isplayeronline": ".isPlayerOnline()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L261 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L220 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L234 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_velocitymessagesender": ".VelocityMessageSender()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L44 | neighbors=[VelocityMessageSender]
- "messagesconfigmanager": "MessagesConfigManager" | kind=code-symbol | neighbors=[ConfigsManager]
- "messaging": "messaging" | kind=code-symbol | neighbors=[AntiExploitListener]
- "metricsbase": "MetricsBase" | kind=code-symbol | neighbors=[Metrics]
- "migrationfunction": "MigrationFunction" | kind=code-symbol | neighbors=[VersionMigration]
- "migrationmanager": "MigrationManager" | kind=code-symbol | neighbors=[PlayerKits2]
- "milestonetier": "MilestoneTier" | kind=code-symbol | neighbors=[KeyallManager]
- "model_blackmarketitem_blackmarketitem_blackmarketitem": ".BlackMarketItem()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L16 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_getbuynowprice": ".getBuyNowPrice()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L31 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_getcurrentbid": ".getCurrentBid()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L32 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_getexpiresat": ".getExpiresAt()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L34 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_gethighestbidder": ".getHighestBidder()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L33 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_getid": ".getId()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L27 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_getitem": ".getItem()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L29 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_getseller": ".getSeller()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L28 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_getstartingbid": ".getStartingBid()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L30 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_isexpired": ".isExpired()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L39 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_setcurrentbid": ".setCurrentBid()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L36 | neighbors=[BlackMarketItem]
- "model_blackmarketitem_blackmarketitem_sethighestbidder": ".setHighestBidder()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L37 | neighbors=[BlackMarketItem]
- "model_bounty_bounty_bounty": ".Bounty()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L14 | neighbors=[Bounty]
- "model_bounty_bounty_getamount": ".getAmount()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L33 | neighbors=[Bounty]
- "model_bounty_bounty_getcreatedat": ".getCreatedAt()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L49 | neighbors=[Bounty]
- "model_bounty_bounty_getcreatorname": ".getCreatorName()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L57 | neighbors=[Bounty]
- "model_bounty_bounty_gettargetid": ".getTargetId()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L21 | neighbors=[Bounty]
- "model_bounty_bounty_gettargetkills": ".getTargetKills()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L65 | neighbors=[Bounty]
- "model_bounty_bounty_gettargetname": ".getTargetName()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L25 | neighbors=[Bounty]
- "model_bounty_bounty_getupdatedat": ".getUpdatedAt()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L41 | neighbors=[Bounty]
- "model_bounty_bounty_setamount": ".setAmount()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L37 | neighbors=[Bounty]
- "model_bounty_bounty_setcreatedat": ".setCreatedAt()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L53 | neighbors=[Bounty]
- "model_bounty_bounty_setcreatorname": ".setCreatorName()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L61 | neighbors=[Bounty]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-172.json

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
