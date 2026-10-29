# Proposal: Block VPN and Proxy Connections on /register (Strict Registration Policy)

## Why
Allowing players to register new cracked accounts over VPNs or Proxies (including datacenter nodes and rotating proxies) enables bad actors to bypass the max-accounts-per-IP limit and spin up unlimited alt accounts. 

While players may want to connect/log in to their already existing accounts from various networks (or Cloudflare WARP), **new account registration (`/register`) must be strictly blocked if connected via any VPN or proxy**, unless explicitly whitelisted by an administrator.

## Scope
1. **Configurable Policy in `antivpn.yml`**:
   - `block-vpn-on-registration`: (default `true`) - When enabled, `/register` strictly verifies whether the player's connection IP is a VPN or proxy.
   - `allow-login-with-vpn`: (default `true`) - Existing registered players can continue to log in via VPN if proxy-level PreLogin blocking is toggled off or selective.
   - Distinct kick / error message for registration block:
     e.g., `✕ REGISTRATION RESTRICTED: You cannot register a new account while connected to a VPN or proxy. Please disconnect and register directly.`
2. **Registration Interception**:
   - In `RegisterCommand.java` and `EmbeddedAuthSession.java` (in-game chat auth & limbo auth), perform the Anti-VPN inspection before account creation.
   - Player / IP exemptions (whitelist) still allow verified exceptions (e.g. admin whitelist).
   - Cloudflare ranges check: Configurable whether Cloudflare/WARP is also barred from creating brand-new accounts or permitted.
