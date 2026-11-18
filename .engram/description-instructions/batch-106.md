# Node Description Batch 107 of 127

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

- "protocol_protocoladapterregistry_protocoladapterregistry_get": ".get()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapterRegistry.java:L68 | neighbors=[ProtocolAdapterRegistry]
- "protocol_protocoladapterregistry_protocoladapterregistry_protocoladapterregistry": ".ProtocolAdapterRegistry()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapterRegistry.java:L62 | neighbors=[ProtocolAdapterRegistry]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest_inspect113packetmappings": ".inspect113PacketMappings()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L336 | neighbors=[ProtocolCompatibilityInspectionTest]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest_supportedversions": ".supportedVersions()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L18 | neighbors=[ProtocolCompatibilityInspectionTest]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest_testmodern1212packetidintegrity": ".testModern1212PacketIdIntegrity()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L228 | neighbors=[ProtocolCompatibilityInspectionTest]
- "publickey": "PublicKey" | kind=code-symbol | neighbors=[ECDHKeyManager]
- "query_vps_db_main": "main()" | kind=code-symbol | source=query_vps_db.js:L4 | neighbors=[query_vps_db.js]
- "query_vps_db_nodessh": "{ NodeSSH }" | kind=code-symbol | source=query_vps_db.js:L1 | neighbors=[query_vps_db.js]
- "query_vps_db_path": "path" | kind=code-symbol | source=query_vps_db.js:L2 | neighbors=[query_vps_db.js]
- "query_zodi_db_client": "{ Client }" | kind=code-symbol | source=query_zodi_db.js:L1 | neighbors=[query_zodi_db.js]
- "query_zodi_db_run": "run()" | kind=code-symbol | source=query_zodi_db.js:L8 | neighbors=[query_zodi_db.js]
- "read_db_settings_main": "main()" | kind=code-symbol | source=read_db_settings.js:L4 | neighbors=[read_db_settings.js]
- "read_db_settings_nodessh": "{ NodeSSH }" | kind=code-symbol | source=read_db_settings.js:L1 | neighbors=[read_db_settings.js]
- "read_db_settings_path": "path" | kind=code-symbol | source=read_db_settings.js:L2 | neighbors=[read_db_settings.js]
- "real_annotate_annotate": "annotate()" | kind=code-symbol | source=real_annotate.py:L6 | neighbors=[real_annotate.py]
- "redis_redissyncmanager_redissyncmanager_handlemessage": ".handleMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L176 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_processbroadcastmessage": ".processBroadcastMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/redis/RedisSyncManager.java:L69 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_processredismessage": ".processRedisMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/redis/RedisSyncManager.java:L83 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_requesteventsync": ".requestEventSync()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L143 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_requestvotestatus": ".requestVoteStatus()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L158 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_senddeliveryconfirmation": ".sendDeliveryConfirmation()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L313 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_sendglobalbroadcast": ".sendGlobalBroadcast()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L347 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_sendpersonalmessageacrossnetwork": ".sendPersonalMessageAcrossNetwork()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L363 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L381 | neighbors=[RedisSyncManager]
- "redis_socialeventenvelope_socialeventenvelope_istargetedtoproxy": ".isTargetedToProxy()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L121 | neighbors=[SocialEventEnvelope]
- "redis_socialeventenvelope_socialeventenvelope_parse": ".parse()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L79 | neighbors=[SocialEventEnvelope]
- "redis_socialeventenvelope_socialeventenvelope_socialeventenvelope": ".SocialEventEnvelope()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L56 | neighbors=[SocialEventEnvelope]
- "redis_socialeventenvelope_socialeventenvelope_tostring": ".toString()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L125 | neighbors=[SocialEventEnvelope]
- "redis_socialredismanager_linkcoderesult_linkcoderesult": ".LinkCodeResult()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L142 | neighbors=[LinkCodeResult]
- "redis_socialredismanager_socialredismanager_connect": ".connect()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L28 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_isclosed": ".isClosed()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L248 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L243 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_socialredismanager": ".SocialRedisManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L23 | neighbors=[SocialRedisManager]
- "redis_socialstreamconsumer_socialstreamconsumer_gettotalacked": ".getTotalAcked()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L284 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_gettotalnonfoundation": ".getTotalNonFoundation()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L286 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_gettotalparseerrors": ".getTotalParseErrors()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L285 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_gettotalreceived": ".getTotalReceived()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L283 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_socialstreamconsumer": ".SocialStreamConsumer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L40 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_start": ".start()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L47 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_stop": ".stop()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L62 | neighbors=[SocialStreamConsumer]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-106.json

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
