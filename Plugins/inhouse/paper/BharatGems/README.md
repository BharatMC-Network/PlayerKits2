# BharatGems 💎

**BharatGems** is a complete, production-ready Minecraft Paper/Spigot plugin for **Minecraft 1.21+** (compiled for Java 21) inspired by the polished SMP fantasy gems concept (such as Shyam Gems) and built specifically for **PLAY.BHARATMC.NET**.

---

## 🌟 Features

- **Exactly Four Authentic Gems**:
  - ⚡ **Speed Gem** — Grants **Speed II** (Amplifier 1).
  - ⚔️ **Strength Gem** — Grants **Strength II** (Amplifier 1).
  - 🔥 **Fire Resistance Gem** — Grants **Fire Resistance I** (Amplifier 0).
  - 💖 **Regeneration Gem** — Grants **Regeneration II** (Amplifier 1).
  - *Strictly contains only these four gems. All other unnecessary gems have been completely excluded.*
- **Enchantment Glow Effect (Visual Shimmer)**:
  - All four gems visibly shine with the classic animated purple enchanted-item shimmer using the modern Paper/Bukkit `ItemMeta#setEnchantmentGlintOverride(true)` API (with fallback support).
  - Does NOT alter the gem lore or require actual enchantment stats.
  - Fully configurable via `enchantment-glint: true`.
- **Off-Hand-Only Potion Effects**:
  - Effects activate **only** when a genuine gem is held in the player's off-hand slot.
  - Particle and effect icons are hidden by default for a clean screen experience.
  - Instant synchronization on off-hand swap (`F`), inventory clicks, drag, drop, death, respawn, world switch, and join.
  - Single centralized scheduler prevents CPU lag and duplicate tasks.
  - Strict ownership tracking ensures vanilla potions, beacons, or other plugin effects are **never** accidentally removed.
- **Secure PersistentDataContainer (PDC) Identification**:
  - Authentic gems are tagged with the NamespacedKey `bharatgems:gem_type`.
  - Internal IDs: `speed`, `strength`, `fire_res`, `regeneration`.
  - Anvil renaming does not break authentic gems, and fake items renamed to match display names will never grant effects.
- **Exact Reference Lore (8-Line Format)**:
  - Line 1: `&#FFD700[Gem Name] Gem`
  - Line 2: `&#808080GEM`
  - Line 3: *[Blank line]*
  - Line 4: `&#FFA500| &#FFFFFF[Effect Description]`
  - Line 5: `&#FFA500| &#FFFFFFwhen offhanded.`
  - Line 6: *[Blank line]*
  - Line 7: `&#FFA500| &#FFFFFFPurchase Keys from:`
  - Line 8: `&#FFA500"» &#FFD700PLAY.BHARATMC.NET`
- **Exploit-Proof `/gems` Preview Catalog**:
  - Allows players to inspect all four gems in a clean GUI.
  - 100% exploit-proof: blocks standard clicks, shift-clicks, hotbar number keys, off-hand swap hotkeys (`F`), inventory dragging, and double-click item collection.
- **Custom Model Data & Resource Pack Included**:
  - Ready-to-deploy resource pack in `resourcepack/BharatGems-ResourcePack.zip`.
  - Dual compatibility: Minecraft 1.20–1.21.3 (`models/item`) and 1.21.4+ modern item models (`items/`).
  - Fallback to vanilla `AMETHYST_SHARD` gives a fantasy purple crystal appearance even without the resource pack loaded!

---

## 🎮 Commands & Permissions

| Command | Permission | Default | Description |
|---|---|---|---|
| `/gems` | `bharatgems.use` | `true` | Opens the preview GUI catalog of all 4 gems. |
| `/bharatgems give <player> <speed\|strength\|fire_res\|regeneration> [amount]` | `bharatgems.admin` | `op` | Gives an authentic gem to an online player. |
| `/bharatgems reload` | `bharatgems.admin` | `op` | Reloads `config.yml` and updates all active effects. |

*Aliases*:
- `/bharatgems` ➜ `/bgems`, `/bg`
- `/gems` ➜ `/gem`, `/gemlist`

---

## 📦 Resource Pack & Custom Model Data

The plugin configures CustomModelData out-of-the-box:

| Gem | Material | CustomModelData | Resource Pack Model |
|---|---|---|---|
| **Speed Gem** | `AMETHYST_SHARD` | `10001` | `bharatgems:item/speed_gem` |
| **Strength Gem** | `AMETHYST_SHARD` | `10002` | `bharatgems:item/strength_gem` |
| **Fire Resistance Gem** | `AMETHYST_SHARD` | `10003` | `bharatgems:item/fire_res_gem` |
| **Regeneration Gem** | `AMETHYST_SHARD` | `10004` | `bharatgems:item/regeneration_gem` |

The pre-built resource pack is located at:
`resourcepack/BharatGems-ResourcePack.zip`

---

## 🛠️ Building from Source

### Prerequisites
- **Java 21** or newer
- **Maven 3.8+**

### Compile:
```bash
mvn clean package
```
The compiled jar will be created at:
`target/BharatGems.jar`

---

## 🚀 Installation

1. Copy `target/BharatGems.jar` to your Paper/Spigot server's `plugins/` directory.
2. (Optional) Deploy `resourcepack/BharatGems-ResourcePack.zip` in your server's `server.properties` (`resource-pack=...`) or via itemsadder / oraxen.
3. Start or reload your server.
4. Test with `/gems` or `/bharatgems give <player> speed 1`.
