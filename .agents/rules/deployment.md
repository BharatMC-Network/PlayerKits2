# Deployment & Repository Architecture Rules

## 1. Repository Boundaries & Roles

This workspace is structured as a dual-repository architecture. You must NEVER mix up their workflows or deployment targets:

### A. The `/bmc` Repository (Web, API & Discord Bot)
- **Path**: `d:\BharatMC\BharatMC V5.0\bmc`
- **Remote**: `https://github.com/brdshado/bmc.git`
- **Components**: Frontend (Next.js/React), Backend (Express/Prisma/TypeScript), Discord Bot.
- **Production Host**: Main VPS (`157.15.98.189`) in `/var/www/bharatmc-backend`.
- **Deployment Strategy**:
  1. Commit changes within `bmc/`:
     ```bash
     cd bmc
     git add <modified-files>
     git commit -m "..."
     git push origin main
     ```
  2. Pull on VPS & reload PM2 via SSH:
     ```bash
     cd /var/www/bharatmc-backend
     git pull origin main
     pm2 restart bmc-backend   # or bmc-frontend / discord-bot
     ```
  3. **Strict Rule**: Never push ad-hoc `.cjs` / `.ts` debug files or `.tar` archives to `/var/www/bharatmc-backend`. All production code must be tracked and deployed through `git pull`.

---

### B. The Root Repository (Monorepo & Backup)
- **Path**: `d:\BharatMC\BharatMC V5.0`
- **Remote**: `https://github.com/brdshado/BharatMC.git`
- **Components**: Minecraft Plugins (`Plugins/*`), Documentation, OpenSpec, Configs, Root Scripts.
- **Role**: **Backup, version tracking, and source archive only.**
- **Deployment Strategy**:
  - Used for full project snapshot/backup:
    ```bash
    git add Plugins/ ...
    git commit -m "backup: update plugins & configs"
    git push origin main
    ```

---

### C. Continuous Remote Git Synchronization
- After EVERY task, fix, or deployment:
  1. **Commit and push** all modified code within the relevant repository or submodule (e.g. `bmc`) to its remote (`origin/main`).
  2. **Immediately update the parent repository pointer** (`git add bmc && git commit -m "chore(submodule): update bmc pointer to <hash>" && git push origin BharatMC`).
  3. Verify that both working trees are clean and up to date with their respective remote branches.

---

## 2. STRICT RULE: Minecraft Plugins Deployment
- **NEVER attempt to deploy `.jar` files or plugin code directly to the VPS via SSH / SFTP.**
- **Minecraft Game Servers (Spigot, Paper, Velocity, Pterodactyl)** are managed separately by the user.
- **Agent Responsibility**:
  - Modify Java source code locally.
  - Inform the user which files or jars were modified.
  - Let the user upload and reload plugins on their game servers/panels manually.
- **Prohibited Actions**:
  - Do NOT copy jars to `/tmp` or server directories over SSH.
  - Do NOT attempt to restart Minecraft server processes (Paper/Velocity) on the VPS.

---

## 3. Ephemeral & Scratch Script Protocol
- When running diagnostic or inspection scripts via Node.js or SSH:
  - Keep scripts temporary.
  - Clean up all `check_*.cjs`, `test_*.cjs`, `temp_*.tar`, and one-off helper files immediately once the diagnostic step is completed.
  - Do NOT leave dangling files in `bmc/backend/` or the project root.

