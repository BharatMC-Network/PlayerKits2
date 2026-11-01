# Node Description Batch 67 of 119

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

- "build_vps_frontend_ssh": "ssh" | kind=code-symbol | source=build_vps_frontend.js:L2 | neighbors=[build_vps_frontend.js]
- "build_vps_login": "build_vps_login.py" | kind=code-symbol | source=build_vps_login.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]
- "build_with_jdk25_main": "main()" | kind=code-symbol | source=build_with_jdk25.js:L4 | neighbors=[build_with_jdk25.js]
- "build_with_jdk25_nodessh": "{ NodeSSH }" | kind=code-symbol | source=build_with_jdk25.js:L1 | neighbors=[build_with_jdk25.js]
- "build_with_jdk25_ssh": "ssh" | kind=code-symbol | source=build_with_jdk25.js:L2 | neighbors=[build_with_jdk25.js]
- "bukkittask": "BukkitTask" | kind=code-symbol | neighbors=[BukkitSchedulerImpl.java]
- "check_all_pending_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_all_pending.js:L1 | neighbors=[check_all_pending.js]
- "check_all_pending_ssh": "ssh" | kind=code-symbol | source=check_all_pending.js:L2 | neighbors=[check_all_pending.js]
- "check_db_status_checkdb": "checkDb()" | kind=code-symbol | source=check_db_status.js:L3 | neighbors=[check_db_status.js]
- "check_db_status_client": "{ Client }" | kind=code-symbol | source=check_db_status.js:L1 | neighbors=[check_db_status.js]
- "check_docker_images_main": "main()" | kind=code-symbol | source=check_docker_images.js:L4 | neighbors=[check_docker_images.js]
- "check_docker_images_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_docker_images.js:L1 | neighbors=[check_docker_images.js]
- "check_docker_images_ssh": "ssh" | kind=code-symbol | source=check_docker_images.js:L2 | neighbors=[check_docker_images.js]
- "check_docker_main": "main()" | kind=code-symbol | source=check_docker.js:L4 | neighbors=[check_docker.js]
- "check_docker_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_docker.js:L1 | neighbors=[check_docker.js]
- "check_docker_ssh": "ssh" | kind=code-symbol | source=check_docker.js:L2 | neighbors=[check_docker.js]
- "check_groups": "check_groups.py" | kind=code-symbol | source=check_groups.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]
- "check_login_jar_main": "main()" | kind=code-symbol | source=check_login_jar.js:L4 | neighbors=[check_login_jar.js]
- "check_login_jar_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_login_jar.js:L1 | neighbors=[check_login_jar.js]
- "check_login_jar_ssh": "ssh" | kind=code-symbol | source=check_login_jar.js:L2 | neighbors=[check_login_jar.js]
- "check_msgs": "check_msgs.py" | kind=code-symbol | source=check_msgs.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]
- "check_mvn_error_main": "main()" | kind=code-symbol | source=check_mvn_error.js:L4 | neighbors=[check_mvn_error.js]
- "check_mvn_error_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_mvn_error.js:L1 | neighbors=[check_mvn_error.js]
- "check_mvn_error_ssh": "ssh" | kind=code-symbol | source=check_mvn_error.js:L2 | neighbors=[check_mvn_error.js]
- "check_online_players": "check_online_players.py" | kind=code-symbol | source=check_online_players.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]
- "check_pending_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_pending.js:L1 | neighbors=[check_pending.js]
- "check_pending_ssh": "ssh" | kind=code-symbol | source=check_pending.js:L2 | neighbors=[check_pending.js]
- "check_pending_stream": "check_pending_stream.py" | kind=code-symbol | source=check_pending_stream.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]
- "check_redis": "check_redis.py" | kind=code-symbol | source=check_redis.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]
- "check_redis_clients": "check_redis_clients.py" | kind=code-symbol | source=check_redis_clients.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]
- "check_roiz_fixed_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_roiz_fixed.js:L1 | neighbors=[check_roiz_fixed.js]
- "check_roiz_fixed_ssh": "ssh" | kind=code-symbol | source=check_roiz_fixed.js:L2 | neighbors=[check_roiz_fixed.js]
- "check_roiz_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_roiz.js:L1 | neighbors=[check_roiz.js]
- "check_roiz_ssh": "ssh" | kind=code-symbol | source=check_roiz.js:L2 | neighbors=[check_roiz.js]
- "check_roiz_votes_main": "main()" | kind=code-symbol | source=check_roiz_votes.js:L4 | neighbors=[check_roiz_votes.js]
- "check_roiz_votes_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_roiz_votes.js:L1 | neighbors=[check_roiz_votes.js]
- "check_roiz_votes_ssh": "ssh" | kind=code-symbol | source=check_roiz_votes.js:L2 | neighbors=[check_roiz_votes.js]
- "check_schema_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_schema.js:L1 | neighbors=[check_schema.js]
- "check_schema_ssh": "ssh" | kind=code-symbol | source=check_schema.js:L2 | neighbors=[check_schema.js]
- "check_social_keys": "check_social_keys.py" | kind=code-symbol | source=check_social_keys.py:L1 | neighbors=[f95cf5d feat(social): shared redis conn…]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-066.json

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
