# BharatKeyall - QA Testing Guide

This document is for the Quality Assurance (QA) tester. It contains all the necessary commands, permissions, and test scenarios required to fully verify the **BharatKeyall** plugin.

## 📋 Overview
**BharatKeyall** is a target-based keyall plugin designed to prevent server lag using staggered reward execution. It features milestone target triggers, approach announcements ("5 players left!"), a countdown timer, periodic announcements, and specific prefix-based command execution (`[CONSOLE]` vs `[PLAYER]`).

---

## 🛠️ Setup for Testing
For easier testing, please modify the `config.yml` (located in `/plugins/BharatKeyall/config.yml`) with the following values to avoid waiting for long periods:

1. **Change the Cooldown:** 
   Change `global-cooldown: 3600` to `global-cooldown: 60` (1 minute).
2. **Change the Target:**
   Under `milestones:`, change `tier-50` to `tier-2` so you only need 2 players (or 2 accounts) to trigger it.
   ```yaml
   tier-2:
     target-players: 2
     announce-when-remaining: [1]
     countdown-seconds: 5
   ```
3. **Change Periodic Announcer:**
   Change `interval-seconds: 3600` to `interval-seconds: 30` to see the periodic broadcast quickly.
4. **Reload:** Run `/keyall reload` in-game to apply these changes.

---

## 🔑 Commands & Permissions
| Command | Permission | Description |
|---------|------------|-------------|
| `/keyall reload` | `bharatkeyall.admin` | Reloads the `config.yml`. |
| `/keyall run <prefix> <command>`| `bharatkeyall.admin` | Manually executes a global or player-based command. |

**PlaceholderAPI**
- `%bharatkeyall_cooldown%` - Returns the current global cooldown formatted (e.g., `59m 10s`), or "Ready!" if there is no cooldown.

---

## 🧪 Test Scenarios

Please go through these specific scenarios to ensure there are no bugs or glitches.

### Scenario 1: The Approach & Countdown
**Goal:** Verify that the "X players left" announcement and countdown timer work smoothly.
1. Make sure you are the only one on the server.
2. Have a second account (or another tester) join the server.
3. **Expected:** 
   - A title and sound should instantly trigger for everyone saying "1 player left!" (The Approach Announcement).
   - Once the 2nd player joins, a 5-second countdown title should appear on the screen, counting down 5, 4, 3, 2, 1.
   - At 0, the rewards should be executed.

### Scenario 2: Command Dispatching (`[CONSOLE]` vs `[PLAYER]`)
**Goal:** Verify that commands are executed properly depending on their prefix.
1. Check your `config.yml` rewards. Ensure you have one `[CONSOLE] say Console Test` and one `[PLAYER] give {player} diamond 1`.
2. Trigger the keyall (by having the 2nd player join).
3. **Expected:**
   - The server console should run `say Console Test` exactly **ONCE**.
   - The server console should run `give <name> diamond 1` exactly **TWICE** (once for each player online).
4. **Manual Test:** Run `/keyall run [CONSOLE] say Global Test` and `/keyall run [PLAYER] say {player} Individual Test` to verify manual dispatching works the same way.

### Scenario 3: Global Cooldown Abuse Prevention
**Goal:** Ensure players can't abuse the system by repeatedly leaving and joining.
1. Trigger the keyall (have the 2nd player join).
2. The server is now on a 60-second cooldown (if you adjusted the config).
3. Have the 2nd player leave and rejoin immediately.
4. **Expected:** 
   - The keyall **MUST NOT** trigger a second time.
   - Check the placeholder `%bharatkeyall_cooldown%` (using PAPI parse command or a scoreboard) to verify it is ticking down.

### Scenario 4: Staggered Lag Prevention
**Goal:** Verify that large rewards don't freeze the server.
1. Set `players-per-batch: 1` and `stagger-delay-ticks: 40` (2 seconds) in the config.
2. Reload the plugin.
3. Trigger the keyall with 2 players online.
4. **Expected:** Player 1 should receive their `[PLAYER]` reward. Exactly 2 seconds later, Player 2 should receive their reward. (This prevents server lag on servers with 100+ players).

### Scenario 5: Periodic Announcer
**Goal:** Verify the automatic periodic reminder works.
1. Set `interval-seconds: 30` under `periodic-announcement`.
2. Wait 30 seconds.
3. **Expected:** A large title should appear reminding you of the next tier (e.g., "Only 1 player left to reach 2 players!").

### Scenario 6: AFK Manager Check
**Goal:** Ensure AFK players do not receive rewards.
1. Have Player 2 go AFK (using BharatCore's AFK system, or whatever triggers it).
2. Trigger the keyall.
3. **Expected:** Player 1 should get the `[PLAYER]` rewards. Player 2 should get nothing. 
*(Note: `[CONSOLE]` giveall commands from crate plugins will still give the AFK player a key unless the crate plugin itself blocks it).*

---

## 🛑 Common Glitches to Look Out For
If you notice any of these, report them immediately:
- **Infinite Trigger Loop:** Ensure that when the cooldown expires, the keyall doesn't randomly trigger again unless the player count *crosses* the threshold.
- **Async Crashes:** If the server console spits out a `ConcurrentModificationException` during the Periodic Announcement or Countdown, note it down.
- **Chat Spam:** Ensure the countdown timer only broadcasts in chat at 10, 5, 4, 3, 2, 1, rather than spamming 60, 59, 58...

---
*Generated for the BharatKeyall QA Team.*
