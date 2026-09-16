# ✈️ BharatCore TempFly & Flight System — Administrator & Staff Guide

This guide covers everything an administrator needs to know regarding the **Flight & TempFly System** built into **BharatCore**. It details the dual-allowance architecture, commands, permission nodes, claim/wilderness flight integration (Lands), combat tagging, daily reset cycle, and administrative troubleshooting.

---

## 📌 1. Architecture Overview: Daily Allowance vs. Flight Bank

BharatCore's flight system operates on a dual-layer pool designed for fair donor perks and purchasable flight time:

```
Total Usable Flight Time = (Daily Allowance Remaining) + (Flight Bank)
```

1. **Daily Allowance (Rank / Permission Based)**:
   - Dictated by LuckPerms permission nodes: `bharatcore.fly.time.<seconds>`.
   - Flown time is tracked in `fly_time_elapsed`.
   - **Resets every day at 4:00 AM IST** back to 0 elapsed seconds.
   - Example: A player with `bharatcore.fly.time.1800` receives 30 minutes of free flight every single day.

2. **Flight Bank (Purchased / Reward / Admin-Granted Time)**:
   - Stored persistently in SQL (`fly_time_bank`).
   - Does **not** reset daily. It only decreases when a player flies **after** exhausting their daily free allowance, or when the player has no daily allowance.
   - Used when players buy extra flight time from `/coinshop` or when staff grants flight time via `/fly addtime`.

3. **Unlimited Flight (Staff / Admin)**:
   - Players with `bharatcore.staff.fly`, `bharatcore.admin`, or `bharatcore.fly.time.unlimited` bypass both daily allowance and bank deductions entirely.
   - Staff fly ignores region restrictions and flight time counters.

---

## 🎮 2. Admin & Staff Commands

| Command | Permission | Description |
| :--- | :--- | :--- |
| `/fly` | `bharatcore.fly` *(+ access perm)* | Toggle flight on/off for yourself. |
| `/fly <player>` | `bharatcore.fly.others` | Toggle flight on/off for another online player. |
| `/fly addtime <player> <seconds>` | `bharatcore.fly.admin` | Add persistent flight time (in seconds) to a player's **Bank**. |
| `/fly settime <player> <seconds>` | `bharatcore.fly.admin` | Set a player's **Bank** directly to an exact amount in seconds. |
| `/fly info [player]` | `bharatcore.fly.admin` *(to inspect others)* | View a breakdown of daily limit, used today, daily left, bank, and total remaining. |
| `/fly resetdaily` | `bharatcore.fly.admin` | Manually trigger the 4:00 AM IST daily flight reset cycle for all players. |

> [!TIP]
> All `/fly` toggles by staff members are logged automatically to the BharatCore audit log (`logs/audit.log`) and broadcast to online administrators with `bharatcore.audit.view`.

---

## 🔐 3. Permission Nodes Reference

### Base & Staff Permissions
- `bharatcore.fly`: Allows executing the `/fly` command.
- `bharatcore.fly.others`: Allows toggling `/fly <player>` for other players.
- `bharatcore.fly.admin`: Allows `/fly addtime`, `/fly settime`, `/fly info <other>`, and `/fly resetdaily`.
- `bharatcore.staff.fly`: Grants unlimited flight, ignores land/zone restrictions, and bypasses combat checks.
- `bharatcore.fly.time.unlimited`: Grants unlimited flight time allowance.
- `bharatcore.fly.actionbar.hide`: Hides the persistent flight countdown from the action bar.

### Zone & Territory Access Permissions (Lands Integration)
When the **Lands** plugin is active, non-staff players must have permissions for where they are permitted to fly:
- `bharatcore.fly.use`: Master flight activation permission.
- `bharatcore.fly.own`: Allows flying inside land/claims **owned** by the player.
- `bharatcore.fly.others.land`: Allows flying inside land/claims owned by other players.
- `bharatcore.fly.wilderness`: Allows flying in unclaimed wilderness areas.

### Daily Time Allowance Permissions
Assign these in LuckPerms to groups/ranks (in seconds):
- `bharatcore.fly.time.600` — 10 Minutes daily free flight
- `bharatcore.fly.time.1800` — 30 Minutes daily free flight
- `bharatcore.fly.time.3600` — 1 Hour daily free flight
- `bharatcore.fly.time.7200` — 2 Hours daily free flight
- `bharatcore.fly.time.14400` — 4 Hours daily free flight
- `bharatcore.fly.time.unlimited` — Unlimited daily flight

