# Node Description Batch 15 of 127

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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "tests_test_data_contracts_testgeneratedcatalogcontract": "TestGeneratedCatalogContract" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L355 | neighbors=[test_data_contracts.py, DesignSystemGenerator, .load_json(), .test_canonical_catalogs_and_provenance…, .test_curated_icon_and_summary_drift_fa…, .test_font_license_and_typography_drift…]
- "tests_test_data_contracts_testlandingandstackcontract": "TestLandingAndStackContract" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L261 | neighbors=[test_data_contracts.py, DesignSystemGenerator, .test_dataset_provenance_scope_binds_re…, .test_landing_sections_use_one_delimite…, .test_provenance_rejects_bad_shapes_enu…, .test_provenance_sidecar_has_stable_sha…]
- "tests_test_design_system_mode": "test_design_system_mode.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py:L1 | neighbors=[TestAntiPatternGating, TestEndToEndCoherence, TestLightResultOutputCoherence, TestLuminance, TestModeResolution, TestPaletteSelection]
- "tests_test_design_system_mode_testpaletteselection": "TestPaletteSelection" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py:L100 | neighbors=[test_design_system_mode.py, DesignSystemGenerator, .test_category_identity_wins_over_unrel…, .test_dark_mode_falls_back_to_top_hit_w…, .test_dark_mode_skips_light_palettes(), .test_empty_results()]
- "tests_test_relevance_evaluator_testthresholdgate": "TestThresholdGate" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_relevance_evaluator.py:L77 | neighbors=[test_relevance_evaluator.py, .test_manifest_binds_oracle_and_validat…, .test_manifest_rejects_missing_contract…, .test_manifest_rejects_non_finite_and_i…, .test_metric_sample_and_locked_case_fai…, .test_oracle_fingerprint_hashes_the_sel…]
- "util_items": "Items.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Items.java:L1 | neighbors=[ItemMeta, ItemStack, Items, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature, Material]
- "util_messagemanager_messagemanager_getbmcprefix": ".getBMCPrefix()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L640 | neighbors=[MessageManager, .getNestedValue(), .getMessage(), .getPrefixedMessage(), .getRawMessage(), .getRawMessageList()]
- "util_messagemanager_messagemanager_getnestedvalue": ".getNestedValue()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L670 | neighbors=[MessageManager, .getBMCPrefix(), .getMessage(), .getMessageList(), .getMessageNoPrefix(), .getRawMessage()]
- "util_messagemanager_messagemanager_replaceprefixplaceholders": ".replacePrefixPlaceholders()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L653 | neighbors=[MessageManager, .getMessage(), .getMessageList(), .getMessageNoPrefix(), .getRawMessage(), .getRawMessageList()]
- "util_messagemanager_messagemanager_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L260 | neighbors=[MessageManager, .broadcastMessage(), .sendCustomMessage(), .getMessage(), .getRawMessage(), .replacePlaceholders()]
- "util_text_text": "Text" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L8 | neighbors=[Text.java, DecimalFormat, .color(), .money(), .placeholders(), .strip()]
- "utils_playerutils_playerutils": "PlayerUtils" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/PlayerUtils.java:L14 | neighbors=[PlayerUtils.java, .getAllInventoryContents(), .getUsedSlots(), .hasCooldownBypassPermission(), .hasOneTimeBypassPermission(), .isPlayerKitsAdmin()]
- "validation_commandvalidator_commandvalidator": "CommandValidator" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L10 | neighbors=[CommandValidator.java, Pattern, .containsSuspiciousCharacters(), .getAllowedCommandPrefixes(), .isCommandAllowed(), .sanitizeCommand()]
- "velocity_voteremindermanager": "VoteReminderManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L1 | neighbors=[Logger, ProxyServer, ScheduledTask, ReminderMessage, VoteReminderManager, 756b8cd docs: add comprehensive documen…]
- "versions_version_version": "Version" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/versions/Version.java:L6 | neighbors=[Version.java, Method, .addClass(), .addMethod(), .getClassRef(), .getMethodRef()]
- "api_coinflipapi": "CoinFlipApi.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/api/CoinFlipApi.java:L1 | neighbors=[CoinFlipApi, CoinFlip, CoinFlipManager, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "api_expansionplayerkits": "ExpansionPlayerKits.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L1 | neighbors=[ExpansionPlayerKits, PlaceholderExpansion, Player, PlayerKits2, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "api_playerkitsapi_playerkitsapi": "PlayerKitsAPI" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/PlayerKitsAPI.java:L10 | neighbors=[PlayerKitsAPI.java, .getKitCooldown(), .getOneTimeReady(), .getPlugin(), .PlayerKitsAPI(), PlayerKits2]
- "apiclient": "ApiClient" | kind=code-symbol | neighbors=[ServiceLocator.java, CommandJobManager.java, CommandJobManager, BharatSync.java, BharatSync, BharatSyncVelocity.java]
- "bmccoinflip": "BMCCoinFlip" | kind=code-symbol | neighbors=[CoinFlipCommand.java, CoinFlipCommand, GuiManager.java, GuiManager, CoinFlipManager.java, CoinFlipManager]
- "bountyservice": "BountyService" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, BmcBountyPlugin, BountyCommand.java, BountyCommand, GuiManager.java, GuiManager]
- "coinflip": "CoinFlip" | kind=code-symbol | neighbors=[CoinFlipApi.java, GuiManager.java, GuiListener.java, CoinFlipManager.java, CoinFlipManager, JoinResult]
- "command_bountycommand_bountycommand_add": ".add()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L79 | neighbors=[BountyCommand, .cooldown(), .parseAmount(), .use(), .onCommand(), .onTabComplete()]
- "command_bountycommand_bountycommand_use": ".use()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L219 | neighbors=[BountyCommand, .add(), .onCommand(), .search(), .self(), .track()]
- "commands_dndcommand": "DndCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L1 | neighbors=[BharatMCSocial, DndCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_emotecommand": "EmoteCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L1 | neighbors=[BharatMCSocial, EmoteCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_ignorecommand": "IgnoreCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L1 | neighbors=[BharatMCSocial, IgnoreCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_ignorelistcommand": "IgnoreListCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L1 | neighbors=[BharatMCSocial, IgnoreListCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_mailcommand": "MailCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L1 | neighbors=[BharatMCSocial, MailCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_replycommand": "ReplyCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L1 | neighbors=[BharatMCSocial, ReplyCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_socialcommand": "SocialCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L1 | neighbors=[BharatMCSocial, SocialCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_statuscommand": "StatusCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L1 | neighbors=[BharatMCSocial, StatusCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "commands_unlinkcommand_unlinkcommand": "UnlinkCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/UnlinkCommand.java:L14 | neighbors=[UnlinkCommand.java, BharatMCSocial, .execute(), .hasPermission(), .UnlinkCommand(), SimpleCommand]
- "commit:repo:github.com/brdshado/BharatMC@44ad086b76488717fdfbd853bb897f07ac5a38db": "44ad086 fix(core): remove terrain wait freeze, remove 250ms position spam, remo…" | kind=Commit | source=git | neighbors=[BharatMC, 41123c8 fix(embedded): fix LoginStart b…, 67962b1 clean: completely purge present…, EmbeddedAuthSession.java, BharatLogin.java, RedirectUtil.java]
- "commit:repo:github.com/brdshado/BharatMC@4b8bdbb12da026f70283eaae214af05d0a85adc3": "4b8bdbb Fix: Add active players to analytics payload and auto-wipe ghost player…" | kind=Commit | source=git | neighbors=[BharatMC, 17b125f feat: timezone from config, 5s …, 5513457 Fix proxy status clock desync, BharatLogin.java, BharatSync.java, ServerAnalyticsTask.java]
- "commit:repo:github.com/brdshado/BharatMC@67962b135ccb7fb3c59daa2926ff38dfae708b9c": "67962b1 clean: completely purge presentation, require-ping, and heavy password …" | kind=Commit | source=git | neighbors=[BharatMC, 44ad086 fix(core): remove terrain wait …, 81a9df8 clean: remove bloated 1.13 chec…, EmbeddedAuthSession.java, BharatLogin.java, AuthPresentationManager.java]
- "commit:repo:github.com/brdshado/BharatMC@93f0350ad60e25dcd8935c662710f2b99a95615d": "93f0350 feat(achievements): move achievements to profile dashboard (/profile/ac…" | kind=Commit | source=git | neighbors=[85079f4 chore: update bmc submodule wit…, BharatMC, abcb644 fix(bharatcore): update Bharat-…, deploy_vps_donations.js, extract_jsx.py, TabSocial.tsx]
- "commit:repo:github.com/brdshado/BharatMC@be2031a2424bbb4d3cdab02a01fe71f0fe5ec9db": "be2031a Fix 1.20.2-1.20.4 RegistryData codec, 1.16.2-1.18.2 dimension tag, and …" | kind=Commit | source=git | neighbors=[BharatMC, 84960bb Fix 1.21.2-1.21.4 held_item_slo…, 5b9f34e Fix ItemFrame entity IDs, metad…, EmbeddedAuthPacketCodec.java, AbstractProtocolAdapter.java, PreConfigProtocolAdapter.java]
- "commit:repo:github.com/brdshado/BharatMC@c6913abab91d9fdf80d2332fdbe0b4da58defa2d": "c6913ab fix(login): remove waiting limbo loop and auto-recover auth-limbo regis…" | kind=Commit | source=git | neighbors=[8ca08e3 fix(compatibility): use reflect…, BharatMC, 46b2e6f fix(fallback): disconnect playe…, EmbeddedAuthCoordinator.java, BharatLogin.java, RedirectUtil.java]
- "commit:repo:github.com/brdshado/BharatMC@c8edcdee469d5b045803faecf395fc58eab16872": "c8edcde Fix VoteReminder async and use Redis Pub/Sub for daily vote status fetc…" | kind=Commit | source=git | neighbors=[BharatMC, 166e706 Fix missing listener block for …, e8bab6a Update AuthUtils for multiple J…, BMCCommand.java, VoteReminderManager.java, RedisSyncManager.java]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-014.json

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
