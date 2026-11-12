# BharatMC System Environment & Secrets Reference

> **IMPORTANT**: This document is the master architectural and configuration reference for the BharatMC production infrastructure, backend services, databases, Redis pub/sub messaging, and credentials layout. Keep this file safeguarded and do not expose sensitive values publicly.

---

## 1. Production Architecture Overview

The system runs on the dedicated production VPS hosting the web layer and background daemons:

| Component | Port / Socket | Process Manager | Root Directory |
| :--- | :--- | :--- | :--- |
| **Backend API** | `5000` | PM2 (`bmc-backend` / ID `4`) | `/var/www/bharatmc-backend/backend` |
| **Frontend SSR / Client** | `3000` | PM2 (`bmc-frontend` / ID `5`) | `/var/www/bharatmc-backend/frontend` |
| **Discord Bot** | Internal | PM2 (`discord-bot` / ID `1`) | `/var/www/bharatmc-backend/discord-bot` |
| **Ticket Web Bridge** | `3001` | PM2 (`bmc-tickets` / ID `0`) | `/var/www/bmc-tickets` |
| **PostgreSQL Database** | `5432` | Systemd (`postgresql`) | `localhost:5432` |
| **Redis Cache & Pub/Sub** | `6379` | Systemd (`redis-server` / `redis`) | `localhost:6379` |

---

## 2. Server Environment Files Inventory

### Backend Service Environment
* **Location on VPS**: `/var/www/bharatmc-backend/backend/.env`
* **Local Repo Location**: `bmc/backend/.env`
* **Purpose**: Primary configuration for API routing, PostgreSQL connection pools, Redis Pub/Sub, JWT authentication, and store delivery.

```env
# -------------------------------------------------------------
# PORT & APP CONFIG
# -------------------------------------------------------------
PORT=5000
NODE_ENV=production
FRONTEND_URL=https://bharatmc.net
API_BASE_URL=https://bharatmc.net/api

# -------------------------------------------------------------
# PRIMARY POSTGRES DATABASE (bharatmc_main)
# -------------------------------------------------------------
DB_HOST=127.0.0.1
DB_PORT=5432
DB_USER=postgres
DB_PASSWORD=<INSERT_POSTGRES_PASSWORD_HERE>
DB_NAME=bharatmc_main
DATABASE_URL=postgresql://postgres:<INSERT_POSTGRES_PASSWORD_HERE>@127.0.0.1:5432/bharatmc_main

# -------------------------------------------------------------
# LUCKPERMS POSTGRES DATABASE (luckperms)
# -------------------------------------------------------------
LUCKPERMS_DB_HOST=127.0.0.1
LUCKPERMS_DB_PORT=5432
LUCKPERMS_DB_USER=postgres
LUCKPERMS_DB_PASSWORD=<INSERT_LUCKPERMS_PASSWORD_HERE>
LUCKPERMS_DB_NAME=luckperms

# -------------------------------------------------------------
# REDIS CACHE & INSTANT PUB/SUB MESSAGING
# -------------------------------------------------------------
REDIS_HOST=127.0.0.1
REDIS_PORT=6379
REDIS_PASSWORD=
REDIS_URL=redis://127.0.0.1:6379

# -------------------------------------------------------------
# SECURITY & AUTHENTICATION SECRETS
# -------------------------------------------------------------
JWT_SECRET=<INSERT_JWT_SECRET_KEY_HERE>
JWT_EXPIRES_IN=7d
GIFT_CARD_SECRET=<INSERT_GIFT_CARD_AES_MASTER_SECRET_HERE>
INTERNAL_LINK_SECRET=<INSERT_INTERNAL_LINK_SIGNING_SECRET_HERE>

# -------------------------------------------------------------
# PAYMENT GATEWAYS & INTEGRATIONS
# -------------------------------------------------------------
RAZORPAY_KEY_ID=<INSERT_RAZORPAY_KEY_ID_HERE>
RAZORPAY_KEY_SECRET=<INSERT_RAZORPAY_SECRET_HERE>
CASHFREE_APP_ID=<INSERT_CASHFREE_APP_ID_HERE>
CASHFREE_SECRET_KEY=<INSERT_CASHFREE_SECRET_HERE>

# -------------------------------------------------------------
# DISCORD BOT & WEBHOOKS
# -------------------------------------------------------------
DISCORD_CLIENT_ID=<INSERT_DISCORD_CLIENT_ID_HERE>
DISCORD_CLIENT_SECRET=<INSERT_DISCORD_CLIENT_SECRET_HERE>
DISCORD_BOT_TOKEN=<INSERT_DISCORD_BOT_TOKEN_HERE>
DISCORD_GUILD_ID=<INSERT_DISCORD_GUILD_ID_HERE>
DISCORD_LOG_WEBHOOK_URL=<INSERT_LOG_WEBHOOK_URL_HERE>
```

---

## 3. LuckPerms Redis Messaging Architecture (Option 1)

### How the Synchronization Operates:
1. When a grant, removal, or store rank purchase occurs, the web backend directly writes to PostgreSQL (`luckperms_user_permissions`).
2. To notify the Minecraft network immediately, the backend publishes an event packet to Redis:
   - **Channel**: `luckperms:update`
   - **Payload**: `{"id": "<uuid>", "type": "update"}`
   - **Custom Cache Channel**: `bharatmc:ranks:events` with payload `{"action": "rank_update", "username": "<ign>"}`

### LuckPerms Minecraft Plugin Configuration:
In every Minecraft server's `plugins/LuckPerms/luckperms.conf` (or `config.yml`), ensure Redis messaging is activated:

```hocon
# Enable Redis messaging service
messaging-service="redis"

# Redis Server Configuration
redis {
    address="127.0.0.1:6379"
    password=""
    ssl=false
}
```

When configured, all servers (Velocity proxy, Survival, Lifesteal, Practice, Lobby) listen on the Redis channel and immediately reload the player's updated permission tree from PostgreSQL with zero delay and no relog required.

---

## 4. Maintenance & Operations Cheatsheet

### VPS Deployment & Service Management
```bash
# Check running PM2 services
pm2 list

# Reload backend and frontend
pm2 reload 4 5

# View real-time logs
pm2 logs bmc-backend --lines 50
pm2 logs bmc-frontend --lines 50

# Restart PostgreSQL or Redis
systemctl restart postgresql
systemctl restart redis-server
```

### PostgreSQL Direct CLI Verification
```bash
# Connect to main database
sudo -u postgres psql -d bharatmc_main

# Connect to LuckPerms database
sudo -u postgres psql -d luckperms

# Verify a player's assigned groups
SELECT id, permission, value, server, world FROM luckperms_user_permissions WHERE uuid = '<UUID>';
```
