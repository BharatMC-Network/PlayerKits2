# BharatPVP Pro Analysis: Missing Features & Enhancements

As a pro PvP developer, I've audited the current **BharatPVP** codebase. While the foundation for a cloud-native, scalable network is solid, there are several "standard" features expected on high-end competitive networks (like Minemen, Lunar, or MMC) that are currently missing.

## 1. Core Gameplay Features (Priority High)

| Feature | Description | Why it's needed |
| :--- | :--- | :--- |
| **Post-Match Inventories** | Clickable chat links to view winner/loser items, health, and pots after a match. | This is the #1 feature for competitive analysis and "bragging rights." |
| **Custom KB Profiles** | Per-kit knockback settings (e.g., Sumo KB vs. NoDebuff KB). | Competitive PvP requires fine-tuned physics that vanilla won't provide. |
| **Combat Tag System**| Prevents `/spawn`, `/lobby`, or logging out while in FFA combat. | Stops "panic escaping" and ensures fair kills in FFA pits. |
| **Rematch System** | Command and GUI prompt to request a rematch immediately after a duel. | Increases player retention and match frequency. |
| **Elo Decay** | Automated reduction of Elo for inactive high-ranked players. | Prevents players from "squatting" on the #1 spot without playing. |
| **Bounty System (FFA)** | Players on high killstreaks get a global bounty. | Adds a "mini-game" aspect to FFA and keeps it dynamic. |

## 2. Missing Commands

### Player Commands
- `/stats <player>`: View detailed mode-specific statistics for yourself or others.
- `/leaderboard`: Displays the Top 10 players for different modes in a GUI or chat.
- `/inventory <id>`: Manually view the inventory snapshot from a previous match.
- `/report <player>`: Sends a Redis broadcast to all staff nodes across the network.

### Admin/Moderation Commands
- `/staff` (or `/mod`): Enters a "Staff Mode" with visibility toggle, flight, and inventory inspection tools.
- `/freeze` (or `/ss`): Blocks player movement and displays a screen-fill warning for suspected cheaters (Screen-Share).
- `/v` (Vanish): Fully hides staff from tablist and world (Integrated with Redis for global vanish).
- `/forcequitedit`: Admin tool to manage others' saved kits.

## 3. Visual & UX Polishing

- **Tablist Formatting**: The tablist should be sorted by Rank or Elo rather than alphabetically.
- **Holographic Leaderboards**: Real-time leaderboards at the Lobby spawn using NPCs or Holograms.
- **Queue GUI Enhancements**: The current GUI should show "Players in Queue" and "Matches Ongoing" for each specific kit.
- **Death Snapshots**: Display exactly where players died on the map in the post-match summary.

## 4. Technical Debt & Backend

- **Configuration Externalization**: Many messages are currently hardcoded with `§a` colors. These should be moved to a `messages.yml` using **MiniMessage** for modern HEX/Gradient support.
- **Relocation (Gradle)**: The `build.gradle.kts` still has relocation commented out. This will cause conflicts with other plugins (like LibsDisguise or different versions of Redis clients) once more plugins are added.
- **Match Replay Hook**: Pre-hooks for local match recording (LiteReplay or similar) to allow staff to review reports without being present.

---

### Pro-Dev Recommendation
The **immediate next step** should be implementing **Post-Match Inventory saving**. This requires creating a snapshot of the player state at `onPlayerDeath` and storing it in Redis/Database with a short TTL, then generating a clickable link in the `CombatManager#endMatch` sequence.
