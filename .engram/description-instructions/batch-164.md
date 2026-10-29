# Node Description Batch 165 of 206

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

- "manager_landsintegrationmanager_landsintegrationhandler_canbreak": ".canBreak()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L351 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_candeploystorespawner": ".canDeployStoreSpawner()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L404 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_canfly": ".canFly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L320 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_caninteract": ".canInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L375 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_canplace": ".canPlace()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L363 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_canpvp": ".canPvP()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L346 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_canspawnnatural": ".canSpawnNatural()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L421 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_canusestoreperk": ".canUseStorePerk()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L387 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_getlandname": ".getLandName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L433 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_getlandowner": ".getLandOwner()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L439 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_initonload": ".initOnLoad()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L260 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_isclaimed": ".isClaimed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L331 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_ispvpallowed": ".isPvpAllowed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L336 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationhandler_landsintegrationhandler": ".LandsIntegrationHandler()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L256 | neighbors=[LandsIntegrationHandler]
- "manager_landsintegrationmanager_landsintegrationmanager_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L34 | neighbors=[LandsIntegrationManager]
- "manager_landsintegrationmanager_landsintegrationmanager_landsintegrationmanager": ".LandsIntegrationManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L32 | neighbors=[LandsIntegrationManager]
- "manager_langmanager_langmanager_get": ".get()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/LangManager.java:L26 | neighbors=[LangManager]
- "manager_langmanager_langmanager_getraw": ".getRaw()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/LangManager.java:L34 | neighbors=[LangManager]
- "manager_moderationmanager_moderationmanager_generateswearpattern": ".generateSwearPattern()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L166 | neighbors=[ModerationManager]
- "manager_moderationmanager_moderationmanager_handlequit": ".handleQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L269 | neighbors=[ModerationManager]
- "manager_moderationmanager_moderationmanager_moderationmanager": ".ModerationManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L37 | neighbors=[ModerationManager]
- "manager_moderationmanager_spamentry_spamentry": ".SpamEntry()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L25 | neighbors=[SpamEntry]
- "manager_namecolormanager_namecolormanager_equip": ".equip()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NameColorManager.java:L29 | neighbors=[NameColorManager]
- "manager_namecolormanager_namecolormanager_getequipped": ".getEquipped()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NameColorManager.java:L43 | neighbors=[NameColorManager]
- "manager_namecolormanager_namecolormanager_unequip": ".unequip()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NameColorManager.java:L36 | neighbors=[NameColorManager]
- "manager_nickmanager_nickmanager_getnick": ".getNick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L68 | neighbors=[NickManager]
- "manager_nickmanager_nickmanager_handlelogout": ".handleLogout()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L252 | neighbors=[NickManager]
- "manager_nickmanager_nickmanager_nickmanager": ".NickManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L55 | neighbors=[NickManager]
- "manager_nightvisionmanager_nightvisionmanager_togglenightvision": ".toggleNightVision()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NightVisionManager.java:L40 | neighbors=[NightVisionManager]
- "manager_orderlogger_orderlogger_log": ".log()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderLogger.java:L28 | neighbors=[OrderLogger]
- "manager_orderlogger_orderlogger_orderlogger": ".OrderLogger()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderLogger.java:L18 | neighbors=[OrderLogger]
- "manager_ordermanager_deliveryresult_deliveryresult": ".DeliveryResult()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L468 | neighbors=[DeliveryResult]
- "manager_ordermanager_deliveryresult_iserror": ".isError()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L481 | neighbors=[DeliveryResult]
- "manager_ordermanager_deliveryresult_issuccess": ".isSuccess()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L480 | neighbors=[DeliveryResult]
- "manager_ordermanager_ordermanager_cancelorder": ".cancelOrder()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L209 | neighbors=[OrderManager]
- "manager_ordermanager_ordermanager_checkexpiry": ".checkExpiry()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L299 | neighbors=[OrderManager]
- "manager_ordermanager_ordermanager_getactiveorders": ".getActiveOrders()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L43 | neighbors=[OrderManager]
- "manager_ordermanager_ordermanager_getorder": ".getOrder()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L39 | neighbors=[OrderManager]
- "manager_ordermanager_ordermanager_getordersbyowner": ".getOrdersByOwner()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L50 | neighbors=[OrderManager]
- "manager_ordermanager_ordermanager_loadall": ".loadAll()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L30 | neighbors=[OrderManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-164.json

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
