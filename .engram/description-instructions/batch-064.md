# Node Description Batch 65 of 118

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

- "util_redisnumberutils": "RedisNumberUtils.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RedisNumberUtils.java:L1 | neighbors=[f95cf5d feat(social): shared redis conn…, RedisNumberUtils]
- "util_redisnumberutils_redisnumberutils": "RedisNumberUtils" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RedisNumberUtils.java:L3 | neighbors=[RedisNumberUtils.java, .toLong()]
- "util_scheduler_scheduler_runtask": ".runTask()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L32 | neighbors=[Scheduler, .runTaskForEntity()]
- "util_scheduler_scheduler_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L92 | neighbors=[Scheduler, .runTask()]
- "util_text_text_color": ".color()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L14 | neighbors=[Text, .strip()]
- "util_text_text_strip": ".strip()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L18 | neighbors=[Text, .color()]
- "utils_actionutils_actionutils_getsoundbyname": ".getSoundByName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L57 | neighbors=[ActionUtils, .playSound()]
- "utils_actionutils_actionutils_playsound": ".playSound()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L39 | neighbors=[ActionUtils, .getSoundByName()]
- "utils_bharatmcbanner_bharatmcbanner_displaymainbanner": ".displayMainBanner()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L27 | neighbors=[BharatMCBanner, .displayFullStartupSequence()]
- "utils_bharatmcbanner_bharatmcbanner_displaystartupbanner": ".displayStartupBanner()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L79 | neighbors=[BharatMCBanner, .displayFullStartupSequence()]
- "utils_bharatmcbanner_bharatmcbanner_displayversionbanner": ".displayVersionBanner()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L59 | neighbors=[BharatMCBanner, .displayFullStartupSequence()]
- "utils_inventoryutils_inventoryutils": "InventoryUtils" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryUtils.java:L10 | neighbors=[InventoryUtils.java, .getTopInventory()]
- "utils_itemutils_itemutils_adddummyattribute": ".addDummyAttribute()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L620 | neighbors=[ItemUtils, .getAttributeByName()]
- "utils_itemutils_itemutils_getattributename": ".getAttributeName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L775 | neighbors=[ItemUtils, .getAttributes()]
- "utils_itemutils_itemutils_getattributes": ".getAttributes()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L523 | neighbors=[ItemUtils, .getAttributeName()]
- "utils_itemutils_itemutils_getbannerdata": ".getBannerData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L325 | neighbors=[ItemUtils, .getBannerPatternName()]
- "utils_itemutils_itemutils_getbannerpatternbyname": ".getBannerPatternByName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L755 | neighbors=[ItemUtils, .setBannerData()]
- "utils_itemutils_itemutils_getbannerpatternname": ".getBannerPatternName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L744 | neighbors=[ItemUtils, .getBannerData()]
- "utils_itemutils_itemutils_getfireworkeffect": ".getFireworkEffect()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L501 | neighbors=[ItemUtils, .setFireworkData()]
- "utils_itemutils_itemutils_setattributes": ".setAttributes()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L562 | neighbors=[ItemUtils, .getAttributeByName()]
- "utils_itemutils_itemutils_setbannerdata": ".setBannerData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L365 | neighbors=[ItemUtils, .getBannerPatternByName()]
- "utils_itemutils_itemutils_setfireworkdata": ".setFireworkData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L471 | neighbors=[ItemUtils, .getFireworkEffect()]
- "validation_commandvalidator_commandvalidator_containssuspiciouscharacters": ".containsSuspiciousCharacters()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L131 | neighbors=[CommandValidator, .validateCommand()]
- "validation_commandvalidator_commandvalidator_validatecommand": ".validateCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L52 | neighbors=[CommandValidator, .containsSuspiciousCharacters()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_broadcastvote": ".broadcastVote()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L325 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_copydefaultconfigfromresources": ".copyDefaultConfigFromResources()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L532 | neighbors=[BharatMCVoteVelocity, .loadConfig()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_initializeredis": ".initializeRedis()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L185 | neighbors=[BharatMCVoteVelocity, .onProxyInitialization()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_loadsimpleyaml": ".loadSimpleYaml()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L546 | neighbors=[BharatMCVoteVelocity, .loadConfig()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_parsecsvset": ".parseCsvSet()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L575 | neighbors=[BharatMCVoteVelocity, .loadConfig()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_postvote": ".postVote()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L350 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_recordseenservice": ".recordSeenService()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L587 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_updatevotepartycache": ".updateVotePartyCache()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L176 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_voteforwardconfig": "VoteForwardConfig" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L635 | neighbors=[BharatMCVoteVelocity.java, .defaultConfig()]
- "velocity_bharatmcvotevelocity_voteforwardconfig_defaultconfig": ".defaultConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L651 | neighbors=[.loadConfig(), VoteForwardConfig]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_registerserver": ".registerServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L162 | neighbors=[BharatSyncVelocity, .onProxyInitialization()]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_startscheduledtask": ".startScheduledTask()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L213 | neighbors=[BharatSyncVelocity, .onProxyInitialization()]
- "velocity_voteremindermanager_voteremindermanager_broadcastreminder": ".broadcastReminder()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L151 | neighbors=[VoteReminderManager, .sendReminderToPlayer()]
- "velocity_voteremindermanager_voteremindermanager_copydefaultconfig": ".copyDefaultConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L129 | neighbors=[VoteReminderManager, .loadConfig()]
- "velocity_voteremindermanager_voteremindermanager_sendremindertoplayer": ".sendReminderToPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L163 | neighbors=[VoteReminderManager, .broadcastReminder()]
- "velocity_voteremindermanager_voteremindermanager_starttask": ".startTask()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L138 | neighbors=[VoteReminderManager, .loadConfig()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-064.json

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
