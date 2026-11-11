# Node Description Batch 82 of 121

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

- "impl_glistcommand_glistcommand_glistcommand": ".GlistCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/GlistCommand.java:L20 | neighbors=[GlistCommand]
- "impl_glistcommand_glistcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/GlistCommand.java:L24 | neighbors=[GlistCommand]
- "impl_logincommand_logincommand_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LoginCommand.java:L15 | neighbors=[LoginCommand]
- "impl_logincommand_logincommand_logincommand": ".LoginCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LoginCommand.java:L11 | neighbors=[LoginCommand]
- "impl_logoutcommand_logoutcommand_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LogoutCommand.java:L14 | neighbors=[LogoutCommand]
- "impl_logoutcommand_logoutcommand_logoutcommand": ".LogoutCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LogoutCommand.java:L10 | neighbors=[LogoutCommand]
- "impl_premiumcommand_premiumcommand_checkmojang": ".checkMojang()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/PremiumCommand.java:L111 | neighbors=[PremiumCommand]
- "impl_premiumcommand_premiumcommand_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/PremiumCommand.java:L17 | neighbors=[PremiumCommand]
- "impl_premiumcommand_premiumcommand_premiumcommand": ".PremiumCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/PremiumCommand.java:L13 | neighbors=[PremiumCommand]
- "impl_registercommand_registercommand_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/RegisterCommand.java:L16 | neighbors=[RegisterCommand]
- "impl_registercommand_registercommand_registercommand": ".RegisterCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/RegisterCommand.java:L12 | neighbors=[RegisterCommand]
- "impl_supportcommand_supportcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/SupportCommand.java:L22 | neighbors=[SupportCommand]
- "impl_supportcommand_supportcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/SupportCommand.java:L12 | neighbors=[SupportCommand]
- "impl_supportcommand_supportcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/SupportCommand.java:L17 | neighbors=[SupportCommand]
- "impl_twofactorcommand_twofactorcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L23 | neighbors=[TwoFactorCommand]
- "impl_twofactorcommand_twofactorcommand_twofactorcommand": ".TwoFactorCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L19 | neighbors=[TwoFactorCommand]
- "impl_unregistercommand_unregistercommand_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/UnregisterCommand.java:L15 | neighbors=[UnregisterCommand]
- "impl_unregistercommand_unregistercommand_unregistercommand": ".UnregisterCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/UnregisterCommand.java:L11 | neighbors=[UnregisterCommand]
- "integrations_kitintegrationmanager_kitintegrationmanager_getavailablekits": ".getAvailableKits()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L54 | neighbors=[KitIntegrationManager]
- "integrations_kitintegrationmanager_kitintegrationmanager_kitintegrationmanager": ".KitIntegrationManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L19 | neighbors=[KitIntegrationManager]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-081.json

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
