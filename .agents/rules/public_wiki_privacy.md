# Public Content, Wiki & Documentation Privacy Rule

This rule strictly governs all public-facing content across BharatMC, including:
- Official Wiki pages (`/wiki/*`)
- Help articles, guides, and FAQs
- Public announcements, community rules, and forum articles
- Player-facing UI tooltips, helpers, and alerts

---

## 🔒 1. Strict Privacy & Zero Internal Disclosure

Public content is accessible to **all players, creators, guests, search engines, and malicious actors**. Under NO circumstances should public documentation disclose:

1. **Internal Architecture & Infrastructure:**
   - Server internal layout, backend ports (e.g. `8888`), database technologies (e.g. `Prisma`, `PostgreSQL`, `Redis`), internal hostnames, or proxy forwarding paths.
2. **Admin & Staff Portals:**
   - Internal URL paths (e.g. `/admin/*`, `/admin/creator/settings`), navigation trees, internal menu tabs, or internal permissions (e.g. `admin.creator.view`).
   - Do NOT tell public users or creators how the staff review panel looks, how admin tables work, or where administrative buttons are located.
3. **Internal Operational Playbooks:**
   - Staff SOPs, internal moderation policies, backchannel workflows, verification crawler internal implementations, or internal database flags.
   - Staff/Admin guides belong strictly in private internal staff documentation, NEVER in the public Wiki.
4. **Internal Entity Names & Sensitive Schemas:**
   - Internal table names (e.g. `wiki_pages`, `system_settings`), internal column names, internal Redis stream keys, or internal API endpoints.

---

## 🎯 2. What Belongs in the Public Creator Wiki

Public Creator Wiki articles MUST be written strictly from the **Creator's Perspective**:
- **Application Guidelines:** Eligibility requirements, channel standards, and how to apply via `/creator/apply`.
- **Formatting & Verification:** Required brand tags, official server IPs, hashtags, and step-by-step instructions on updating YouTube Studio / Instagram Reels descriptions.
- **Creator Perks & Economy:** Commission rates, BMC Coin conversion benefits, player referral discounts, and server perks.
- **Support Channels:** How to reach staff via public community tickets or `#creator-support` on the official Discord.

---

## 🛡️ 3. Pre-Publication Enforcement Checklist

Before publishing or seeding any Wiki article or public guide:
- [ ] Does this article mention `/admin/*` or any administrative navigation? -> **REMOVE**
- [ ] Does it instruct staff or admins rather than the player/creator? -> **REMOVE or MOVE to Internal Docs**
- [ ] Does it reveal backend internals, database columns, or security crawler mechanics? -> **REWRITE from user perspective**
- [ ] Is all copy professional, user-focused, and player-actionable? -> **APPROVED**
