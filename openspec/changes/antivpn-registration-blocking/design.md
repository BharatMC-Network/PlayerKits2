# Design Document: Standalone Anti-VPN & Registration Alt Mitigation

## Context & Objectives
To mitigate proxy abuse, botnet registration spam, and alt-account limit bypasses, we have established a modular Anti-VPN subsystem with:
1. Complete separation of Anti-VPN controls into `antivpn.yml`.
2. Cloudflare / 1.1.1.1 WARP range integration to prevent false kicks for low-ping players.
3. Registration gatekeeping to prevent alt account creation via VPNs or WARP while allowing existing players to log in and play normally.
4. Player-level database whitelist (`vpn_whitelist`) supporting both Java Premium and Cracked players.

## Architecture
- **Configuration Plane**: `antivpn.yml` in data folder, hot-reloadable without proxy reboot.
- **Cache & Performance**:
  - CIDRs converted to `BigInteger` bit shifts for $O(1)$ memory comparison.
  - Redis 7-day TTL caching on IP reputation lookups (`auth:vpn:<ip>`).
  - Asynchronous background updates from official Cloudflare CIDR endpoints.
- **Data Layer**:
  - `vpn_whitelist` table in PostgreSQL with conflict resolution (`ON CONFLICT (username) DO UPDATE`).
  - Case-insensitive username lookup with audit fields (`whitelisted_by`, `reason`, `whitelisted_at`).

## Flow Diagram
```mermaid
graph TD
    A[PreLoginEvent] --> B{Anti-VPN Enabled?}
    B -- No --> Z[Allow Handshake]
    B -- Yes --> C{Is Whitelisted IP/Player/Cloudflare?}
    C -- Yes --> Z
    C -- No --> D{Lookup Blackbox / Redis}
    D -- Is VPN --> E[PreLoginComponentResult: Denied]
    D -- Clean --> Z
    
    F[/register Command] --> G{block-vpn: true?}
    G -- No --> J[Proceed with Hash & DB Insert]
    G -- Yes --> H{Is Whitelisted Player / Raw Residential IP?}
    H -- No (VPN/WARP) --> I[Send Registration Error & Block]
    H -- Yes --> J
```
