# Node Description Batch 83 of 118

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

- "item_kititembookdata_kititembookdata_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L25 | neighbors=[KitItemBookData]
- "item_kititembookdata_kititembookdata_getgeneration": ".getGeneration()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L31 | neighbors=[KitItemBookData]
- "item_kititembookdata_kititembookdata_getpages": ".getPages()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L19 | neighbors=[KitItemBookData]
- "item_kititembookdata_kititembookdata_gettitle": ".getTitle()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L37 | neighbors=[KitItemBookData]
- "item_kititembookdata_kititembookdata_kititembookdata": ".KitItemBookData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L12 | neighbors=[KitItemBookData]
- "item_kititembookdata_kititembookdata_setauthor": ".setAuthor()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L28 | neighbors=[KitItemBookData]
- "item_kititembookdata_kititembookdata_setgeneration": ".setGeneration()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L34 | neighbors=[KitItemBookData]
- "item_kititembookdata_kititembookdata_setpages": ".setPages()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L22 | neighbors=[KitItemBookData]
- "item_kititembookdata_kititembookdata_settitle": ".setTitle()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L40 | neighbors=[KitItemBookData]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata_clone": ".clone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L51 | neighbors=[KitItemCustomModelComponentData]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata_getcolors": ".getColors()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L27 | neighbors=[KitItemCustomModelComponentData]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata_getflags": ".getFlags()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L19 | neighbors=[KitItemCustomModelComponentData]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata_getfloats": ".getFloats()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L35 | neighbors=[KitItemCustomModelComponentData]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata_getstrings": ".getStrings()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L43 | neighbors=[KitItemCustomModelComponentData]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata": ".KitItemCustomModelComponentData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L12 | neighbors=[KitItemCustomModelComponentData]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata_setcolors": ".setColors()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L31 | neighbors=[KitItemCustomModelComponentData]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata_setflags": ".setFlags()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L23 | neighbors=[KitItemCustomModelComponentData]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata_setfloats": ".setFloats()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L39 | neighbors=[KitItemCustomModelComponentData]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata_setstrings": ".setStrings()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L47 | neighbors=[KitItemCustomModelComponentData]
- "item_kititemfireworkdata_kititemfireworkdata_clone": ".clone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L36 | neighbors=[KitItemFireworkData]
- "item_kititemfireworkdata_kititemfireworkdata_getfireworkpower": ".getFireworkPower()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L29 | neighbors=[KitItemFireworkData]
- "item_kititemfireworkdata_kititemfireworkdata_getfireworkrocketeffects": ".getFireworkRocketEffects()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L17 | neighbors=[KitItemFireworkData]
- "item_kititemfireworkdata_kititemfireworkdata_getfireworkstareffect": ".getFireworkStarEffect()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L23 | neighbors=[KitItemFireworkData]
- "item_kititemfireworkdata_kititemfireworkdata_kititemfireworkdata": ".KitItemFireworkData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L11 | neighbors=[KitItemFireworkData]
- "item_kititemfireworkdata_kititemfireworkdata_setfireworkpower": ".setFireworkPower()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L32 | neighbors=[KitItemFireworkData]
- "item_kititemfireworkdata_kititemfireworkdata_setfireworkrocketeffects": ".setFireworkRocketEffects()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L20 | neighbors=[KitItemFireworkData]
- "item_kititemfireworkdata_kititemfireworkdata_setfireworkstareffect": ".setFireworkStarEffect()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L26 | neighbors=[KitItemFireworkData]
- "item_kititempotiondata_kititempotiondata_clone": ".clone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L53 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_getpotioncolor": ".getPotionColor()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L40 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_getpotioneffects": ".getPotionEffects()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L46 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_getpotiontype": ".getPotionType()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L34 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_isextended": ".isExtended()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L28 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_isupgraded": ".isUpgraded()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L22 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_kititempotiondata": ".KitItemPotionData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L13 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_setextended": ".setExtended()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L31 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_setpotioncolor": ".setPotionColor()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L43 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_setpotioneffects": ".setPotionEffects()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L49 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_setpotiontype": ".setPotionType()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L37 | neighbors=[KitItemPotionData]
- "item_kititempotiondata_kititempotiondata_setupgraded": ".setUpgraded()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L25 | neighbors=[KitItemPotionData]
- "item_kititemskulldata_kititemskulldata_clone": ".clone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L33 | neighbors=[KitItemSkullData]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-082.json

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
