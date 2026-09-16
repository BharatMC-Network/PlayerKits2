# 🪶 BharatMC — TempFly Permissions Matrix by Rank

This document details the exact **LuckPerms permissions configuration** for flight across all server player tiers: **Default (Members)**, **Warrior**, **Elite**, **Legend**, **Mythic**, **Divine**, and **Custom Rank**.

---

## 📊 1. Rank Flight Progression Summary

In BharatMC, flight progression is structured across two axes:
1. **Daily Free Flight Time Allowance**: Grants free minutes/hours that reset every day at **4:00 AM IST** (`fly_time_elapsed` resets to 0).
2. **Territory Flight Clearance**: Where players are physically permitted to fly (Own Claims, Other Players' Claims, Unclaimed Wilderness).

| Rank Tier | Daily Free Flight | Allowed Flying Zones | Key LuckPerms Time Node |
| :--- | :--- | :--- | :--- |
| **Default / Member** | `0s` *(Bank Only)* | Own Claims Only *(once time purchased)* | *None* |
| **Warrior** | **15 Minutes** / day | Own Claims Only | `bharatcore.fly.time.900` |
| **Elite** | **30 Minutes** / day | Own Claims Only | `bharatcore.fly.time.1800` |
| **Legend** | **1 Hour** / day | Own Claims + Allied/Other Lands | `bharatcore.fly.time.3600` |
| **Mythic** | **2 Hours** / day | Own Claims + Allied/Other Lands + Wilderness | `bharatcore.fly.time.7200` |
| **Divine** | **Unlimited** / day | All Zones (Own Claims, Others' Lands, Wilderness) | `bharatcore.fly.time.unlimited` |
| **Custom Rank** | **Unlimited** / day | All Zones + Staff/Admin Inspection Access | `bharatcore.fly.time.unlimited` |

> [!NOTE]
> Players can always purchase additional persistent flight time from `/coinshop` or have it granted by administrators via `/fly addtime`. If a rank has `0s` daily allowance (like Default), they can still fly if they hold seconds in their permanent **Flight Bank**.

---

## 📜 2. Exact Permissions List Per Rank

### 🔹 Default / Member
> **Purpose**: Base player group. No free daily flight, but permitted to toggle `/fly` in their own claims if they acquire flight time via CoinShop, crates, or events.

```yaml
# Permissions:
- bharatcore.fly           # Access to run the /fly toggle command
- bharatcore.fly.use       # Base activation clearance
- bharatcore.fly.own       # Flight permitted only within their own claimed Land
```

**LuckPerms Commands:**
```bash
lp group default permission set bharatcore.fly true
lp group default permission set bharatcore.fly.use true
lp group default permission set bharatcore.fly.own true
```

---

### 🗡️ Warrior
> **Purpose**: First donor tier. Receives **15 minutes** of free flight every single day inside their own claims.

```yaml
# Permissions (Inherits Default):
- bharatcore.fly
- bharatcore.fly.use
- bharatcore.fly.own
- bharatcore.fly.time.900   # 15 minutes (900s) daily free flight (resets at 4am IST)
```

**LuckPerms Commands:**
```bash
lp group warrior parent add default
lp group warrior permission set bharatcore.fly.time.900 true
```

---

### 🛡️ Elite
> **Purpose**: Mid donor tier. Receives **30 minutes** of free flight every single day inside their own claims.

```yaml
# Permissions (Inherits Warrior):
- bharatcore.fly
- bharatcore.fly.use
- bharatcore.fly.own
- bharatcore.fly.time.1800  # 30 minutes (1800s) daily free flight (resets at 4am IST)
```

**LuckPerms Commands:**
```bash
lp group elite parent add warrior
lp group elite permission set bharatcore.fly.time.1800 true
```

---

### 👑 Legend
> **Purpose**: High donor tier. Receives **1 Hour** of free flight daily and unlocks flight in **other players' lands/claims**.

```yaml
# Permissions (Inherits Elite):
- bharatcore.fly
- bharatcore.fly.use
- bharatcore.fly.own
- bharatcore.fly.others.land # Permitted to fly in friends'/allies' claimed lands
- bharatcore.fly.time.3600   # 1 Hour (3600s) daily free flight (resets at 4am IST)
```

**LuckPerms Commands:**
```bash
lp group legend parent add elite
lp group legend permission set bharatcore.fly.others.land true
lp group legend permission set bharatcore.fly.time.3600 true
```

---

### 🔮 Mythic
> **Purpose**: Elite donor tier. Receives **2 Hours** of free flight daily and unlocks **Wilderness Flight** (fly anywhere in unclaimed territory).

```yaml
# Permissions (Inherits Legend):
- bharatcore.fly
- bharatcore.fly.use
- bharatcore.fly.own
- bharatcore.fly.others.land
- bharatcore.fly.wilderness  # Permitted to fly in the open wilderness
- bharatcore.fly.time.7200   # 2 Hours (7200s) daily free flight (resets at 4am IST)
```

**LuckPerms Commands:**
```bash
lp group mythic parent add legend
lp group mythic permission set bharatcore.fly.wilderness true
lp group mythic permission set bharatcore.fly.time.7200 true
```

---

### ⚡ Divine
> **Purpose**: Top store rank. Receives **Permanent Unlimited Daily Flight** across all zones (own claims, others' claims, and wilderness).

```yaml
# Permissions (Inherits Mythic):
- bharatcore.fly
- bharatcore.fly.use
- bharatcore.fly.own
- bharatcore.fly.others.land
- bharatcore.fly.wilderness
- bharatcore.fly.time.unlimited # Bypasses daily flight timer and bank consumption
```

**LuckPerms Commands:**
```bash
lp group divine parent add mythic
lp group divine permission set bharatcore.fly.time.unlimited true
```

---

### ⭐ Custom Rank
> **Purpose**: Custom / VIP+ Sponsor tier. Has unlimited flight, full territory clearance, and access to hide actionbar clutter or inspect their own detailed stats.

```yaml
# Permissions (Inherits Divine):
- bharatcore.fly
- bharatcore.fly.use
- bharatcore.fly.own
- bharatcore.fly.others.land
- bharatcore.fly.wilderness
- bharatcore.fly.time.unlimited
- bharatcore.fly.actionbar.hide # Optional: lets them suppress flight actionbar text
```

**LuckPerms Commands:**
```bash
lp group custom parent add divine
lp group custom permission set bharatcore.fly.time.unlimited true
lp group custom permission set bharatcore.fly.actionbar.hide true
```

---

## 🛠️ 3. Quick Copy-Paste Batch Script for LuckPerms

Administrators can paste the following block directly into the server console to configure the entire rank hierarchy in one go:

```bash
# Default
lp group default permission set bharatcore.fly true
lp group default permission set bharatcore.fly.use true
lp group default permission set bharatcore.fly.own true

# Warrior (15 mins)
lp group warrior parent add default
lp group warrior permission set bharatcore.fly.time.900 true

# Elite (30 mins)
lp group elite parent add warrior
lp group elite permission set bharatcore.fly.time.1800 true

# Legend (1 hour + others' lands)
lp group legend parent add elite
lp group legend permission set bharatcore.fly.others.land true
lp group legend permission set bharatcore.fly.time.3600 true

# Mythic (2 hours + wilderness)
lp group mythic parent add legend
lp group mythic permission set bharatcore.fly.wilderness true
lp group mythic permission set bharatcore.fly.time.7200 true

# Divine (Unlimited everywhere)
lp group divine parent add mythic
lp group divine permission set bharatcore.fly.time.unlimited true

# Custom Rank (Unlimited + Actionbar Toggle)
lp group custom parent add divine
lp group custom permission set bharatcore.fly.time.unlimited true
lp group custom permission set bharatcore.fly.actionbar.hide true
```

---

## 🔍 4. Admin Verification Commands

To verify a player's active flight permissions and daily limit:
- `/fly info <player>` — Shows their effective daily allowance, current bank, and used time.
- `/lp user <player> permission check bharatcore.fly.own` — Checks if a player can fly in their claim.
- `/lp user <player> permission check bharatcore.fly.wilderness` — Checks if a player can fly in the wilderness.
- `/lp user <player> permission check bharatcore.fly.time.unlimited` — Checks if a player has infinite daily flight.
