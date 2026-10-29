# Node Description Batch 26 of 206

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

- "matchmaking_duelrequestmanager": "DuelRequestManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/DuelRequestManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, DuelRequest, DuelRequestManager, NamedTextColor, Player]
- "model_mail_mail": "Mail" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Mail.java:L5 | neighbors=[Mail.java, .getId(), .getMessage(), .getSenderName(), .getSentAt(), .Mail()]
- "placeholder_bountyexpansion": "BountyExpansion.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BmcBountyPlugin, Bounty, HunterStats, BountyExpansion, PlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getleaderboardplaceholder": ".getLeaderboardPlaceholder()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L891 | neighbors=[ComprehensivePlaceholderExpansion, .getMonthlyDonator(), .getRecentDonor(), .getTopCoinHolder(), .getTopDonator(), .getTopVoter()]
- "placeholders_placeholdermanager_placeholdermanager_replacebmcplaceholders": ".replaceBMCPlaceholders()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L82 | neighbors=[PlaceholderManager, .getPlayerBalance(), .getPlayerPackages(), .getPlayerRank(), .getServerTotalCoins(), .getTotalPlayersWithCoins()]
- "player_playeroffhandswap_playeroffhandswap": "PlayerOffHandSwap" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerOffHandSwap.java:L11 | neighbors=[PlayerOffHandSwap.java, Module, .onDisable(), .onEnable(), .onInventoryClick(), .onPlayerSwapItem()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createsetslotwrittenbook": ".createSetSlotWrittenBook()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L877 | neighbors=[AbstractProtocolAdapter, .getSetSlotPacketId(), .writeVarInt(), .writeWrittenBookContentComponent(), .writeWrittenBookNbt(), .writtenBookContentComponentTypeId()]
- "protocol_presentationpacketbuilder": "PresentationPacketBuilder.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L1 | neighbors=[44f2d67 fix(login): resolve auth-limbo …, 5b9f34e Fix ItemFrame entity IDs, metad…, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, ByteBuf, PresentationPacketBuilder]
- "protocol_presentationpacketbuilder_presentationpacketbuilder": "PresentationPacketBuilder" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L10 | neighbors=[PresentationPacketBuilder.java, .createItemFrameMetadataPacket(), .createItemFrameSpawnPacket(), .createMapDataPacket(), .getFilledMapItemId(), .getMapIdComponentType()]
- "protocol_protocolcompatibilityinspectiontest": "ProtocolCompatibilityInspectionTest.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L1 | neighbors=[44f2d67 fix(login): resolve auth-limbo …, 84960bb Fix 1.21.2-1.21.4 held_item_slo…, 89322c9 fix(core): migrate to native pr…, c3dabcb fix(protocol): remove redundant…, ByteBuf, ProtocolCompatibilityInspectionTest]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest": "ProtocolCompatibilityInspectionTest" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L16 | neighbors=[ProtocolCompatibilityInspectionTest.java, .inspect113PacketMappings(), .supportedVersions(), .testModern1212PacketIdIntegrity(), .testPacket(), .testPlayPacketsAgainstVelocityDecoder()]
- "simpledateformat": "SimpleDateFormat" | kind=code-symbol | neighbors=[CustomItemService.java, AuditManager.java, AuditManager, OrderLogger.java, OrderLogger, ComprehensivePlaceholderExpansion.java]
- "spectate_spectatemanager_spectatemanager": "SpectateManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/spectate/SpectateManager.java:L11 | neighbors=[SpectateManager.java, BharatPVP, .cleanupMatchSpectators(), .isSpectating(), .SpectateManager(), .startSpectating()]
- "store_bharatmcapiimpl": "BharatMCAPIImpl.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/BharatMCAPIImpl.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, BharatCore, BharatMCAPI, BMCCoinApiClient, JsonObject, Player]
- "store_storemodule_storemodule_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L83 | neighbors=[StoreModule, .handleAdminCheck(), .handleAdminModify(), .handleBalance(), .handlePay(), .handlePinata()]
- "titles_titleapi": "TitleAPI.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/libs/titles/TitleAPI.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ChatColor, Listener, MessagesManager, Player]
- "ui_ffasectorgui": "FFASectorGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/FFASectorGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, LegacyComponentSerializer, MapManager, Material, Player]
- "ui_leaderboardmanager": "LeaderboardManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ArmorStand, BharatPVP, bukkit, Location, MiniMessage]
- "ui_tiersdashboardgui": "TiersDashboardGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/TiersDashboardGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, LegacyComponentSerializer, Material, Player, PlayerProfile]
- "util_asyncsaver": "AsyncSaver.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, BharatSync, bukkit, FileConfiguration, AsyncSaver]
- "util_cancellabletask": "CancellableTask.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/CancellableTask.java:L1 | neighbors=[101d30f Optimize reflection, fix concur…, 8020bf4 feat(core): implement vanish pr…, 8fcf5af chore: cleanup scrap files, upd…, e77f6ba Permanent backup of BharatMC V5…, BharatLogin, ScheduledTask]
- "util_messagemanager": "MessageManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatSync, BharatSyncVelocity, LegacyComponentSerializer, PlaceholderManager, Player]
- "util_messagemanager_messagemanager_getbmcprefix": ".getBMCPrefix()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L640 | neighbors=[MessageManager, .getNestedValue(), .getMessage(), .getPrefixedMessage(), .getRawMessage(), .getRawMessageList()]
- "util_messagemanager_messagemanager_getnestedvalue": ".getNestedValue()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L670 | neighbors=[MessageManager, .getBMCPrefix(), .getMessage(), .getMessageList(), .getMessageNoPrefix(), .getRawMessage()]
- "util_messagemanager_messagemanager_replaceprefixplaceholders": ".replacePrefixPlaceholders()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L653 | neighbors=[MessageManager, .getMessage(), .getMessageList(), .getMessageNoPrefix(), .getRawMessage(), .getRawMessageList()]
- "util_messagemanager_messagemanager_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L260 | neighbors=[MessageManager, .broadcastMessage(), .sendCustomMessage(), .getMessage(), .getRawMessage(), .replacePlaceholders()]
- "util_text_text": "Text" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L8 | neighbors=[Text.java, DecimalFormat, .color(), .money(), .placeholders(), .strip()]
- "util_timeutil_timeutil": "TimeUtil" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/util/TimeUtil.java:L7 | neighbors=[TimeUtil.java, Pattern, .formatRemaining(), .multiplier(), .parseDurationMillis(), .TimeUtil()]
- "utils_actionutils": "ActionUtils.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, MessagesManager, Method, Player, PlayerKits2]
- "utils_animationutils": "AnimationUtils.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/AnimationUtils.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, Location, Player, PlayerProfile, Sound]
- "utils_animationutils_animationutils": "AnimationUtils" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/AnimationUtils.java:L13 | neighbors=[AnimationUtils.java, .playCombatTag(), .playCountdownTick(), .playCrystalPop(), .playDefeatAnimation(), .playVictoryAnimation()]
- "utils_guiutils": "GuiUtils.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/utils/GuiUtils.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, GuiItem, ItemMeta, ItemStack, LegacyComponentSerializer, Material]
- "utils_itemserializer": "ItemSerializer.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/ItemSerializer.java:L1 | neighbors=[166e706 Fix missing listener block for …, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, bukkit, Inventory, ItemStack]
- "utils_itemserializer_itemserializer": "ItemSerializer" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/ItemSerializer.java:L11 | neighbors=[ItemSerializer.java, .base64ToInventory(), .base64ToItem(), .deserialize(), .inventoryToBase64(), .itemToBase64()]
- "utils_messageutil_messageutil": "MessageUtil" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/MessageUtil.java:L9 | neighbors=[MessageUtil.java, BharatRTP, .getPrefix(), .loadPrefix(), .MessageUtil(), .sendMessage()]
- "utils_otherutils": "OtherUtils.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, Color, MessagesManager, Player, PlayerKits2]
- "utils_playerutils": "PlayerUtils.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/PlayerUtils.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ItemStack, Material, Player, PlayerKits2]
- "utils_playerutils_playerutils": "PlayerUtils" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/PlayerUtils.java:L14 | neighbors=[PlayerUtils.java, .getAllInventoryContents(), .getUsedSlots(), .hasCooldownBypassPermission(), .hasOneTimeBypassPermission(), .isPlayerKitsAdmin()]
- "utils_teamgui_teamgui_createplayerhead": ".createPlayerHead()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L970 | neighbors=[TeamGUI, .openMemberManager(), .openMemberStats(), .openTeamAllies(), .openTeamInfo(), .openTeamList()]
- "validation_commandvalidator_commandvalidator": "CommandValidator" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L10 | neighbors=[CommandValidator.java, Pattern, .containsSuspiciousCharacters(), .getAllowedCommandPrefixes(), .isCommandAllowed(), .sanitizeCommand()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-025.json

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
