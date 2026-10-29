# Node Description Batch 28 of 206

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

- "commands_linkcommand_linkcommand": "LinkCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L16 | neighbors=[LinkCommand.java, BharatMCSocial, .execute(), .hasPermission(), .LinkCommand(), SimpleCommand]
- "commands_mailcommands_mailcommands": "MailCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MailCommands.java:L16 | neighbors=[MailCommands.java, BharatCore, .clearMail(), .MailCommands(), .readMail(), .sendMail()]
- "commands_mentionscommand": "MentionsCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MentionsCommand.java:L1 | neighbors=[BharatCore, MentionsCommand, Player, PlayerProfile, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_namecolorcommand_namecolorcommand": "NameColorCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NameColorCommand.java:L13 | neighbors=[NameColorCommand.java, BharatCore, .nameColor(), .NameColorCommand(), .resetNameColor(), .setNameColor()]
- "commands_networkcommand": "NetworkCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/NetworkCommand.java:L1 | neighbors=[BharatPVP, NetworkCommand, Gson, JsonObject, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_parkourcommand": "ParkourCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/ParkourCommand.java:L1 | neighbors=[BaseCommand, ParkourCommand, DeluxeHubPlugin, ModuleType, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_parkourcommand_parkourcommand": "ParkourCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/ParkourCommand.java:L16 | neighbors=[ParkourCommand.java, BaseCommand, .onDefault(), .onStatus(), .ParkourCommand(), DeluxeHubPlugin]
- "commands_pingcommand": "PingCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PingCommand.java:L1 | neighbors=[BharatCore, PingCommand, Player, Sound, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_profilecommand": "ProfileCommand.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L1 | neighbors=[BharatMCSocial, ProfileCommand, LegacyComponentSerializer, Player, SimpleCommand, e77f6ba Permanent backup of BharatMC V5…]
- "commands_rematchcommand": "RematchCommand.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/RematchCommand.java:L1 | neighbors=[BharatPVP, bukkit, RematchCommand, MapManager, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_setparkourspawncommand": "SetParkourSpawnCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/SetParkourSpawnCommand.java:L1 | neighbors=[BaseCommand, SetParkourSpawnCommand, DeluxeHubPlugin, ModuleType, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_shardscommands": "ShardsCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ShardsCommands.java:L1 | neighbors=[BharatCore, ShardsCommands, OfflinePlayer, Player, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_tagscommand": "TagsCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TagsCommand.java:L1 | neighbors=[BharatCore, TagsCommand, Player, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_tagscommand_tagscommand": "TagsCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TagsCommand.java:L12 | neighbors=[TagsCommand.java, BharatCore, .resetTag(), .setTag(), .tags(), .TagsCommand()]
- "commands_teleportcommands_teleportcommands": "TeleportCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeleportCommands.java:L14 | neighbors=[TeleportCommands.java, BharatCore, .back(), .backList(), .getMaxBacks(), .TeleportCommands()]
- "commands_votecommand": "VoteCommand.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/VoteCommand.java:L1 | neighbors=[BharatSync, CommandExecutor, VoteCommand, MessageManager, Player, e77f6ba Permanent backup of BharatMC V5…]
- "commands_warpcommands": "WarpCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WarpCommands.java:L1 | neighbors=[BharatCore, WarpCommands, Location, Player, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "commands_warrantcommand": "WarrantCommand.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/WarrantCommand.java:L1 | neighbors=[BharatPolice, bukkit, WarrantCommand, Player, WarrantManager, 85d4ed9 Add Data Import/Export feature]
- "commands_warrantcommand_warrantcommand": "WarrantCommand" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/WarrantCommand.java:L12 | neighbors=[WarrantCommand.java, BharatPolice, .issueWarrant(), .revokeWarrant(), .WarrantCommand(), WarrantManager]
- "commit:repo:github.com/brdshado/BharatMC@44ad086b76488717fdfbd853bb897f07ac5a38db": "44ad086 fix(core): remove terrain wait freeze, remove 250ms position spam, remo…" | kind=Commit | source=git | neighbors=[BharatMC, 41123c8 fix(embedded): fix LoginStart b…, EmbeddedAuthSession.java, BharatLogin.java, RedirectUtil.java, 67962b1 clean: completely purge present…]
- "commit:repo:github.com/brdshado/BharatMC@67962b135ccb7fb3c59daa2926ff38dfae708b9c": "67962b1 clean: completely purge presentation, require-ping, and heavy password …" | kind=Commit | source=git | neighbors=[BharatMC, 44ad086 fix(core): remove terrain wait …, EmbeddedAuthSession.java, BharatLogin.java, AuthPresentationManager.java, 81a9df8 clean: remove bloated 1.13 chec…]
- "commit:repo:github.com/brdshado/BharatMC@be2031a2424bbb4d3cdab02a01fe71f0fe5ec9db": "be2031a Fix 1.20.2-1.20.4 RegistryData codec, 1.16.2-1.18.2 dimension tag, and …" | kind=Commit | source=git | neighbors=[5b9f34e Fix ItemFrame entity IDs, metad…, BharatMC, 84960bb Fix 1.21.2-1.21.4 held_item_slo…, EmbeddedAuthPacketCodec.java, AbstractProtocolAdapter.java, PreConfigProtocolAdapter.java]
- "commit:repo:github.com/brdshado/BharatMC@c6913abab91d9fdf80d2332fdbe0b4da58defa2d": "c6913ab fix(login): remove waiting limbo loop and auto-recover auth-limbo regis…" | kind=Commit | source=git | neighbors=[8ca08e3 fix(compatibility): use reflect…, BharatMC, 46b2e6f fix(fallback): disconnect playe…, EmbeddedAuthCoordinator.java, BharatLogin.java, RedirectUtil.java]
- "commit:repo:github.com/brdshado/BharatMC@c8cd2a2dbc0d7caa986451a08888471a4fea4532": "c8cd2a2 feat: shortlink redirection system and admin manager for bmc.best" | kind=Commit | source=git | neighbors=[84960bb Fix 1.21.2-1.21.4 held_item_slo…, build.gradle, BharatMC, 44f2d67 fix(login): resolve auth-limbo …, FlyManager.java, PvPState.java]
- "commit:repo:github.com/brdshado/BharatMC@c8edcdee469d5b045803faecf395fc58eab16872": "c8edcde Fix VoteReminder async and use Redis Pub/Sub for daily vote status fetc…" | kind=Commit | source=git | neighbors=[BharatMC, BMCCommand.java, 166e706 Fix missing listener block for …, VoteReminderManager.java, RedisSyncManager.java, e8bab6a Update AuthUtils for multiple J…]
- "config_configmanager_configmanager_automerge": ".autoMerge()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L943 | neighbors=[ConfigManager, .findEndOfSection(), .toYamlValueString(), .loadCoinsConfig(), .loadConfig(), .loadVerificationConfig()]
- "config_configmanager_configmanager_loadcoinsconfig": ".loadCoinsConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L740 | neighbors=[ConfigManager, .getCoinsConfig(), .autoMerge(), .requireKey(), .loadConfig(), .reloadCoinsConfig()]
- "config_configmanager_configmanager_loadverificationconfig": ".loadVerificationConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L703 | neighbors=[ConfigManager, .getVerificationConfig(), .loadConfig(), .autoMerge(), .requireKey(), .reloadVerificationConfig()]
- "config_configmigrator_configmigrator_migrateconfig": ".migrateConfig()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L76 | neighbors=[ConfigMigrator, .addMissingEntries(), .getFileNameForType(), .apply(), .getSourceVersion(), .getTargetVersion()]
- "configs_inventoryconfigmanager_inventoryconfigmanager_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L157 | neighbors=[InventoryConfigManager, .checkAndFix(), .checkClickCommands(), .configure(), .save(), .saveKitItemOnConfig()]
- "configs_mainconfigmanager": "MainConfigManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, CommonConfig, MainConfigManager, FileConfiguration, Kit, PlayerKits2]
- "configs_messagesconfigmanager": "MessagesConfigManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, CommonConfig, MessagesConfigManager, FileConfiguration, MessagesManager, PlayerKits2]
- "contract_contractservice_contractservice": "ContractService" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/contract/ContractService.java:L17 | neighbors=[ContractService.java, BmcBountyPlugin, .assignContracts(), .ContractService(), .start(), .stop()]
- "cooldownmanager": "CooldownManager" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, DeluxeHubPlugin, BharatRTP.java, BharatRTP, Module.java, Module]
- "crypto_ecdhkeymanager_ecdhkeymanager_getorgeneratekeypair": ".getOrGenerateKeyPair()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L63 | neighbors=[ECDHKeyManager, .decrypt(), .encrypt(), .generateAndSaveKeyPair(), .loadKeyPair(), .getPublicKeyBase64()]
- "database_databasemanager_databasemanager_loghistoricalip": ".logHistoricalIp()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L560 | neighbors=[DatabaseManager, .initializeWebAccountPassword(), .err(), .getConnection(), .register(), .updateLogin()]
- "decimalformat": "DecimalFormat" | kind=code-symbol | neighbors=[PluginConfig.java, PluginConfig, EconomyManager.java, EconomyManager, Text.java, Text]
- "dependencies_metrics_jsonobject_tostring": ".toString()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L914 | neighbors=[JsonObject, .appendField(), .build(), .escape(), .Metrics(), .sendData()]
- "dependencies_metrics_metricsbase_submitdata": ".submitData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L336 | neighbors=[MetricsBase, .startSubmitting(), .getRequestJsonObject(), .appendField(), .build(), .sendData()]
- "discord_bot_index": "index.js" | kind=code-symbol | source=Plugins/bharatmc-login/discord-bot/index.js:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, client, { Client, GatewayIntentBits, ActionRowB…, config, Redis, sub]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-027.json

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
