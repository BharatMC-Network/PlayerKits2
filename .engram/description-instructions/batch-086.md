# Node Description Batch 87 of 118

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

- "managers_inventorymanager_inventorymanager_removeinventoryplayer": ".removeInventoryPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L74 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_removekitfrominventory": ".removeKitFromInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L406 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_setinventories": ".setInventories()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L52 | neighbors=[InventoryManager]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager_inventoryrequirementsmanager": ".InventoryRequirementsManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L23 | neighbors=[InventoryRequirementsManager]
- "managers_kititemmanager_kititemmanager_createitemfromkititem": ".createItemFromKitItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L200 | neighbors=[KitItemManager]
- "managers_kititemmanager_kititemmanager_createkititemfromitemstack": ".createKitItemFromItemStack()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L33 | neighbors=[KitItemManager]
- "managers_kititemmanager_kititemmanager_getkititemfromconfig": ".getKitItemFromConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L509 | neighbors=[KitItemManager]
- "managers_kititemmanager_kititemmanager_getkititemfromv1config": ".getKitItemFromV1Config()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L686 | neighbors=[KitItemManager]
- "managers_kititemmanager_kititemmanager_kititemmanager": ".KitItemManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L29 | neighbors=[KitItemManager]
- "managers_kititemmanager_kititemmanager_replacevariables": ".replaceVariables()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L814 | neighbors=[KitItemManager]
- "managers_kititemmanager_kititemmanager_savekititemonconfig": ".saveKitItemOnConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L386 | neighbors=[KitItemManager]
- "managers_kitsmanager_kitsmanager_getkits": ".getKits()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L42 | neighbors=[KitsManager]
- "managers_kitsmanager_kitsmanager_getplugin": ".getPlugin()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L34 | neighbors=[KitsManager]
- "managers_kitsmanager_kitsmanager_kitsmanager": ".KitsManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L30 | neighbors=[KitsManager]
- "managers_kitsmanager_kitsmanager_setkits": ".setKits()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L46 | neighbors=[KitsManager]
- "managers_kitsmanager_kitsmanager_setplugin": ".setPlugin()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L38 | neighbors=[KitsManager]
- "managers_mailmanager_mailmanager_clearinbox": ".clearInbox()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MailManager.java:L33 | neighbors=[MailManager]
- "managers_mailmanager_mailmanager_getinbox": ".getInbox()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MailManager.java:L20 | neighbors=[MailManager]
- "managers_mailmanager_mailmanager_mailmanager": ".MailManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MailManager.java:L15 | neighbors=[MailManager]
- "managers_mailmanager_mailmanager_markallread": ".markAllRead()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MailManager.java:L28 | neighbors=[MailManager]
- "managers_messagerouter_messagerouter_cleanup": ".cleanup()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L417 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_getlastsender": ".getLastSender()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L413 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_isdnd": ".isDnd()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L398 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_ismsgdisabled": ".isMsgDisabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L403 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_messagerouter": ".MessageRouter()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L55 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_setdnd": ".setDnd()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L399 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_setmsgdisabled": ".setMsgDisabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L404 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_setpurged": ".setPurged()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L409 | neighbors=[MessageRouter]
- "managers_messagesmanager_messagesmanager_getcooldownplaceholderready": ".getCooldownPlaceholderReady()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L80 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_getprefix": ".getPrefix()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L56 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_getrequirementsmessagestatussymbolfalse": ".getRequirementsMessageStatusSymbolFalse()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L72 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_getrequirementsmessagestatussymboltrue": ".getRequirementsMessageStatusSymbolTrue()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L64 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_gettimedays": ".getTimeDays()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L48 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_gettimehours": ".getTimeHours()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L40 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_gettimeminutes": ".getTimeMinutes()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L32 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_gettimeseconds": ".getTimeSeconds()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L24 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_setcooldownplaceholderready": ".setCooldownPlaceholderReady()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L84 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_setprefix": ".setPrefix()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L60 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_setrequirementsmessagestatussymbolfalse": ".setRequirementsMessageStatusSymbolFalse()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L76 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_setrequirementsmessagestatussymboltrue": ".setRequirementsMessageStatusSymbolTrue()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L68 | neighbors=[MessagesManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-086.json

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
