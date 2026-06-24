# 🚀 BharatPVP: Burner Server Deployment Guide

This guide explains how to spin up new "Burner" PvP Arena or Lobby servers in seconds without manually editing any Proxy configs.

## 📁 Recommended Folder Structure

Create a "Master Template" folder. When you need a new server, just copy-paste this entire folder.

```text
/BharatMC-Network
  ├── /Velocity-Proxy         (Running custom Velocity-CTD)
  ├── /Templates
  │     └── /Arena-Template   (Master template - NEVER edit this)
  │           ├── paper.jar
  │           ├── server.properties
  │           ├── /config
  │           │     └── paper-global.yml  <-- Set Secret Here!
  │           └── /plugins
  │                 ├── BharatPVP.jar
  │                 └── [Other Plugins]
  └── /Live-Servers
        ├── /Lobby-1
        ├── /Arena-1
        └── /Arena-2
```

---

## 🛠️ One-Time Setup (The "Master Template")

Before you start scaling, prepare your **Arena-Template** folder:

1.  **Server Properties:**
    *   Set `online-mode=false`.
2.  **Forwarding Secret:**
    *   Open `config/paper-global.yml` (for Paper 1.19+).
    *   Set `velocity-support.enabled: true`.
    *   Set `velocity-support.secret: "YOUR_SECRET_HERE"`.
    *   *This secret MUST match the one in your Velocity `velocity.toml`.*
3.  **Plugin Config:**
    *   In `plugins/BharatPVP/config.yml`, set the `server-type` to `ARENA`.
    *   Keep `server-id` empty (or delete the line) to enable **Auto-Scaling Mode**.

---

## 🔥 How to Deploy a New Burner

When your current servers are full, you can use **Startup Flags** to override your configuration without editing files.

1.  **Clone:** Copy your `Master-Template` folder.
2.  **Start as ARENA:**
    ```bash
    java -Dserver.type=ARENA -Dserver.id=arena-1 -Xmx4G -jar paper.jar --port 25570
    ```
3.  **Start as LOBBY:**
    ```bash
    java -Dserver.type=LOBBY -Dserver.id=lobby-1 -Xmx4G -jar paper.jar --port 25565
    ```

---

## 🛠️ Startup Flags Explained

| Flag | Description | Example |
| :--- | :--- | :--- |
| `-Dserver.type` | Set the server mode (LOBBY or ARENA) | `-Dserver.type=ARENA` |
| `-Dserver.id` | Set a unique name for the server | `-Dserver.id=pvp-west-1` |

> [!TIP]
> If you omit `-Dserver.id`, the plugin will auto-generate a unique random ID for you!
    *   The plugin will detect it is on port `25570`.
    *   It will generate a unique ID (e.g., `pvp-842`).
    *   **Velocity-CTD** will automatically see it and register it.
    *   Players can now be sent to this server immediately.

---

## 🛑 How to Delete a Burner

1.  **Stop:** Simply type `stop` in the console or kill the process.
2.  **Auto-Cleanup:** Velocity will detect the server is gone and remove it from the `/server` list within seconds.
3.  **Delete:** You can safely delete the folder because all important data (PlayerData, Ranks, Matches) is stored in **PostgreSQL & Redis**, not in the folder.

---

## 💡 Pro-Tip: Statelessness
Because we use **SlimeWorldManager (SWM)**, your arena maps are in the Database. This means your "Burner" folders stay small and clean because they don't need to hold heavy world folders!
