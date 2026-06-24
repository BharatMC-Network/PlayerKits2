# BharatPVP - Core Concept & UX Design

## 🎯 What Are We Creating?
**BharatPVP** is a next-generation, multi-server PvP and Duels networking plugin. Unlike traditional all-in-one plugins that jam lobbies, matchmaking, and gameplay onto a single TPS-heavy server, this system decouples the workload. It handles cross-server matchmaking via Redis and persists data via PostgreSQL, allowing near-infinite scaling without dropping below 20 TPS.

## ❓ Why Are We Creating It?
Most public PvP plugins are monolithic, outdated, and heavily rely on blocking database calls or sync-heavy tasks. We are building this to solve the **"Scale & Stutter"** problem.
- **Scale:** Players can queue from *Lobby-1*, *Lobby-2*, or *Faction-Server*, and seamlessly be routed to an empty node like *Arena-Node-4*.
- **Stutter:** By strictly enforcing zero-blocking (offloading DB writes to HikariCP, and cross-server tracking to Lettuce/Caffeine), the main thread remains untouched.

### The Ranked Mechanics (The Chess Approach)
We are avoiding the "start at 0 ELO and grind" fatigue. Instead, we use an aggressive "Prove It" placement system:
1. **Self-Assessment (Calling Your Shot):** Before their first game, new players choose the Tier they *think* they belong in (e.g., declaring "I am Tier 2 Skill"). 
2. **Trial By Fire (Placements):** For their 5 placement matches, the system **automatically matchmakes them against actual players of that selected Tier**. 
3. **The Lock-In:** The system heavily evaluates these 5 matches:
   - If they picked Tier 2 and **win**, they secure that high rank instantly.
   - If they picked Tier 2 but **lose all matches**, the system knows they over-estimated, and they plummet straight to the lowest rank (Tier 5).
   - After 5 games, they are locked into one of 5 Tiers (Tier 5 to Tier 1). This enforces highly competitive matchmaking by rapidly adjusting extreme outliers.

---

## ✨ UX & Audio-Visual Feedback (The Premium Feel)
To differentiate this from classic servers from 2015, we are strictly moving away from spamming the player's text chat. We aim for a high-end, client-mod-like feel.

### 1. Zero Chat-Spam Policy
- **NO Generic Chat Messages:** "You joined the queue", "Match found", or "You killed Steve" will **NOT** be sent globally to the classic text chat. 

### 2. ActionBars & Titles
- **Queuing & Status:** All queue states (e.g., *Searching for opponent [Unranked Nodebuff]...*) will be displayed cleanly on the **Action Bar** above the hotbar.
- **Critical Alerts:** Major events (Match Found, Ranked Up, Placement Finished, Victory/Defeat) will be displayed as massive, cinematic **Titles & Subtitles** in the center of the screen.
- **Scoreboard:** Clean, flicker-free FastBoard scoreboards will passively display Elo, Ping, and Enemy HP. 

### 3. Sensory Feedback (Sound Effects)
Every single interaction must have an associated auditory cue to make the UI feel reactive:
- **Clicking a GUI Item:** `UI_BUTTON_CLICK` (High Pitch)
- **Selecting a Queue/Match Found:** `ENTITY_EXPERIENCE_ORB_PICKUP` or `BLOCK_NOTE_BLOCK_PLING`
- **Ranking Up / Win:** `UI_TOAST_CHALLENGE_COMPLETE` or Level Up chords.
- **Defeat / Decline:** `ENTITY_VILLAGER_NO` or Bass tones.
- **Countdown Ticks (3, 2, 1):** Successive high-pitch ticks, resolving on `ENTITY_ENDER_DRAGON_GROWL` or a Loud Bell to signal the match start.
