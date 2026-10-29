# OpenSpec Change Proposal: Centralized sounds.yml & SoundManager System for BharatCore

## 1. Context & Motivation
Currently, over 70+ occurrences of `player.playSound(...)` across BharatCore use hardcoded Bukkit `Sound` enums with rigid volumes and pitches. Server administrators have no way to customize sound feedback, change sound effects, adapt sounds to modern 1.21 resource packs, or mute sounds globally/per-trigger.

## 2. Scope of Changes
1. **Centralized Configuration (`sounds.yml`)**:
   - Master toggle (`enabled: true/false`) to turn off all sound effects across BharatCore with 0 runtime penalty.
   - Per-event nodes with `enabled`, `sound`, `volume`, and `pitch`.
   - Comprehensive inline documentation and direct links to official Paper/Bukkit 1.21 Sound registries.
2. **High-Performance Sound Dispatcher (`SoundManager.java`)**:
   - Dynamic caching of parsed Sound objects with Bukkit `Registry.SOUNDS` resolution and graceful fallback.
   - Clean, fail-safe API: `SoundManager.playSound(Player player, String configPath)`.
   - Thread-safe reload hook attached to `/bc reload`.
3. **Core Caller Migration**:
   - Migrate Chat (mentions, direct messages), GUI menus (clicks, purchases, denied actions), Teleportation (warmups, execution), Moderation (alerts, jail, freeze), and Perks (repair, heal, night vision).

## 3. Atomic Verification Plan
- Step-by-step verification using `./gradlew compileJava` in `Plugins/Bharat-core`.
- Graphify AST knowledge graph update.
