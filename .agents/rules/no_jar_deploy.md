# Infrastructure Architecture & Deployment Boundaries Rule

## Server Architecture Separation:
1. **Web & Database VPS (`157.15.98.189`)**:
   - Host website frontend (`bmc-frontend`), backend APIs (`bmc-backend`), PostgreSQL database (`bharatmc_main`), and Redis.
   - Frontend path: `/var/www/bharatmc-backend/frontend`
   - Backend path: `/var/www/bharatmc-backend/backend`
   - Only web/backend code deployment, PM2 reloads, and DB queries happen here.
   - **NO Minecraft servers or Velocity proxy run on this VPS.**

2. **Velocity Proxy & Game Servers VPS (Completely Separate Machine)**:
   - Velocity proxy, Paper game nodes, and Minecraft plugin JARs run on a completely **SEPARATE** VPS.
   - NEVER touch, search, deploy, or attempt to run Velocity/Minecraft commands on the Web/DB VPS (`157.15.98.189`).

## JAR Build & Deployment Restriction:
- **ALL Minecraft/Velocity plugin JARs must ONLY be compiled locally** on the local developer machine or via GitHub Actions.
- Build artifacts MUST strictly be saved into: `D:\BharatMC\BharatMC V5.0\build_artifacts\`.
- **NEVER** attempt to scp, copy, or deploy plugin JARs to any remote server or VPS. Proxy and game JAR deployment is STRICTLY the user's manual responsibility.


## Rule: Database-Only Remote Host
- The remote server (`157.15.98.189`) is **STRICTLY for databases / isolated services** (MongoDB, Redis, etc.).
- There are **NO Minecraft game servers or proxies** hosted or running on that machine.
- NEVER search for Minecraft server directories, plugins directories, or server configs on that machine.
- NEVER attempt to inspect or run game server processes there.
