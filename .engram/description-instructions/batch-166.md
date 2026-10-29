# Node Description Batch 167 of 206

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

- "manager_tagsmanager_tagsmanager_getequipped": ".getEquipped()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TagsManager.java:L43 | neighbors=[TagsManager]
- "manager_tagsmanager_tagsmanager_unequip": ".unequip()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TagsManager.java:L36 | neighbors=[TagsManager]
- "manager_teammanager_mailboxitem_mailboxitem": ".MailboxItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L953 | neighbors=[MailboxItem]
- "manager_teammanager_teammanager_addmailboxitem": ".addMailboxItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L984 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_clearallinvites": ".clearAllInvites()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L577 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_clearinvite": ".clearInvite()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L569 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_getallteams": ".getAllTeams()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L484 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_getinvites": ".getInvites()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L582 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_getjoincooldown": ".getJoinCooldown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L938 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_getmailbox": ".getMailbox()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L961 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_getteambyleader": ".getTeamByLeader()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L470 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_getteambyname": ".getTeamByName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L474 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_getteams": ".getTeams()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L480 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_handlequit": ".handleQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L450 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_hasallyrequest": ".hasAllyRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L593 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_hasinvite": ".hasInvite()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L564 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_inviteplayer": ".invitePlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L560 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_removemailboxitem": ".removeMailboxItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L1001 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_requestally": ".requestAlly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L589 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_savecooldownssync": ".saveCooldownsSync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L916 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_setjoincooldown": ".setJoinCooldown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L933 | neighbors=[TeamManager]
- "manager_teammanager_teammanager_syncmemberrole": ".syncMemberRole()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L544 | neighbors=[TeamManager]
- "manager_teamsnapshot_teamsnapshot_teamsnapshot": ".TeamSnapshot()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamSnapshot.java:L25 | neighbors=[TeamSnapshot]
- "manager_teleportmanager_teleportmanager_gethistory": ".getHistory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L85 | neighbors=[TeleportManager]
- "manager_teleportmanager_teleportmanager_getlastlocation": ".getLastLocation()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L89 | neighbors=[TeleportManager]
- "manager_teleportmanager_teleportmanager_isinvulnerable": ".isInvulnerable()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L160 | neighbors=[TeleportManager]
- "manager_teleportmanager_teleportmanager_loadhistory": ".loadHistory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L56 | neighbors=[TeleportManager]
- "manager_teleportmanager_teleportmanager_teleportmanager": ".TeleportManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L22 | neighbors=[TeleportManager]
- "manager_teleportmanager_warmuptask_warmuptask": ".WarmupTask()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L199 | neighbors=[WarmupTask]
- "manager_thememanager_thememanager_applytheme": ".applyTheme()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ThemeManager.java:L51 | neighbors=[ThemeManager]
- "manager_tpamanager_tpamanager_addrequest": ".addRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L84 | neighbors=[TpaManager]
- "manager_tpamanager_tpamanager_cleanup": ".cleanup()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L26 | neighbors=[TpaManager]
- "manager_tpamanager_tpamanager_getrequest": ".getRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L96 | neighbors=[TpaManager]
- "manager_tpamanager_tpamanager_isignored": ".isIgnored()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L74 | neighbors=[TpaManager]
- "manager_tpamanager_tpamanager_isoncooldown": ".isOnCooldown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L42 | neighbors=[TpaManager]
- "manager_tpamanager_tpamanager_istoggledoff": ".isToggledOff()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L54 | neighbors=[TpaManager]
- "manager_tpamanager_tpamanager_removerequest": ".removeRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L100 | neighbors=[TpaManager]
- "manager_tpamanager_tpamanager_setcooldown": ".setCooldown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L38 | neighbors=[TpaManager]
- "manager_tpamanager_tpamanager_settoggle": ".setToggle()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L47 | neighbors=[TpaManager]
- "manager_tpamanager_tpamanager_toggleignore": ".toggleIgnore()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L63 | neighbors=[TpaManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-166.json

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
