# BharatMC Infrastructure & Server Fleet Reference

This document maintains the master inventory of all production servers, IPs, roles, active ports, reverse proxies, and services across the BharatMC & Sryel Network.

---

## 1. Production Server Fleet Inventory

| Server Role | Public IP | Hostname / rDNS | OS / Kernel | Reverse Proxy | Primary Responsibilities |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Mail & Webmail Server** | `103.98.194.60` | `stalwart.sryel.com` | Ubuntu 24.04 LTS (Noble) | Caddy v2.6.2 | Dedicated Stalwart Mail Server, Bulwark Webmail, JMAP, SMTP, IMAP, TLS/SSL, DKIM signing, rDNS PTR. |
| **Primary Database & Web VPS** | `157.15.98.189` | `157.15.98.189` | Ubuntu 22.04 LTS (Jammy) | Caddy v2 | PostgreSQL 14, MongoDB, Redis Cluster/Cache, BharatMC API Backend (`:8888`), Frontend (`:5500`), Navinseva, bmc.best shortlinks, Canvas Whiteboard (`:3001`). |
| **Game Server / Node (R9)** | `103.98.194.81` | `r9.sryel.com` | Linux | — | High-performance Minecraft Game Nodes (PaperMC / Velocity proxy / Folia servers). |
| **Legacy / Secondary Node** | `103.224.247.244`| `ftp.sryel.com` / `whm.sryel.com` | Linux | — | Webdisk, FTP, secondary management. |

---

## 2. Dedicated Mail Server Details (`103.98.194.60`)

- **Host IP**: `103.98.194.60`
- **Reverse DNS (PTR)**: `stalwart.sryel.com` &rarr; `103.98.194.60`
- **Stack Directory**: `/opt/mail-server/docker-compose.yml`
- **Reverse Proxy**: Native Caddy systemd service (`/etc/caddy/Caddyfile`)
- **Let's Encrypt SSL**: Auto-renewed via Caddy HTTP-01 challenge.

### Hosted Web Interfaces:
1. **Bulwark Webmail**:
   - **URL**: [https://mail.sryel.com/](https://mail.sryel.com/)
   - **Internal Port**: `127.0.0.1:3005` &rarr; Caddy reverse proxy to `mail.sryel.com`
   - **Supported Domains**: `sryel.com`, `bharatmc.com`, `bharatmc.net`, `bharatmc.fun`, `navinseva.com`, `bmc.best`
   - **Setup Path**: `/app/data` (mapped to `/opt/mail-server/bulwark-data`)
2. **Stalwart Administration & JMAP**:
   - **URL**: [https://stalwart.sryel.com/admin/](https://stalwart.sryel.com/admin/)
   - **Internal Port**: `127.0.0.1:8080` &rarr; Caddy reverse proxy to `stalwart.sryel.com`
   - **CORS Allowed Origins**: `https://mail.sryel.com` (with full credentials and preflight handling)

### Mail Protocol Ports (Host Binding):
- `25` : SMTP Inbound (relay / mail exchange)
- `465` : SMTPS (Implicit TLS authenticated submission)
- `587` : Submission (STARTTLS)
- `143` : IMAP (Plain / STARTTLS)
- `993` : IMAPS (Implicit TLS)
- `4190` : ManageSieve (Server-side mail filter management)

### Client Connection Settings (Thunderbird / Apple Mail / Outlook):
- **Incoming Mail (IMAP)**: `stalwart.sryel.com`, Port `993`, Security `SSL/TLS`
- **Outgoing Mail (SMTP)**: `stalwart.sryel.com`, Port `465`, Security `SSL/TLS`
- **Username**: Full email address (e.g. `admin@sryel.com` or `krishna@bharatmc.com`)
- **Password**: Account password

---

## 3. DNS & Domain Configuration Matrix

| Domain / Host | Type | Target / Value | Cloudflare Proxy | Purpose |
| :--- | :--- | :--- | :--- | :--- |
| `stalwart.sryel.com` | `A` | `103.98.194.60` | **DNS only (Grey Cloud)** | Primary Mail Exchange & JMAP Host (Must match PTR) |
| `mail.sryel.com` | `A` | `103.98.194.60` | **DNS only (Grey Cloud)** | Bulwark Webmail Root URL |
| `smtp.sryel.com` | `A` | `103.98.194.60` | **DNS only (Grey Cloud)** | SMTP Host Alias |
| `sryel.com` | `MX` | `stalwart.sryel.com` (Priority 10) | **DNS only** | Incoming Mail Exchange |
| `sryel.com` | `TXT` | `"v=spf1 ip4:103.98.194.60 mx ~all"` | **DNS only** | SPF Sender Policy |
| `_dmarc.sryel.com` | `TXT` | `"v=DMARC1; p=quarantine; rua=mailto:admin@sryel.com"` | **DNS only** | DMARC Protection |
| `v1-ed25519-20261112._domainkey.sryel.com` | `TXT` | `"v=DKIM1; k=ed25519; h=sha256; p=3l91XfLXaL184jumEOWMsBFcZrf/6Us+GRtRX1adAFg="` | **DNS only** | DKIM Signature Verification |

---

## 4. Primary Database & Web Server Details (`157.15.98.189`)

- **Host IP**: `157.15.98.189`
- **Services**:
  - PostgreSQL (`5432`) - Stores `bharatmc_main`, `luckperms`, `litebans_db`, `bharatcore_lifesteal`
  - MongoDB (`27017`) - Article content, analytics, logs
  - Redis (`6379`) - Game server sync, queue, token stores
  - BharatMC Web API (`8888`) - PM2 `bmc-backend`
  - BharatMC Frontend (`5500`) - PM2 `bmc-frontend`
  - Caddy Reverse Proxy (`80`/`443`) - Manages SSL for `bharatmc.net`, `api.bharatmc.net`, `navinseva.com`, `bmc.best`
