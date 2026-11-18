# Credentials & Database Connectivity Rule

## Mandatory Policy on Database Credentials & Relinking

1. **Never Guess or Probe Passwords**:
   - Never attempt to guess, brute-force, or run trial-and-error password lists against databases, services, or servers.
   - If a database password, encryption key, or service credential is missing, unlinked, or failing authentication, **STOP IMMEDIATELY AND ASK THE USER**.

2. **Always Ask for Credentials**:
   - Whenever any connection (PostgreSQL, LuckPerms, LiteBans, BharatCore, Redis, MongoDB, or external API) is broken due to authentication/credentials, request the exact ID, password, or configuration from the user directly.
   - Do not overwrite existing stored credentials with guesses or placeholders.

3. **Deploy & Push with User Permission**:
   - Commit and push only validated code.
   - Verify with the user before applying live database migrations or credential overwrites in production environments.
