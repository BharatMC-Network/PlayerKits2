# Node Description Batch 23 of 120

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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "commit:repo:github.com/brdshado/BharatMC@88d8c4fe09b9c14c1c7de09205207fcd59bfd8a5": "88d8c4f build: upgrade CI runner and build config to Java 25" | kind=Commit | source=git | neighbors=[BharatMC, 8ca08e3 fix(compatibility): use reflect…, dc98594 build: configure repo.velocityc…, build.gradle]
- "commit:repo:github.com/brdshado/BharatMC@8aa821cc0ad5c6bd8fba4da12a42932ce861aaa3": "8aa821c Fix ServerPreConnectEvent bypassing auth-limbo-dummy" | kind=Commit | source=git | neighbors=[7d33071 fix(sync): include connected pl…, BharatMC, f3b613c Fix premium players who registe…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@956363a9ab02b27fb93ee1901554701bb71cd5c7": "956363a fix(store): bump submodule pointer with fixed modal image layout and cl…" | kind=Commit | source=git | neighbors=[8f0dac4 chore(submodule): bump Bharat-c…, BharatMC, 109e09f chore(submodule): bump bmc poin…, deploy_frontend_vps.js]
- "commit:repo:github.com/brdshado/BharatMC@a07cb44558172d1178fc784a604086987bcafad7": "a07cb44 fix(dashboard): correct server_switch directory de-sync and implement l…" | kind=Commit | source=git | neighbors=[BharatMC, 61c8f57 fix(telemetry): publish disconn…, f18bed0 feat(ticketing): unified multi-…, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@a14b31fdb7fb27efe4a3b77641682a0e1fc609f2": "a14b31f fix(build): align Java versions to LTS Java 21 across bharatmc-login an…" | kind=Commit | source=git | neighbors=[210c25a ci: pre-install in-house bharat…, build.gradle, BharatMC, 6041193 fix(build): run entire pipeline…]
- "commit:repo:github.com/brdshado/BharatMC@a8481005648865cbd5cf6b2d05907479014a1e6f": "a848100 fix(login): add 400ms fail-safe fallback to prevent players getting stu…" | kind=Commit | source=git | neighbors=[91e6163 fix(login): direct intercept Lo…, BharatMC, 89322c9 fix(core): migrate to native pr…, EmbeddedAuthSession.java]
- "commit:repo:github.com/brdshado/BharatMC@b24248b33b27b68fcaee0619bd849ae4931c839a": "b24248b chore(BharatMC V5.0): automated sync updates on 2026-11-04 00:07:09" | kind=Commit | source=git | neighbors=[769161e chore: update bmc submodule poi…, BharatMC, 31ae42e chore(BharatMC V5.0): automated…, BharatMCVoteVelocity.java]
- "commit:repo:github.com/brdshado/BharatMC@b70c9545b1a964dc138229a384aa86a998c48aff": "b70c954 fix(build): add missing ChannelHandlerContext import in EmbeddedAuthCha…" | kind=Commit | source=git | neighbors=[41123c8 fix(embedded): fix LoginStart b…, BharatMC, 91e6163 fix(login): direct intercept Lo…, EmbeddedAuthChannelInitializer.java]
- "commit:repo:github.com/brdshado/BharatMC@c8cd2a2dbc0d7caa986451a08888471a4fea4532": "c8cd2a2 feat: shortlink redirection system and admin manager for bmc.best" | kind=Commit | source=git | neighbors=[BharatMC, 44f2d67 fix(login): resolve auth-limbo …, 84960bb Fix 1.21.2-1.21.4 held_item_slo…, build.gradle]
- "commit:repo:github.com/brdshado/BharatMC@d333a529193417ebca0360a6a793cb472daf005c": "d333a52 fix(telemetry): remove redundant main class event registration to fix s…" | kind=Commit | source=git | neighbors=[d14f352 fix(telemetry): relocate Discon…, BharatMC, 5287c3b fix(telemetry): re-add Disconne…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@d45950e21adb904028ea81ae70384035cc2f7e22": "d45950e fix(telemetry): make DisconnectEvent null-safe and prevent silent proxy…" | kind=Commit | source=git | neighbors=[61c8f57 fix(telemetry): publish disconn…, BharatMC, c3a9f9e fix(telemetry): inject startup …, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@dc985946576e105085104dfa26280a54e8b38b8c": "dc98594 build: configure repo.velocityctd.com repository and 4.1.2-SNAPSHOT" | kind=Commit | source=git | neighbors=[BharatMC, 88d8c4f build: upgrade CI runner and bu…, 4a89de1 build: track gradle-wrapper.jar…, build.gradle]
- "commit:repo:github.com/brdshado/BharatMC@e2071f4e8c922637b0b857ce11a46f096656fab4": "e2071f4 fix(fallback): pass through actual backend kick reason instead of gener…" | kind=Commit | source=git | neighbors=[46b2e6f fix(fallback): disconnect playe…, BharatMC, e973a36 fix(embedded): gracefully handl…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@e3d3d1c7db25080e7ab07c1392d72943785a244e": "e3d3d1c fix(embedded-auth): drop unmapped LOGIN packets in pre-filter to preven…" | kind=Commit | source=git | neighbors=[BharatMC, e580535 fix(embedded-auth): directly pa…, e973a36 fix(embedded): gracefully handl…, EmbeddedAuthChannelInitializer.java]
- "commit:repo:github.com/brdshado/BharatMC@f2bd984b3e1e8d126faa4eab58185c808ab67d12": "f2bd984 fix(social): sync bmc submodule and add Channel AES-256 decryption supp…" | kind=Commit | source=git | neighbors=[9b37567 docs(rules): strengthen no_jar_…, BharatMC, cf927e4 docs(rules): document separate …, ECDHKeyManager.java]
- "commit:repo:github.com/brdshado/BharatMC@f3b613c22adebc333f96f18f0b05f308ba574e2d": "f3b613c Fix premium players who registered on dashboard being treated as cracked" | kind=Commit | source=git | neighbors=[8aa821c Fix ServerPreConnectEvent bypas…, BharatMC, 347fb9e chore: update bmc submodule ref…, BharatLogin.java]
- "comprehensiveplaceholderexpansion": "ComprehensivePlaceholderExpansion" | kind=code-symbol | neighbors=[DonationManager.java, LegacyPlaceholderExpansion, BharatSync.java, BharatSync]
- "config_configmanager_configmanager_checkconfigversion": ".checkConfigVersion()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L266 | neighbors=[ConfigManager, .compareVersions(), .migrateConfig(), .loadConfig()]
- "config_pluginconfig_pluginconfig_getint": ".getInt()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L89 | neighbors=[PluginConfig, .animationSize(), .confirmSize(), .mainSize()]
- "config_pluginconfig_pluginconfig_normalizeinventorysize": ".normalizeInventorySize()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L125 | neighbors=[PluginConfig, .animationSize(), .confirmSize(), .mainSize()]
- "config_serverdetector_serverdetector_logserverinfo": ".logServerInfo()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L142 | neighbors=[ServerDetector, .initialize(), .getAvailableServerNames(), .getDetectedServerName()]
- "config_settings": "Settings.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Settings, FileConfiguration, 85d4ed9 Add Data Import/Export feature]
- "config_socialconfig_socialconfig_load": ".load()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L54 | neighbors=[SocialConfig, .loadDefaults(), .overrideCredentials(), .parseValues()]
- "configs_configsmanager": "ConfigsManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ConfigsManager, PlayerKits2, e77f6ba Permanent backup of BharatMC V5…]
- "configs_messagesconfigmanager_messagesconfigmanager_checkupdate": ".checkUpdate()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L58 | neighbors=[MessagesConfigManager, .getConfig(), .saveConfig(), .MessagesConfigManager()]
- "core_servicelocator_servicelocator_initializeservices": ".initializeServices()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L72 | neighbors=[ServiceLocator, .getInstance(), .getService(), .registerService()]
- "database_databasemanager_databasemanager_get2fasecret": ".get2FASecret()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L698 | neighbors=[DatabaseManager, .err(), .getConnection(), .has2FA()]
- "database_databasemanager_databasemanager_getaccounthistory": ".getAccountHistory()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1149 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getallipwhitelisted": ".getAllIpWhitelisted()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1313 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getallvpnwhitelisted": ".getAllVpnWhitelisted()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1421 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getiphistory": ".getIpHistory()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1171 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getipwhitelistinfo": ".getIpWhitelistInfo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1288 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getprofile": ".getProfile()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1007 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getvpnwhitelistinfo": ".getVpnWhitelistInfo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1396 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getwebpasswordhash": ".getWebPasswordHash()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1220 | neighbors=[DatabaseManager, .err(), .getConnection(), .hasWebAccount()]
- "database_databasemanager_databasemanager_initializetables": ".initializeTables()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L226 | neighbors=[DatabaseManager, .DatabaseManager(), .err(), .getConnection()]
- "database_databasemanager_databasemanager_initializewebaccountpassword": ".initializeWebAccountPassword()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L494 | neighbors=[DatabaseManager, .err(), .getConnection(), .logHistoricalIp()]
- "database_databasemanager_databasemanager_migrate": ".migrate()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L71 | neighbors=[DatabaseManager, .connect(), .execute(), .idColumn()]
- "database_databasemanager_databasemanager_purge": ".purge()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L754 | neighbors=[DatabaseManager, .err(), .getConnection(), .wipeSocialData()]
- "database_databasemanager_databasemanager_readbounty": ".readBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L383 | neighbors=[DatabaseManager, .findBounty(), .newestBounties(), .topBounties()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-022.json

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
