---
trigger: model_decision
description: Apply performance profiling, non-destructive optimization, bundle code-splitting, database indexing, and query tuning when modifying, refactoring, or optimizing an existing website or web service.
---

# Existing Website Performance Optimization Rule

This rule governs how you inspect, profile, modify, and optimize existing web applications, frontends, APIs, and databases.

---

## 1. Trigger Conditions

Apply this rule whenever:
- Working on or modifying an existing website, web app, frontend, or backend.
- Investigating slow page load times, sluggish UI interactions, or slow API endpoints.
- Performing an explicit performance audit or optimization task.
- Refactoring existing web code, database queries, or build configurations.
- Adding features to an existing website that could introduce bundle bloat or query slowdowns.

---

## 2. Mandatory Skill Activation

Whenever this rule is triggered, you **MUST** consult and follow the implementation patterns in:
👉 [`website-performance-engineering`](file:///d:/BharatMC/BharatMC%20V5.0/.agents/skills/website-performance-engineering/SKILL.md)

---

## 3. Operational Modes: Feature Development vs. Explicit Optimization

You must distinguish between two different contexts:

### Mode A: Standard Feature or Bug Fix Request
- Apply performance best practices (proper imports, no N+1 queries, debouncing, memoization where beneficial) as a natural part of coding.
- Do **NOT** perform a massive project-wide audit, rewrite working unrelated infrastructure, or delay the requested feature.

### Mode B: Explicit Performance Optimization Task
- Conduct a structured, measurement-driven optimization following the steps below.

---

## 4. Mandatory Optimization Workflow (Mode B)

### Step 1: Understand Before Modifying
- Inspect the existing bundler (`vite.config.*`, `webpack.config.*`), frontend framework, backend API structure, database ORM/schema, and caching layers.
- Check which optimizations are already in place before suggesting replacements.
- Never blindly rewrite working systems or swap frameworks.

### Step 2: Measure & Profile First
- Run the production build (`vite build` / `npm run build`) to inspect raw and compressed chunk sizes.
- Identify the genuine bottlenecks (e.g., monolithic vendor chunks, missing DB indexes, uncompressed API payloads, non-debounced filters) rather than guessing.

### Step 3: Implement Non-Destructive Improvements
- **Bundle & Code Splitting**: Move non-critical heavy dependencies into dynamic lazy imports or bundler manual chunks.
- **Backend Compression & Headers**: Ensure gzip/brotli compression is active for API payloads and static assets have appropriate `Cache-Control` headers.
- **Database Query Tuning**: Eliminate N+1 loops, select only required fields, and add indexes to frequently filtered columns non-destructively.
- **Caching**: Use Redis or memory caches where real read-traffic bottlenecks exist, pairing cache-aside with reliable cache invalidation on mutations.
- **UX**: Add skeleton loading states and debounce user input to eliminate layout shift and typing lag.

### Step 4: Strict Preservation Rules
1. Do NOT break existing API contracts, database integrity, or authentication mechanisms.
2. Do NOT remove features to improve speed.
3. Do NOT execute destructive migrations or drop columns.
4. Keep all changes consistent with the existing codebase style and architecture.

### Step 5: Verification & Measurement
- Execute production builds, typechecks, and tests.
- Compare before-and-after metrics (bundle size reduction, gzip/brotli sizes, query indexing).
- Clearly report implemented changes and any remaining deployment steps (such as `prisma db push` on the production server).

