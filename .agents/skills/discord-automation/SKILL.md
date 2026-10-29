---
name: discord-automation
description: Automate Discord operations (messages, channels, roles, reactions, webhooks, audit logs, and bot integrations) using REST APIs, MCP tool schemas, and Discord.js automation workflows.
---

# Discord Automation Skill (MCP & REST API Workflows)

This skill provides operational patterns for automating Discord tasks programmatically using Discord REST APIs, bot automation scripts, and Model Context Protocol (MCP) integrations.

---

## 1. Core Automation Operations

### Channel & Message Operations
- **Sending Rich Messages**: Use JSON embeds with consistent branding, status colors, and timestamps.
- **Batch Deletion / Purging**: Purge messages under 14 days old via `bulkDelete(count)`; messages older than 14 days must be deleted sequentially due to Discord API limitations.
- **Reactions & Polls**: Automate reaction listeners for self-assigning roles or tallying player votes.

### Role & Member Management
- **Role Assignment**: Assign or strip member roles programmatically without triggering role hierarchy errors. (Bot's highest role must be positioned above the roles it manages).
- **Audit Logging**: Listen to `GuildAuditLogsEntry` events to detect unauthorized kicks, bans, or channel deletions.

### Webhook Automations
- **Stateless Broadcasting**: Use Webhook URLs (`https://discord.com/api/webhooks/{id}/{token}`) for server status updates, voting alerts, and store purchase announcements without maintaining an active bot gateway connection.

---

## 2. API Guardrails & Security

- **Rate Limit Handling**: Discord returns `429 Too Many Requests` with a `retry_after` header (in seconds or ms). Automation scripts must implement exponential backoff.
- **Token Security**: Never log or expose `DISCORD_BOT_TOKEN` or webhook tokens.
- **Permission Checking**: Always verify `member.permissions.has(PermissionFlagsBits.ManageRoles)` before dispatching administrative commands.
