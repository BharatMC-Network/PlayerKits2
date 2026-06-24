# BharatMC V5.0 - Ultimate Authentication & Database Architecture

This document serves as the master blueprint for the BharatMC network's database, authentication flow, and rank synchronization. It details the modern, unified architecture implemented to securely handle Cracked, Premium, and Bedrock players across a unified web and game ecosystem.

---

## 1. The Unified Database Architecture

At the core of BharatMC is a **single, unified PostgreSQL database**. The `users` table is the entry point for everything on the network. 

Because the game and the website share this database, player data is synced perfectly:
* **The Game:** Reads and writes playtimes, IPs, and login sessions.
* **The Website:** Reads the exact same rows for the Forums, Store, Wallet, and Staff Panel.

### The 44-Table Foreign Key Solution
> [!IMPORTANT]
> Because the `users` table is the master record, over 44 different website tables (like `cart_items`, `forum_posts`, and `user_streaks`) link to it. 

**The Flaw We Fixed:** Originally, if an Admin ran `/forceunregister` on a player, PostgreSQL would crash and block the deletion to protect the forum/store data.
**The Fix:** The `bharatmc-login` plugin now features a dynamic database sweeper. When an account is unregistered, it dynamically scans the entire database for any table connected to the player's ID and wipes their web data *before* deleting the Minecraft account. This future-proofs the network against any new plugins added later.

---

## 2. Password Separation (The Security Upgrade)

Cracked players are notorious for using weak passwords (like `password123`). If they used the same password for the game and the website, a compromised in-game password would lead to a compromised web wallet.

**The Fix:**
We completely physically separated the passwords in the database:
* `ingame_password`: Exclusively used by the Limbo server for `/login`.
* `password`: Exclusively used by the Website for web logins.

If a hacker steals an in-game password, they can log into the server, but they **cannot** log into the website, forums, or store. The real player can simply log into the website, click "Reset Minecraft Password", and instantly lock the hacker out of the game.

---

## 3. The Authentication Flows

Your network gracefully handles three different types of players, routing them to the exact same database.

### 🔴 Cracked Players (Java)
1. **In-game:** They join, get routed to Limbo, and type `/register <pass> <pass>`. The plugin creates their row and sets `ingame_password`.
2. **Web Claiming:** They go to the website, click "Claim Account", and type their IGN and in-game password. The website verifies the `ingame_password`, asks for their Email, and lets them set a secure Web Password.

### 🟢 Premium Players (Java)
Because they are authenticated by Mojang, they skip the Limbo server entirely.
* **In-game:** The plugin intercepts their seamless login and automatically creates their `users` row with the flag `PREMIUM_NO_HASH`. 
* **Web Claiming:** They simply click "Sign in with Microsoft" on the website. The site grabs their official UUID, matches it to the database, and links them automatically. No passwords required.

### 🔵 Bedrock Players (Geyser/Floodgate)
Bedrock players are authenticated by Xbox Live.
* **The Flaw We Fixed:** Previously, Bedrock players bypassed Limbo but were *never* inserted into the database! This broke their playtime and web stats.
* **The Fix:** The plugin now detects Floodgate connections and automatically inserts them into the database with the `bedrock` player type and a `BEDROCK_NO_HASH` flag.
* **Web Claiming:** They click "Sign in with Xbox" on the website. The site mathematically converts their Xbox XUID into a Geyser UUID, matches it against the database, and links them instantly.

---

## 4. Smart Registration (Edge Cases)

We built interceptors to prevent players from creating duplicate or broken accounts.

* **The Intercept:** If a player tries to click "Sign Up" on the website, the site asks for their Minecraft Username first. If it detects they already exist in the database, it stops the registration and switches to the "Claim Account" flow.
* **The Web-First Merge:** If a player somehow manages to register on the website *before* ever playing the game, their `ingame_password` is empty. The Limbo server will smartly detect this, ask them to `/register` instead of `/login`, and perform an **UPSERT (Merge)** to securely inject their new in-game password into their existing web row.

---

## 5. Infinite Scalability: Cross-Server Ranks

Because LuckPerms uses isolated local databases for security (preventing a hacked Survival server from ruining the Proxy), ranks must be synced intelligently.

> [!TIP]
> **The Architecture:** We use a dedicated, flexible table for ranks, rather than a hardcoded column.

**The `user_server_ranks` Table:**
Instead of a single `rank` column, the database uses a one-to-many table:
* `user_id`: 75
* `server_name`: "survival"
* `rank_name`: "vip"

**How it works:**
1. A player buys MVP on Lifesteal on the website. The website inserts: `(75, "lifesteal", "mvp")`.
2. The player buys VIP on Survival. The website inserts: `(75, "survival", "vip")`.
3. The website can query all rows for ID 75 and show every badge they own.
4. When they join Lifesteal, the backend sync plugin asks the central DB: *"What ranks does ID 75 have where server is 'lifesteal'?"* It sees MVP, and runs the local LuckPerms command `/lp user Zodiplayz parent set mvp`.

This allows you to launch 100 new gamemodes without ever modifying the database schema.

---

## 6. Critical Security Fixes Applied

1. **The Limbo Exploit:** Patched a severe exploit where cracked players joining with an Admin username could execute `/force...` admin commands while trapped in the Limbo dimension, *before* logging in. Admin commands are now blocked until authentication is complete.
2. **UUID Shift Bug:** Fixed the `/forceunregister` admin command, which was attempting to delete players using freshly generated offline UUIDs rather than their registered UUIDs. Deletions are now aggressively executed by exact `minecraft_username` matches.
3. **Ghost Bedrock Players:** Fixed the bug where Bedrock console players were invisible to the database system.
