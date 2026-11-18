# Node Description Batch 23 of 127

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

- "commands_bmccommand_bmccommand_createplaceholders": ".createPlaceholders()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L948 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins(), .notifyPlayerCoinChange()]
- "commands_bmcvelocitycommand": "BMCVelocityCommand.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVelocityCommand.java:L1 | neighbors=[BharatSyncVelocity, BMCVelocityCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_bmcvelocitycommand_bmcvelocitycommand": "BMCVelocityCommand" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVelocityCommand.java:L16 | neighbors=[BMCVelocityCommand.java, BharatSyncVelocity, .BMCVelocityCommand(), .createCommand()]
- "commands_linkcommand_linkcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L24 | neighbors=[LinkCommand, .fallbackToRedis(), .sendAlreadyLinkedMessage(), .sendLinkCodeMessage()]
- "commands_linkcommand_linkcommand_fallbacktoredis": ".fallbackToRedis()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L64 | neighbors=[LinkCommand, .execute(), .sendAlreadyLinkedMessage(), .sendLinkCodeMessage()]
- "commit:repo:github.com/brdshado/BharatMC@23c57b5ebb1cf2f14c115592d324ac74e6d0a02e": "23c57b5 build: set targetJavaVersion to 21 for cloud runner compatibility" | kind=Commit | source=git | neighbors=[BharatMC, 4a89de1 build: track gradle-wrapper.jar…, d1ffa97 chore: ignore build and gradle …, build.gradle]
- "commit:repo:github.com/brdshado/BharatMC@2be366c4c38bfeab2039e58b1c23c5edf53f5a0b": "2be366c feat(login): handle force_logout event and disconnect user immediately" | kind=Commit | source=git | neighbors=[BharatMC, 8fcf5af chore: cleanup scrap files, upd…, 419b270 fix(login): pause 24h cracked s…, StoreSyncManager.java]
- "commit:repo:github.com/brdshado/BharatMC@356cf713cad2e5810f7f5b1691b8c7f19eb49378": "356cf71 Add purple ANSI colors to debug logs and debug box" | kind=Commit | source=git | neighbors=[BharatMC, 48af006 Update bmc submodule reference, 80ab7ec Fix debug mode parsing for bool…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@46b2e6fe6a173215c28da4c08cb5f741337f6d2b": "46b2e6f fix(fallback): disconnect players cleanly when all backend lobbies are …" | kind=Commit | source=git | neighbors=[BharatMC, e2071f4 fix(fallback): pass through act…, c6913ab fix(login): remove waiting limb…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@47211afeba26dac50a95ec98d4e054d55e9f9d0c": "47211af fix(analytics): accurately classify read timeouts and disconnect reason…" | kind=Commit | source=git | neighbors=[BharatMC, 6404f60 feat(core): implement robust li…, 56d68d5 chore: update bmc submodule wit…, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@4efc42e5b79c9a30b53692cf0b1fad7ecaccc965": "4efc42e fix: remove all remaining websocket calls from PlayerConnectionListener…" | kind=Commit | source=git | neighbors=[BharatMC, 76592c3 fix: resolve [Missing: msg.sent…, d4ba41e feat: pure redis social plugin,…, PlayerConnectionListener.java]
- "commit:repo:github.com/brdshado/BharatMC@6041193c28140f9b1be9e47bb845b246457c3f99": "6041193 fix(build): run entire pipeline on Java 25 required by velocityctd 4.1.…" | kind=Commit | source=git | neighbors=[build.gradle, BharatMC, 0f3e0d7 chore: update bmc submodule wit…, a14b31f fix(build): align Java versions…]
- "commit:repo:github.com/brdshado/BharatMC@61c8f575a7babd98e6142fc700e7478d535a3e40": "61c8f57 fix(telemetry): publish disconnect event with reason and hincrby churn …" | kind=Commit | source=git | neighbors=[BharatMC, d45950e fix(telemetry): make Disconnect…, a07cb44 fix(dashboard): correct server_…, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@76592c3f85d83c6ab74a4d145f4689573db97a11": "76592c3 fix: resolve [Missing: msg.sent-format] and [Missing: msg.format] langu…" | kind=Commit | source=git | neighbors=[4efc42e fix: remove all remaining webso…, BharatMC, d00c268 feat(core): fix Bedrock forms, …, MessageRouter.java]
- "commit:repo:github.com/brdshado/BharatMC@7d33071e64288aa516cce375bfb0c87ef76b9c1f": "7d33071 fix(sync): include connected player details per server in Velocity tele…" | kind=Commit | source=git | neighbors=[BharatMC, 8aa821c Fix ServerPreConnectEvent bypas…, c348095 update(bmc): sync live player c…, ServerAnalyticsTask.java]
- "commit:repo:github.com/brdshado/BharatMC@80ab7ec46e701b8e9dddc83a12a4f168b4d68a54": "80ab7ec Fix debug mode parsing for boolean and map formats" | kind=Commit | source=git | neighbors=[17b125f feat: timezone from config, 5s …, BharatMC, 356cf71 Add purple ANSI colors to debug…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@84a882ed1e30c78c93f01e9e8a489eb06eecb8a0": "84a882e fix: resolve BMC coins not working with AxVaults — add prefix-based cla…" | kind=Commit | source=git | neighbors=[BharatMC, 923c343 feat: complete visitor intellig…, 166e706 Fix missing listener block for …, BharatMCAPIImpl.java]
- "commit:repo:github.com/brdshado/BharatMC@88d8c4fe09b9c14c1c7de09205207fcd59bfd8a5": "88d8c4f build: upgrade CI runner and build config to Java 25" | kind=Commit | source=git | neighbors=[BharatMC, 8ca08e3 fix(compatibility): use reflect…, dc98594 build: configure repo.velocityc…, build.gradle]
- "commit:repo:github.com/brdshado/BharatMC@8aa821cc0ad5c6bd8fba4da12a42932ce861aaa3": "8aa821c Fix ServerPreConnectEvent bypassing auth-limbo-dummy" | kind=Commit | source=git | neighbors=[7d33071 fix(sync): include connected pl…, BharatMC, f3b613c Fix premium players who registe…, BharatLogin.java]
- "commit:repo:github.com/brdshado/BharatMC@956363a9ab02b27fb93ee1901554701bb71cd5c7": "956363a fix(store): bump submodule pointer with fixed modal image layout and cl…" | kind=Commit | source=git | neighbors=[8f0dac4 chore(submodule): bump Bharat-c…, BharatMC, 109e09f chore(submodule): bump bmc poin…, deploy_frontend_vps.js]
- "commit:repo:github.com/brdshado/BharatMC@a07cb44558172d1178fc784a604086987bcafad7": "a07cb44 fix(dashboard): correct server_switch directory de-sync and implement l…" | kind=Commit | source=git | neighbors=[BharatMC, 61c8f57 fix(telemetry): publish disconn…, f18bed0 feat(ticketing): unified multi-…, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@a14b31fdb7fb27efe4a3b77641682a0e1fc609f2": "a14b31f fix(build): align Java versions to LTS Java 21 across bharatmc-login an…" | kind=Commit | source=git | neighbors=[210c25a ci: pre-install in-house bharat…, build.gradle, BharatMC, 6041193 fix(build): run entire pipeline…]
- "commit:repo:github.com/brdshado/BharatMC@a8481005648865cbd5cf6b2d05907479014a1e6f": "a848100 fix(login): add 400ms fail-safe fallback to prevent players getting stu…" | kind=Commit | source=git | neighbors=[BharatMC, 89322c9 fix(core): migrate to native pr…, 91e6163 fix(login): direct intercept Lo…, EmbeddedAuthSession.java]
- "commit:repo:github.com/brdshado/BharatMC@b24248b33b27b68fcaee0619bd849ae4931c839a": "b24248b chore(BharatMC V5.0): automated sync updates on 2026-11-04 00:07:09" | kind=Commit | source=git | neighbors=[769161e chore: update bmc submodule poi…, BharatMC, 31ae42e chore(BharatMC V5.0): automated…, BharatMCVoteVelocity.java]
- "commit:repo:github.com/brdshado/BharatMC@b70c9545b1a964dc138229a384aa86a998c48aff": "b70c954 fix(build): add missing ChannelHandlerContext import in EmbeddedAuthCha…" | kind=Commit | source=git | neighbors=[BharatMC, 91e6163 fix(login): direct intercept Lo…, 41123c8 fix(embedded): fix LoginStart b…, EmbeddedAuthChannelInitializer.java]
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
- "config_socialconfig_socialconfig_load": ".load()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L54 | neighbors=[SocialConfig, .loadDefaults(), .overrideCredentials(), .parseValues()]
- "configs_configsmanager": "ConfigsManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L1 | neighbors=[ConfigsManager, PlayerKits2, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]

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
