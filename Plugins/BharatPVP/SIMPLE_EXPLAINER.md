# 🍕 BharatPVP Explained Simply (For Owners)

If you are confused about how everything connects, read this! This makes the "Complex" stuff simple.

---

### 1. 🏦 The Database (PostgreSQL) = The Vault
Think of the Database like a **Big Bank Vault**.
*   When you create a **Kit**, we save it in the Vault.
*   When you import an **Arena**, we lock it in the Vault.
*   **Why?** Because even if your Server crashes or you delete your server files, the Vault keeps everything safe forever.

### 2. 🧠 Redis = The Walkie-Talkie
Think of Redis like a **Walkie-Talkie** that never stops talking.
*   Every server node has one. 
*   **Lobby Server** says: *"Help! Player Bharat wants to play NoDebuff!"*
*   **Arena Server** hears it and says: *"I'm ready! Send them to me!"*
*   **Why?** This is how servers talk across the cloud without you doing anything.

### 3. ☁️ SlimeWorldManager (SWM) = The Magic Library
Think of this like a **Library of World Templates**.
*   Your maps aren't folders. They are **Books** on a shelf (in the Database).
*   When a fight starts, the server takes a "Photocopy" of the book.
*   The players fight on the **Photocopy**. 
*   When the fight ends, we **Throw away the Photocopy**.
*   **Why?** The Original "Book" never gets changed or griefed. It's always a perfect copy for the next fight.

### 4. 🛰️ Velocity = The Front Gate
Think of Velocity like the **Security Guard** at the gate of your network.
*   The "Forwarding Secret" is the **Password**.
*   Every one of your backend servers has the same password.
*   Velocity only lets people in if they have the password.

### 5. 🎒 Local World vs Cloud World
*   **Local (Lobby):** Like your actual house. It sits on the ground (your Hard Drive).
*   **Cloud (Arena):** Like a "Holographic House." It only exists when you need it and then disappears.

---

**Next: Read my updated `setup.md` for the step-by-step tutorial!** 📖✨
