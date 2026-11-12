# Node Description Batch 74 of 127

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

- "check_missing_usecallback_path": "path" | kind=code-symbol | source=check_missing_usecallback.js:L2 | neighbors=[check_missing_usecallback.js]
- "check_missing_usecallback_problematic": "problematic" | kind=code-symbol | source=check_missing_usecallback.js:L20 | neighbors=[check_missing_usecallback.js]
- "check_missing_usecallback_walk": "walk()" | kind=code-symbol | source=check_missing_usecallback.js:L4 | neighbors=[check_missing_usecallback.js]
- "check_pm2_port_main": "main()" | kind=code-symbol | source=check_pm2_port.js:L3 | neighbors=[check_pm2_port.js]
- "check_pm2_port_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_pm2_port.js:L1 | neighbors=[check_pm2_port.js]
- "check_pools_check": "check()" | kind=code-symbol | source=check_pools.js:L3 | neighbors=[check_pools.js]
- "check_pools_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_pools.js:L1 | neighbors=[check_pools.js]
- "check_prods_check": "check()" | kind=code-symbol | source=check_prods.js:L3 | neighbors=[check_prods.js]
- "check_prods_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_prods.js:L1 | neighbors=[check_prods.js]
- "check_recent_orders_checkrecentorders": "checkRecentOrders()" | kind=code-symbol | source=check_recent_orders.js:L3 | neighbors=[check_recent_orders.js]
- "check_recent_orders_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_recent_orders.js:L1 | neighbors=[check_recent_orders.js]
- "check_servers_check": "check()" | kind=code-symbol | source=check_servers.js:L3 | neighbors=[check_servers.js]
- "check_servers_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_servers.js:L1 | neighbors=[check_servers.js]
- "check_vps_data_main": "main()" | kind=code-symbol | source=check_vps_data.js:L3 | neighbors=[check_vps_data.js]
- "check_vps_data_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_vps_data.js:L1 | neighbors=[check_vps_data.js]
- "check_vps_order75_check": "check()" | kind=code-symbol | source=check_vps_order75.js:L4 | neighbors=[check_vps_order75.js]
- "check_vps_order75_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_vps_order75.js:L1 | neighbors=[check_vps_order75.js]
- "check_vps_order75_ssh": "ssh" | kind=code-symbol | source=check_vps_order75.js:L2 | neighbors=[check_vps_order75.js]
- "check_whois_checkwhois": "checkWhois()" | kind=code-symbol | source=check_whois.js:L3 | neighbors=[check_whois.js]
- "check_whois_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_whois.js:L1 | neighbors=[check_whois.js]
- "check_zodi_days_main": "main()" | kind=code-symbol | source=check_zodi_days.js:L3 | neighbors=[check_zodi_days.js]
- "check_zodi_days_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_zodi_days.js:L1 | neighbors=[check_zodi_days.js]
- "check_zodi_main": "main()" | kind=code-symbol | source=check_zodi.js:L3 | neighbors=[check_zodi.js]
- "check_zodi_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_zodi.js:L1 | neighbors=[check_zodi.js]
- "check_zodi_stats_main": "main()" | kind=code-symbol | source=check_zodi_stats.js:L3 | neighbors=[check_zodi_stats.js]
- "check_zodi_stats_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_zodi_stats.js:L1 | neighbors=[check_zodi_stats.js]
- "check_zodi_status_main": "main()" | kind=code-symbol | source=check_zodi_status.js:L3 | neighbors=[check_zodi_status.js]
- "check_zodi_status_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_zodi_status.js:L1 | neighbors=[check_zodi_status.js]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-073.json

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
