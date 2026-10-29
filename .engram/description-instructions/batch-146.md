# Node Description Batch 147 of 206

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

- "hooks_papishortexpansion_papishortexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShortExpansion.java:L26 | neighbors=[PAPIShortExpansion]
- "hooks_papishortexpansion_papishortexpansion_onrequest": ".onRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShortExpansion.java:L28 | neighbors=[PAPIShortExpansion]
- "hooks_papishortexpansion_papishortexpansion_papishortexpansion": ".PAPIShortExpansion()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShortExpansion.java:L18 | neighbors=[PAPIShortExpansion]
- "hooks_papishortexpansion_papishortexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShortExpansion.java:L23 | neighbors=[PAPIShortExpansion]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_bankbalance": ".bankBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L181 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_bankdeposit": ".bankDeposit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L196 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_bankhas": ".bankHas()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L186 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_bankwithdraw": ".bankWithdraw()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L191 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_createbank": ".createBank()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L166 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_createplayeraccount": ".createPlayerAccount()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L226 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_currencynameplural": ".currencyNamePlural()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L46 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_currencynamesingular": ".currencyNameSingular()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L51 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_deletebank": ".deleteBank()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L176 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_format": ".format()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L41 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_fractionaldigits": ".fractionalDigits()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L36 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_getbanks": ".getBanks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L221 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_getname": ".getName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L26 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_hasaccount": ".hasAccount()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L56 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_hasbanksupport": ".hasBankSupport()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L31 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_isbankmember": ".isBankMember()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L211 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_isbankowner": ".isBankOwner()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L201 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L21 | neighbors=[VaultEconomyProvider]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_vaulteconomyprovider": ".VaultEconomyProvider()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L17 | neighbors=[VaultEconomyProvider]
- "hooks_worldguardhook_worldguardhook_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/WorldGuardHook.java:L24 | neighbors=[WorldGuardHook]
- "hooks_worldguardhook_worldguardhook_ispvpallowed": ".isPvpAllowed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/WorldGuardHook.java:L33 | neighbors=[WorldGuardHook]
- "hooks_worldguardhook_worldguardhook_worldguardhook": ".WorldGuardHook()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/WorldGuardHook.java:L15 | neighbors=[WorldGuardHook]
- "hotbar_hotbaritem_hotbaritem_getkey": ".getKey()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L63 | neighbors=[HotbarItem]
- "hotbar_hotbaritem_hotbaritem_getpermission": ".getPermission()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L75 | neighbors=[HotbarItem]
- "hotbar_hotbaritem_hotbaritem_hotbaritem": ".HotbarItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L36 | neighbors=[HotbarItem]
- "hotbar_hotbaritem_hotbaritem_setallowmovement": ".setAllowMovement()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L71 | neighbors=[HotbarItem]
- "hotbar_hotbaritem_hotbaritem_setconfigurationsection": ".setConfigurationSection()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L87 | neighbors=[HotbarItem]
- "hotbar_hotbaritem_hotbaritem_setpermission": ".setPermission()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L79 | neighbors=[HotbarItem]
- "hotbar_hotbarmanager_hotbarmanager_gethotbaritems": ".getHotbarItems()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L68 | neighbors=[HotbarManager]
- "hotbar_hotbarmanager_hotbarmanager_hotbarmanager": ".HotbarManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L27 | neighbors=[HotbarManager]
- "hotbar_playerhider_playerhider_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/PlayerHider.java:L66 | neighbors=[PlayerHider]
- "hotbar_playerhider_playerhider_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/PlayerHider.java:L41 | neighbors=[PlayerHider]
- "hotbar_playerhider_playerhider_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/PlayerHider.java:L112 | neighbors=[PlayerHider]
- "hotbar_playerhider_playerhider_playerhider": ".PlayerHider()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/PlayerHider.java:L37 | neighbors=[PlayerHider]
- "http_apiclient_apiclient_apiclient": ".ApiClient()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L35 | neighbors=[ApiClient]
- "http_apiclient_apiclient_fetchplayerdailystatus": ".fetchPlayerDailyStatus()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L469 | neighbors=[ApiClient]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-146.json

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
