# Node Description Batch 80 of 118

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

- "integrations_kitintegrationmanager_kitresult_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L79 | neighbors=[KitResult]
- "integrations_kitintegrationmanager_kitresult_issuccess": ".isSuccess()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L77 | neighbors=[KitResult]
- "integrations_kitintegrationmanager_kitresult_kitresult": ".KitResult()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L67 | neighbors=[KitResult]
- "integrations_kitintegrationmanager_kitresult_shouldfallback": ".shouldFallback()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L78 | neighbors=[KitResult]
- "integrations_kitscanner_kitscanner_serializeitems": ".serializeItems()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitScanner.java:L22 | neighbors=[KitScanner]
- "integrations_kitsyncmanager_kitsyncmanager_getlinkedkits": ".getLinkedKits()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L77 | neighbors=[KitSyncManager]
- "integrations_kitsyncmanager_kitsyncmanager_getlinksconfig": ".getLinksConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L56 | neighbors=[KitSyncManager]
- "integrations_kitsyncmanager_kitsyncmanager_getoverrides": ".getOverrides()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L101 | neighbors=[KitSyncManager]
- "integrations_kitsyncmanager_kitsyncmanager_getproductsuggestions": ".getProductSuggestions()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L259 | neighbors=[KitSyncManager]
- "internal_genericcallback_genericcallback_ondone": ".onDone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GenericCallback.java:L5 | neighbors=[GenericCallback]
- "internal_givekitinstructions_givekitinstructions_givekitinstructions": ".GiveKitInstructions()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L10 | neighbors=[GiveKitInstructions]
- "internal_givekitinstructions_givekitinstructions_isfromcommand": ".isFromCommand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L24 | neighbors=[GiveKitInstructions]
- "internal_givekitinstructions_givekitinstructions_isignorepermission": ".isIgnorePermission()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L40 | neighbors=[GiveKitInstructions]
- "internal_givekitinstructions_givekitinstructions_isignorerequirements": ".isIgnoreRequirements()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L48 | neighbors=[GiveKitInstructions]
- "internal_givekitinstructions_givekitinstructions_isrequirementssatisfied": ".isRequirementsSatisfied()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L32 | neighbors=[GiveKitInstructions]
- "internal_givekitinstructions_givekitinstructions_setfromcommand": ".setFromCommand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L28 | neighbors=[GiveKitInstructions]
- "internal_givekitinstructions_givekitinstructions_setignorepermission": ".setIgnorePermission()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L44 | neighbors=[GiveKitInstructions]
- "internal_givekitinstructions_givekitinstructions_setignorerequirements": ".setIgnoreRequirements()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L52 | neighbors=[GiveKitInstructions]
- "internal_givekitinstructions_givekitinstructions_setrequirementssatisfied": ".setRequirementsSatisfied()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L36 | neighbors=[GiveKitInstructions]
- "internal_kitposition_kitposition_getinventoryname": ".getInventoryName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitPosition.java:L21 | neighbors=[KitPosition]
- "internal_kitposition_kitposition_getslot": ".getSlot()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitPosition.java:L13 | neighbors=[KitPosition]
- "internal_kitposition_kitposition_kitposition": ".KitPosition()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitPosition.java:L8 | neighbors=[KitPosition]
- "internal_kitposition_kitposition_setinventoryname": ".setInventoryName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitPosition.java:L25 | neighbors=[KitPosition]
- "internal_kitposition_kitposition_setslot": ".setSlot()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitPosition.java:L17 | neighbors=[KitPosition]
- "internal_kitvariable_kitvariable_getvalue": ".getValue()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitVariable.java:L20 | neighbors=[KitVariable]
- "internal_kitvariable_kitvariable_getvariable": ".getVariable()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitVariable.java:L12 | neighbors=[KitVariable]
- "internal_kitvariable_kitvariable_kitvariable": ".KitVariable()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitVariable.java:L7 | neighbors=[KitVariable]
- "internal_kitvariable_kitvariable_setvalue": ".setValue()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitVariable.java:L24 | neighbors=[KitVariable]
- "internal_kitvariable_kitvariable_setvariable": ".setVariable()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitVariable.java:L16 | neighbors=[KitVariable]
- "internal_playerkitsmessageresult_playerkitsmessageresult_error": ".error()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L34 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L14 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_iserror": ".isError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L22 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_isproceedtobuy": ".isProceedToBuy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L38 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_playerkitsmessageresult": ".PlayerKitsMessageResult()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L9 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_seterror": ".setError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L26 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_setmessage": ".setMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L18 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_setproceedtobuy": ".setProceedToBuy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L42 | neighbors=[PlayerKitsMessageResult]
- "internal_playerkitsmessageresult_playerkitsmessageresult_success": ".success()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L30 | neighbors=[PlayerKitsMessageResult]
- "internal_simplecallback_simplecallback_ondone": ".onDone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/SimpleCallback.java:L5 | neighbors=[SimpleCallback]
- "internal_updatecheckerresult_updatecheckerresult_error": ".error()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L25 | neighbors=[UpdateCheckerResult]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-079.json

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
