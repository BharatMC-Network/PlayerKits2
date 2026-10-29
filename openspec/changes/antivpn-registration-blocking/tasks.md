# Tasks: Block VPN Connections on Registration

- [x] Create OpenSpec change proposal, design, and task list <!-- id: 1 -->
- [x] Add `block-vpn-on-registration`, `block-registration-kick-message`, and `allow-cloudflare-on-registration` to `antivpn.yml` <!-- id: 2 -->
- [x] Update `AntiVpnManager.java` with helper methods: `isRegistrationVpnBlocked(username, ip)` <!-- id: 3 -->
- [x] Add check to `RegisterCommand.java` to deny registration when on VPN/Proxy <!-- id: 4 -->
- [x] Add check to `EmbeddedAuthSession.java` (Limbo packet auth) to deny `/register` if IP is detected as VPN <!-- id: 5 -->
- [x] Verify build via `build_login.bat` <!-- id: 6 -->
- [x] Run AST graph update via `graphify` <!-- id: 7 -->
