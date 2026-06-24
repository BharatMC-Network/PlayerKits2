# BharatMC Vote Velocity

A small Velocity plugin that listens to NuVotifier votes and forwards them to your BharatMC backend endpoint:

- `POST /voting/plugin/ingest`

## Install

1. Build the jar:
   - `mvn -q -DskipTests package`
2. Copy the jar from `target/` to your Velocity `plugins/` folder.
3. Start Velocity once (it will generate `plugins/bharatmcvotevelocity/config.yml`).
4. Edit `config.yml`:
   - Set `enabled: true`
   - Set `backend-url`
   - Set `plugin-api-key`
5. Restart Velocity.

## Notes

- This plugin requires NuVotifier installed on the proxy.
- Secrets must be kept in `config.yml` (do not hardcode keys into the jar).