*(If a player has multiple `bharatcore.fly.time.N` nodes, BharatCore automatically uses the highest numeric value).*

---

## ⏱️ 4. Quick Conversion Table for `/fly addtime` & `/fly settime`

Because `/fly addtime` and `/fly settime` take **seconds**, use this reference:

| Desired Time | Seconds Argument | Command Example |
| :--- | :--- | :--- |
| **5 Minutes** | `300` | `/fly addtime Player 300` |
| **15 Minutes** | `900` | `/fly addtime Player 900` |
| **30 Minutes** | `1800` | `/fly addtime Player 1800` |
| **1 Hour** | `3600` | `/fly addtime Player 3600` |
| **2 Hours** | `7200` | `/fly addtime Player 7200` |
| **5 Hours** | `18000` | `/fly addtime Player 18000` |
| **12 Hours** | `43200` | `/fly addtime Player 43200` |
| **24 Hours (1 Day)** | `86400` | `/fly addtime Player 86400` |
| **7 Days** | `604800` | `/fly addtime Player 604800` |

---

## 🛡️ 5. Safety, Combat & Grace Protections

1. **PvP / Combat Disabling**:
   - When `modules.combat: true`, entering PvP immediately disables flight and cancels any grace period.
   - If a flying player is struck by an entity or projectile, flight is instantly terminated to prevent combat flight abuse.
2. **Boundary Leaving & Grace Period (3 Seconds)**:
   - When a player with `bharatcore.fly.own` flies across their claim border into wilderness without `bharatcore.fly.wilderness`, a **3-second grace countdown** is triggered.
   - Sound cues and action bar alerts warn the player: `<warning>Leaving area! Fly off in <error>3s`.
   - If the player returns inside their claim within 3 seconds, the countdown cancels and flight is stabilized.
3. **Fall Damage Protection (15 Seconds)**:
   - When flight is forcibly cut off (due to quota depletion or leaving allowed zones), the player is granted temporary **Fall Damage Protection** for 15 seconds.
   - This prevents players from dying due to sudden flight expiration mid-air.

---

## ⏰ 6. The 4:00 AM IST Daily Reset Explained

Every day at **04:00:00 AM IST (Asia/Kolkata)**:
1. Online player profiles are scanned. If a player exceeded their daily rank allowance into their bank, the excess is deducted from the bank.
2. `fly_time_elapsed` is reset to `0` for all online players.
3. A direct SQL batch update executes:
   ```sql
   UPDATE bharat_stats SET fly_time_elapsed = 0;
   ```
4. All online players have their flight status automatically refreshed (`checkFly()`). Players whose daily quota had expired can now toggle `/fly` again.

---

## 🛒 7. CoinShop & Store Automation

To reward or sell flight time in store packages, webstores (Tebex/CraftingStore), or in-game menus, execute the console command:

```text
fly addtime {player} 3600
```
*(Adds 1 hour to their permanent flight bank).*

Or to grant daily flight to a rank via LuckPerms:
```text
lp group vip permission set bharatcore.fly true
lp group vip permission set bharatcore.fly.use true
lp group vip permission set bharatcore.fly.own true
lp group vip permission set bharatcore.fly.time.1800 true
```
*(Grants the VIP group 30 minutes of free flight every day in their own claims).*

---

## ❓ 8. Administrator Troubleshooting FAQ

#### Q: Player typed `/fly` but it says "You don't have permission to fly!"
- Ensure the player has `bharatcore.fly` **AND** at least one territory permission (`bharatcore.fly.use`, `bharatcore.fly.own`, or `bharatcore.fly.wilderness`).

#### Q: Player has time in `/fly info` but flight toggles off immediately?
- Check if the player is in an unauthorized zone (e.g. wilderness without `bharatcore.fly.wilderness`).
- Check if the player is combat-tagged by PvP.

#### Q: How can an admin check a player's flight balance without asking them?
- Run `/fly info <player>`. It displays their daily limit, used time today, bank balance, and total time left.
