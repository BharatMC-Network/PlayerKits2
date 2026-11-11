# BharatMC Multi-Repo Auto-Sync & Push Protocol

## Architecture Overview
The BharatMC ecosystem consists of multiple independently maintained repositories linked to the root workspace and organizations:

1. **Root Network / Server Configurations:**
   - Path: `D:\BharatMC\BharatMC V5.0`
   - Remote: `https://github.com/brdshado/BharatMC.git`
2. **Web Portal / Backend / Discord Bot:**
   - Path: `D:\BharatMC\BharatMC V5.0\bmc`
   - Remote: `https://github.com/brdshado/bmc.git`
3. **Network Documentation:**
   - Path: `D:\BharatMC\BharatMC V5.0\bharatmc-docs`
   - Remote: `https://github.com/BharatMC-Network/docs.git`
4. **Paper In-House Plugins (`BharatMC-Network` Org Repositories):**
   - `Bharat-core` -> `https://github.com/BharatMC-Network/Bharatcore.git`
   - `BharatHub` -> `https://github.com/BharatMC-Network/BharatHub.git`
   - `BharatKeyall` -> `https://github.com/BharatMC-Network/BharatKeyall.git`
   - `BharatMC-Shop` -> `https://github.com/BharatMC-Network/BharatMC-Shop.git`
   - `BharatNode` -> `https://github.com/BharatMC-Network/BharatNode.git`
   - `BharatPolice` -> `https://github.com/BharatMC-Network/BharatPolice.git`
   - `BharatPVP` -> `https://github.com/BharatMC-Network/BharatPVP.git`
   - `BharatRTP` -> `https://github.com/BharatMC-Network/BharatRTP.git`
   - `BMC-Auction` -> `https://github.com/BharatMC-Network/BMC-Auction.git`
   - `BMC-Orders` -> `https://github.com/BharatMC-Network/BMC-Orders.git`
   - `BMCCoinFlip` -> `https://github.com/BharatMC-Network/BMCCoinFlip.git` (coinFlip merged)
   - `BMC TOOLS` -> `https://github.com/BharatMC-Network/BMC-Tools.git`

---

## Authentication & Credentials
- All GitHub operations utilize the pre-configured global Git Credential Helper stored in `~/.git-credentials`.
- Full admin and write permissions are authorized across `brdshado` and the `BharatMC-Network` organization.

---

## Autonomous Agent Mandate
1. **Never leave completed changes uncommitted or unpushed:**
   Whenever any task, code edit, bug fix, or documentation update is finished, verify which repositories were affected.
2. **Pull Changes Before Pushing Every Time (Mandatory):**
   When pushing changes to `Bharat-core` or any plugin / repository inside `BharatMC-Network` organization and the root repos, ALWAYS execute a pull with rebase first:
   ```bash
   git pull --rebase origin <branch>
   ```
   This ensures local branches integrate any remote updates or team commits before staging and pushing, preventing non-fast-forward push rejections and divergence.
3. **Trigger Ecosystem Push:**
   Execute the automated sync runner (which enforces pull-before-push across all organization repos):
   ```powershell
   powershell -ExecutionPolicy Bypass -File "D:\BharatMC\BharatMC V5.0\scripts\sync_all_repos.ps1" -CommitMessage "<descriptive message>"
   ```
   Or navigate to the respective directory and commit/push using standard semantic messages (`feat:`, `fix:`, `docs:`, `chore:`).
4. **Rebase Before Force:**
   Always use `git pull --rebase` if remote commits have been merged by other team members, avoiding broken history. Never use destructive force pushes.

---

## Mandatory Task Completion Checklist
Before presenting the final response of ANY turn where code, configs, or documents were modified:
1. **Verify Build / Health:** Ensure project compiles, tests pass, and sanity checks succeed.
2. **Execute Multi-Repo Auto-Push (Pull First, Then Push):**
   Run:
   ```powershell
   powershell -ExecutionPolicy Bypass -File "D:\BharatMC\BharatMC V5.0\scripts\sync_all_repos.ps1" -CommitMessage "<descriptive message>"
   ```
3. **Confirm Clean State:** Never conclude a turn or declare work done while uncommitted or unpushed changes exist on disk.
