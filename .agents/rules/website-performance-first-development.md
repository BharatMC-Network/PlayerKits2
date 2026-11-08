---
trigger: model_decision
description: Apply performance-first architecture standards whenever creating a new website, initializing a new frontend/backend (Vite, React, Next.js, Vue, Express, Fastify), or building major new website modules.
---

# Website Performance-First Development Rule

This rule governs the creation of new websites, frontend applications, backend services, and major architectural features.

---

## 1. Trigger Conditions

Apply this rule whenever:
- Creating a new website or web application from scratch.
- Initializing a new Vite, React, Next.js, Vue, or web project.
- Setting up a new frontend or backend service.
- Architecting a major new website module where performance, bundle size, or query scalability matters.

---

## 2. Mandatory Skill Activation

Whenever this rule is triggered, you **MUST** review and adhere to the guidelines in:
👉 [`website-performance-engineering`](file:///d:/BharatMC/BharatMC%20V5.0/.agents/skills/website-performance-engineering/SKILL.md)

---

## 3. Mandatory Development Standards

1. **Design for Performance First**: Build with performance in mind from step one rather than retrofitting after architectural debt accumulates.
2. **Bundle Budget & Code Splitting**:
   - Establish route-based lazy loading from the start.
   - Separate heavy third-party libraries (visualizers, editors, 3D engines) into async manual chunks in the bundler configuration.
   - Avoid oversized barrel imports and unnecessary npm dependencies.
3. **Data Fetching & API Design**:
   - Select only the database columns actually needed by the UI.
   - Implement pagination (offset or cursor-based) from day one for collections and lists.
   - Prevent N+1 queries using relational joins or batching.
   - Add database indexes on all foreign keys, status filters, and query sorting columns.
4. **UX & Rendering Experience**:
   - Provide structure-matched skeleton loading states for pages, cards, and tables instead of blank screens.
   - Provide explicit width/height or aspect ratios on media containers to prevent layout shifts (CLS).
   - Debounce search and filter inputs (`200ms`–`350ms`) before firing network requests or heavy array recalculations.
5. **Network & Delivery**:
   - Enable Brotli/Gzip compression on the backend server.
   - Configure cache headers: immutable long-lived headers for hashed static assets, `no-cache` for HTML entry points.
   - Serve modern image formats (WebP/AVIF) with lazy loading below the fold.
6. **Lean Infrastructure Principle**:
   - Do NOT blindly introduce external caching layers (Redis), background queues (BullMQ), or SSR into simple applications without genuine scale/traffic requirements.
   - Choose architecture based on actual system requirements and scale.
7. **Verification**:
   - Always run production builds and verify clean chunk splitting and bundle sizes before completing work.

