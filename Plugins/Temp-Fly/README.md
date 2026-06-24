# Lands-Fly (Professional Edition) 🚀

A high-performance, feature-rich Minecraft plugin that integrates with **Lands** to provide seamless, secure, and aesthetic flight management for your players.

## ✨ Core Features
*   **Smart Auto-Flight:** Flight is automatically enabled when entering a land and disabled when leaving (permission-based).
*   **⚔️ Combat Integration:** Automatically cut flight if a player enters combat (deals or takes damage from players).
*   **🛡️ Safety Grace Period:** 3-second countdown in the action bar when leaving a land, giving players time to fly back or descend.
*   **🪂 Fall Protection:** Grants temporary fall damage immunity after flight is cut off to ensure player safety.
*   **🧠 Preference Memory:** Remembers if a player manually turned `/fly` off; the plugin won't force it back on until they re-enable it.
*   **🌍 World Blacklist:** Disable flight logic in specific worlds (e.g., dedicated PVP arenas).
*   **🎨 Aesthetics:** Professional action bar messages, trailing particle effects, and immersive sound feedback.

---

## 🎮 Commands
| Command | Usage | Description |
| :--- | :--- | :--- |
| `/fly` | `/fly` | Toggle your flight mode manually. |
| `/landsfly` | `/landsfly [reload]` | Main plugin command. Use `reload` to refresh the configuration. |

---

## 🔑 Permissions
| Permission | Default | Description |
| :--- | :--- | :--- |
| `landsfly.use` | `true` | Allows flight in **ALL** lands. |
| `landsfly.own` | `false` | Allows flight **ONLY** in lands owned by the player. |
| `landsfly.others` | `false` | Allows flight in lands owned by other players. |
| `landsfly.wilderness` | `false` | Allows flight in unclaimed wilderness areas. |
| `landsfly.command.fly` | `op` | Required to use the `/fly` command. |
| `landsfly.admin` | `op` | Master bypass. Bypasses ownership checks, combat tags, and blacklists. |

---

## ⚙️ Configuration (`config.yml`)
```yaml
settings:
  grace-period: 3            # Seconds of flight allowed after leaving a land.
  fall-protection-timeout: 15 # Seconds fall damage is blocked after flight cuts out.
  blacklisted-worlds:        # Worlds where flight is completely disabled.
    - "pvp_world"
  disable-in-combat: true    # Toggle combat-tag flight disabling.
  combat-duration: 10        # How long (in seconds) a player is tagged in combat.
  play-sounds: true          # Audio feedback for flight events.
  show-particles: true       # Cloud trails while flying.
```

---

## 🛠️ Installation
1.  Ensure you have the **Lands** plugin installed.
2.  Download the latest `lands-fly.jar`.
3.  Place it in your server's `/plugins` directory.
4.  Restart your server.
5.  Configure the `config.yml` and set up permissions using your preferred permission plugin (e.g., LuckPerms).

## 💡 Support
This plugin was built for **BharatMC** with a focus on performance and player safety. For support or custom features, contact the developer.
