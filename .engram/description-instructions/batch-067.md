# Node Description Batch 68 of 119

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

- "check_stream": "check_stream.py" | kind=code-symbol | source=check_stream.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]
- "check_velocity_keys_main": "main()" | kind=code-symbol | source=check_velocity_keys.js:L4 | neighbors=[check_velocity_keys.js]
- "check_velocity_keys_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_velocity_keys.js:L1 | neighbors=[check_velocity_keys.js]
- "check_velocity_keys_ssh": "ssh" | kind=code-symbol | source=check_velocity_keys.js:L2 | neighbors=[check_velocity_keys.js]
- "check_vps_db_main": "main()" | kind=code-symbol | source=check_vps_db.js:L4 | neighbors=[check_vps_db.js]
- "check_vps_db_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_vps_db.js:L1 | neighbors=[check_vps_db.js]
- "check_vps_db_ssh": "ssh" | kind=code-symbol | source=check_vps_db.js:L2 | neighbors=[check_vps_db.js]
- "check_vps_jvms_main": "main()" | kind=code-symbol | source=check_vps_jvms.js:L4 | neighbors=[check_vps_jvms.js]
- "check_vps_jvms_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_vps_jvms.js:L1 | neighbors=[check_vps_jvms.js]
- "check_vps_jvms_ssh": "ssh" | kind=code-symbol | source=check_vps_jvms.js:L2 | neighbors=[check_vps_jvms.js]
- "check_vps_social_runtime": "check_vps_social_runtime.py" | kind=code-symbol | source=check_vps_social_runtime.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]
- "check_vps_tools_main": "main()" | kind=code-symbol | source=check_vps_tools.js:L4 | neighbors=[check_vps_tools.js]
- "check_vps_tools_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_vps_tools.js:L1 | neighbors=[check_vps_tools.js]
- "check_vps_tools_ssh": "ssh" | kind=code-symbol | source=check_vps_tools.js:L2 | neighbors=[check_vps_tools.js]
- "check_xinfo_groups": "check_xinfo_groups.py" | kind=code-symbol | source=check_xinfo_groups.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]
- "cidrrange": "CidrRange" | kind=code-symbol | neighbors=[AntiVpnManager]
- "cluster_clustercoordinator_clustercoordinator_acquirelease": ".acquireLease()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L48 | neighbors=[ClusterCoordinator]
- "cluster_clustercoordinator_clustercoordinator_broadcastdisconnect": ".broadcastDisconnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L185 | neighbors=[ClusterCoordinator]
- "cluster_clustercoordinator_clustercoordinator_clustercoordinator": ".ClusterCoordinator()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L38 | neighbors=[ClusterCoordinator]
- "cluster_clustercoordinator_clustercoordinator_handleclustermessage": ".handleClusterMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L138 | neighbors=[ClusterCoordinator]
- "cluster_clustercoordinator_clustercoordinator_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L203 | neighbors=[ClusterCoordinator]
- "clustercoordinator": "ClusterCoordinator" | kind=code-symbol | neighbors=[BharatLogin]
- "coinflip_coinflipplugin_coinflipplugin_getapi": ".getApi()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L134 | neighbors=[CoinFlipPlugin]
- "coinflip_coinflipplugin_coinflipplugin_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L119 | neighbors=[CoinFlipPlugin]
- "coinflip_coinflipplugin_coinflipplugin_reloadcoinflip": ".reloadCoinFlip()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L126 | neighbors=[CoinFlipPlugin]
- "command_authcommand_authcommand_authcommand": ".AuthCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L17 | neighbors=[AuthCommand]
- "command_authcommand_authcommand_findserver": ".findServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1022 | neighbors=[AuthCommand]
- "command_authcommand_authcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L26 | neighbors=[AuthCommand]
- "command_baseauthcommand_baseauthcommand_baseauthcommand": ".BaseAuthCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L17 | neighbors=[BaseAuthCommand]
- "command_baseauthcommand_baseauthcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L62 | neighbors=[BaseAuthCommand]
- "command_bountycommand_bountycommand_bountycommand": ".BountyCommand()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L31 | neighbors=[BountyCommand]
- "command_coinflipcommand_coinflipcommand_coinflipcommand": ".CoinFlipCommand()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L25 | neighbors=[CoinFlipCommand]
- "command_coinflipcommand_coinflipcommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L105 | neighbors=[CoinFlipCommand]
- "command_usercommandrouter_usercommandrouter_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L41 | neighbors=[UserCommandRouter]
- "command_usercommandrouter_usercommandrouter_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L36 | neighbors=[UserCommandRouter]
- "command_usercommandrouter_usercommandrouter_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L50 | neighbors=[UserCommandRouter]
- "command_usercommandrouter_usercommandrouter_usercommandrouter": ".UserCommandRouter()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L15 | neighbors=[UserCommandRouter]
- "commands_bmccommand_bmccommand_bmccommand": ".BMCCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L33 | neighbors=[BMCCommand]
- "commands_bmcvcommand_bmcvcommand_bmcvcommand": ".BMCVCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L29 | neighbors=[BMCVCommand]
- "commands_bmcvelocitycommand_bmcvelocitycommand_bmcvelocitycommand": ".BMCVelocityCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVelocityCommand.java:L21 | neighbors=[BMCVelocityCommand]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-067.json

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
