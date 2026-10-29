# Node Description Batch 158 of 206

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

- "listeners_expirationlistener_expirationlistener_oninventorydrag": ".onInventoryDrag()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L81 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_oninventorymove": ".onInventoryMove()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L94 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_oninventoryopen": ".onInventoryOpen()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L44 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_onitemspawn": ".onItemSpawn()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L104 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L39 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_onpickup": ".onPickup()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L121 | neighbors=[ExpirationListener]
- "listeners_fastmechanicslistener_fastmechanicslistener_fastmechanicslistener": ".FastMechanicsListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FastMechanicsListener.java:L23 | neighbors=[FastMechanicsListener]
- "listeners_fastmechanicslistener_fastmechanicslistener_onanchorinteract": ".onAnchorInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FastMechanicsListener.java:L79 | neighbors=[FastMechanicsListener]
- "listeners_fastmechanicslistener_fastmechanicslistener_oncrystalinteract": ".onCrystalInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FastMechanicsListener.java:L27 | neighbors=[FastMechanicsListener]
- "listeners_ffalistener_ffalistener_ffalistener": ".FFAListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/FFAListener.java:L18 | neighbors=[FFAListener]
- "listeners_ffalistener_ffalistener_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/FFAListener.java:L108 | neighbors=[FFAListener]
- "listeners_ffalistener_ffalistener_ondamage": ".onDamage()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/FFAListener.java:L22 | neighbors=[FFAListener]
- "listeners_ffalistener_ffalistener_ondeath": ".onDeath()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/FFAListener.java:L33 | neighbors=[FFAListener]
- "listeners_ffalistener_ffalistener_onmove": ".onMove()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/FFAListener.java:L121 | neighbors=[FFAListener]
- "listeners_ffalistener_ffalistener_onrespawn": ".onRespawn()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/FFAListener.java:L79 | neighbors=[FFAListener]
- "listeners_freezelistener_freezelistener_freezelistener": ".FreezeListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L22 | neighbors=[FreezeListener]
- "listeners_freezelistener_freezelistener_onattack": ".onAttack()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L72 | neighbors=[FreezeListener]
- "listeners_freezelistener_freezelistener_onbreak": ".onBreak()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L44 | neighbors=[FreezeListener]
- "listeners_freezelistener_freezelistener_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L79 | neighbors=[FreezeListener]
- "listeners_freezelistener_freezelistener_ondamage": ".onDamage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L65 | neighbors=[FreezeListener]
- "listeners_freezelistener_freezelistener_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L58 | neighbors=[FreezeListener]
- "listeners_freezelistener_freezelistener_onmove": ".onMove()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L26 | neighbors=[FreezeListener]
- "listeners_freezelistener_freezelistener_onplace": ".onPlace()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L51 | neighbors=[FreezeListener]
- "listeners_freezelistener_freezelistener_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L91 | neighbors=[FreezeListener]
- "listeners_guilistener_guilistener_guilistener": ".GuiListener()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/GuiListener.java:L18 | neighbors=[GuiListener]
- "listeners_inventoryeditlistener_inventoryeditlistener_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L38 | neighbors=[InventoryEditListener]
- "listeners_inventoryeditlistener_inventoryeditlistener_closeinventory": ".closeInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L24 | neighbors=[InventoryEditListener]
- "listeners_inventoryeditlistener_inventoryeditlistener_inventoryeditlistener": ".InventoryEditListener()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L21 | neighbors=[InventoryEditListener]
- "listeners_inventoryeditlistener_inventoryeditlistener_onchat": ".onChat()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L72 | neighbors=[InventoryEditListener]
- "listeners_inventorylistener_inventorylistener_inventorylistener": ".InventoryListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/InventoryListener.java:L24 | neighbors=[InventoryListener]
- "listeners_inventorylistener_inventorylistener_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/InventoryListener.java:L112 | neighbors=[InventoryListener]
- "listeners_inventorylistener_inventorylistener_ondrag": ".onDrag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/InventoryListener.java:L121 | neighbors=[InventoryListener]
- "listeners_inventorylistener_inventorylistener_ondrop": ".onDrop()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/InventoryListener.java:L105 | neighbors=[InventoryListener]
- "listeners_inventorylistener_inventorylistener_oninventoryclose": ".onInventoryClose()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/InventoryListener.java:L47 | neighbors=[InventoryListener]
- "listeners_inventorylistener_inventorylistener_onpickup": ".onPickup()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/InventoryListener.java:L96 | neighbors=[InventoryListener]
- "listeners_jaillistener_jaillistener_jaillistener": ".JailListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L33 | neighbors=[JailListener]
- "listeners_jaillistener_jaillistener_onblockbreak": ".onBlockBreak()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L98 | neighbors=[JailListener]
- "listeners_jaillistener_jaillistener_onblockplace": ".onBlockPlace()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L122 | neighbors=[JailListener]
- "listeners_jaillistener_jaillistener_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L37 | neighbors=[JailListener]
- "listeners_jaillistener_jaillistener_ondamage": ".onDamage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L64 | neighbors=[JailListener]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-157.json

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
