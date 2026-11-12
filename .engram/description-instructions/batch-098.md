# Node Description Batch 99 of 127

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

- "model_kitrequirements_kitrequirements_getextrarequirements": ".getExtraRequirements()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L64 | neighbors=[KitRequirements]
- "model_kitrequirements_kitrequirements_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L40 | neighbors=[KitRequirements]
- "model_kitrequirements_kitrequirements_getprice": ".getPrice()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L56 | neighbors=[KitRequirements]
- "model_kitrequirements_kitrequirements_isonetimerequirements": ".isOneTimeRequirements()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L31 | neighbors=[KitRequirements]
- "model_kitrequirements_kitrequirements_kitrequirements": ".KitRequirements()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L14 | neighbors=[KitRequirements]
- "model_kitrequirements_kitrequirements_setactionsonbuy": ".setActionsOnBuy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L52 | neighbors=[KitRequirements]
- "model_kitrequirements_kitrequirements_setextrarequirements": ".setExtraRequirements()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L68 | neighbors=[KitRequirements]
- "model_kitrequirements_kitrequirements_setmessage": ".setMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L44 | neighbors=[KitRequirements]
- "model_kitrequirements_kitrequirements_setonetimerequirements": ".setOneTimeRequirements()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L35 | neighbors=[KitRequirements]
- "model_kitrequirements_kitrequirements_setprice": ".setPrice()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L60 | neighbors=[KitRequirements]
- "model_playerdata_playerdata_addkit": ".addKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L45 | neighbors=[PlayerData]
- "model_playerdata_playerdata_getkits": ".getKits()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L37 | neighbors=[PlayerData]
- "model_playerdata_playerdata_getuuid": ".getUuid()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L21 | neighbors=[PlayerData]
- "model_playerdata_playerdata_ismodified": ".isModified()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L49 | neighbors=[PlayerData]
- "model_playerdata_playerdata_playerdata": ".PlayerData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L14 | neighbors=[PlayerData]
- "model_playerdata_playerdata_setkits": ".setKits()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L41 | neighbors=[PlayerData]
- "model_playerdata_playerdata_setmodified": ".setModified()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L53 | neighbors=[PlayerData]
- "model_playerdata_playerdata_setname": ".setName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L33 | neighbors=[PlayerData]
- "model_playerdata_playerdata_setuuid": ".setUuid()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L25 | neighbors=[PlayerData]
- "model_playerdatakit_playerdatakit_getcooldown": ".getCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L25 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_getname": ".getName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L17 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_isbought": ".isBought()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L41 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_isonetime": ".isOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L33 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_playerdatakit": ".PlayerDataKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L10 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setbought": ".setBought()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L45 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setcooldown": ".setCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L29 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setname": ".setName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L21 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setonetime": ".setOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L37 | neighbors=[PlayerDataKit]
- "offlineplayerjob": "OfflinePlayerJob" | kind=code-symbol | neighbors=[CommandJobManager]
- "patch_checkout_content": "content" | kind=code-symbol | source=patch_checkout.js:L3 | neighbors=[patch_checkout.js]
- "patch_checkout_fs": "fs" | kind=code-symbol | source=patch_checkout.js:L1 | neighbors=[patch_checkout.js]
- "patch_checkout_lines_catchorderidx": "catchOrderIdx" | kind=code-symbol | source=patch_checkout_lines.js:L27 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_catchpayuidx": "catchPayUIdx" | kind=code-symbol | source=patch_checkout_lines.js:L32 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_content": "content" | kind=code-symbol | source=patch_checkout_lines.js:L3 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_effectidx": "effectIdx" | kind=code-symbol | source=patch_checkout_lines.js:L15 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_fs": "fs" | kind=code-symbol | source=patch_checkout_lines.js:L1 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_handleidx": "handleIdx" | kind=code-symbol | source=patch_checkout_lines.js:L21 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_iscrlf": "isCRLF" | kind=code-symbol | source=patch_checkout_lines.js:L4 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_lines": "lines" | kind=code-symbol | source=patch_checkout_lines.js:L6 | neighbors=[patch_checkout_lines.js]
- "patch_checkout_lines_refidx": "refIdx" | kind=code-symbol | source=patch_checkout_lines.js:L9 | neighbors=[patch_checkout_lines.js]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-098.json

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
