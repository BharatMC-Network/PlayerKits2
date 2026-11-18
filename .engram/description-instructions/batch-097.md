# Node Description Batch 98 of 127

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

- "model_kit_kit_setonetime": ".setOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L108 | neighbors=[Kit]
- "model_kit_kit_setpermissionrequired": ".setPermissionRequired()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L60 | neighbors=[Kit]
- "model_kit_kit_setrequirements": ".setRequirements()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L148 | neighbors=[Kit]
- "model_kit_kit_setsaveoriginalitems": ".setSaveOriginalItems()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L164 | neighbors=[Kit]
- "model_kitaction_kitaction_clone": ".clone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L50 | neighbors=[KitAction]
- "model_kitaction_kitaction_getaction": ".getAction()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L18 | neighbors=[KitAction]
- "model_kitaction_kitaction_getdisplayitem": ".getDisplayItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L26 | neighbors=[KitAction]
- "model_kitaction_kitaction_iscountasitem": ".isCountAsItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L42 | neighbors=[KitAction]
- "model_kitaction_kitaction_isexecutebeforeitems": ".isExecuteBeforeItems()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L34 | neighbors=[KitAction]
- "model_kitaction_kitaction_kitaction": ".KitAction()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L11 | neighbors=[KitAction]
- "model_kitaction_kitaction_setaction": ".setAction()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L22 | neighbors=[KitAction]
- "model_kitaction_kitaction_setcountasitem": ".setCountAsItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L46 | neighbors=[KitAction]
- "model_kitaction_kitaction_setdisplayitem": ".setDisplayItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L30 | neighbors=[KitAction]
- "model_kitaction_kitaction_setexecutebeforeitems": ".setExecuteBeforeItems()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L38 | neighbors=[KitAction]
- "model_kitrequirements_kitrequirements_getactionsonbuy": ".getActionsOnBuy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L48 | neighbors=[KitRequirements]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-097.json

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
