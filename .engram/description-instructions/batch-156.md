# Node Description Batch 157 of 206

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

- "listeners_chatlistener_chatlistener_chatlistener": ".ChatListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L27 | neighbors=[ChatListener]
- "listeners_chatlistener_chatlistener_getequippedtag": ".getEquippedTag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L437 | neighbors=[ChatListener]
- "listeners_chatlistener_chatlistener_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L448 | neighbors=[ChatListener]
- "listeners_chatlistener_getequippedtag": "getEquippedTag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L432 | neighbors=[ChatListener.java]
- "listeners_chatlistener_onquit": "onQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L443 | neighbors=[ChatListener.java]
- "listeners_chunkfreezelistener_chunkfreezelistener_chunkfreezelistener": ".ChunkFreezeListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChunkFreezeListener.java:L39 | neighbors=[ChunkFreezeListener]
- "listeners_chunkfreezelistener_chunkfreezelistener_onmove": ".onMove()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChunkFreezeListener.java:L43 | neighbors=[ChunkFreezeListener]
- "listeners_chunkfreezelistener_chunkfreezelistener_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChunkFreezeListener.java:L98 | neighbors=[ChunkFreezeListener]
- "listeners_combatlistener_combatlistener_combatlistener": ".CombatListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L19 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L124 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_ondamage": ".onDamage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L28 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_ondeath": ".onDeath()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L92 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L289 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_onitemconsume": ".onItemConsume()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L267 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_onplayerdeath": ".onPlayerDeath()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L140 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_onplayerinteract": ".onPlayerInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L198 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_onplayerriptide": ".onPlayerRiptide()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L253 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L76 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_onsafezonedamage": ".onSafezoneDamage()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L24 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_onsafezonepvp": ".onSafezonePvP()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L36 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_onspectatordamage": ".onSpectatorDamage()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L108 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_onspectatorinteract": ".onSpectatorInteract()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L117 | neighbors=[CombatListener]
- "listeners_combatlistener_combatlistener_ontoggleglide": ".onToggleGlide()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CombatListener.java:L183 | neighbors=[CombatListener]
- "listeners_commandlistener_commandlistener_commandlistener": ".CommandListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CommandListener.java:L18 | neighbors=[CommandListener]
- "listeners_commandlistener_commandlistener_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CommandListener.java:L22 | neighbors=[CommandListener]
- "listeners_commandlistener_commandlistener_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/CommandListener.java:L54 | neighbors=[CommandListener]
- "listeners_deathlistener_deathlistener_deathlistener": ".DeathListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/DeathListener.java:L17 | neighbors=[DeathListener]
- "listeners_deathlistener_deathlistener_onplayerdeath": ".onPlayerDeath()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/DeathListener.java:L21 | neighbors=[DeathListener]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener_diagnosticdisconnectlistener": ".DiagnosticDisconnectListener()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L11 | neighbors=[DiagnosticDisconnectListener]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener_ondisconnectearly": ".onDisconnectEarly()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L15 | neighbors=[DiagnosticDisconnectListener]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener_ondisconnectlate": ".onDisconnectLate()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L23 | neighbors=[DiagnosticDisconnectListener]
- "listeners_donationwebhooklistener_donationwebhooklistener_donationwebhooklistener": ".DonationWebhookListener()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L17 | neighbors=[DonationWebhookListener]
- "listeners_expirationlistener_expirationlistener_expirationlistener": ".ExpirationListener()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L33 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_onanimation": ".onAnimation()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L166 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_ondrop": ".onDrop()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L109 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_onhangingplace": ".onHangingPlace()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L132 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_onheld": ".onHeld()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L156 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L171 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_oninteractentity": ".onInteractEntity()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L144 | neighbors=[ExpirationListener]
- "listeners_expirationlistener_expirationlistener_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L52 | neighbors=[ExpirationListener]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-156.json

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
