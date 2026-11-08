---
name: website-performance-engineering
description: Comprehensive website performance engineering standard for modern web stacks (Vite, React, Next.js, Vue, Node.js, Express, Fastify, SQL/NoSQL databases, Redis, CDN). Covers frontend bundle optimization, route code splitting, lazy loading, debouncing, request deduplication, optimistic UI, skeleton loaders, backend API compression, database indexing, query optimization, connection pooling, Redis caching with invalidation, image delivery (WebP/AVIF), Core Web Vitals RUM, and production build tuning. Use when building, auditing, refactoring, or optimizing any website or web application.
version: 1.0.0
tags: [performance, vite, react, nextjs, vue, backend, database, redis, bundle-size, web-vitals]
---

# Website Performance Engineering Skill

A comprehensive, production-grade engineering guide for designing, profiling, optimizing, and maintaining high-performance web applications across frontend, API backend, database, caching, and network delivery.

---

## 1. Architectural Decision Framework

Before writing code or optimizing, classify the project context:

```mermaid
flowchart TD
    Start["Web Project Context"] --> Q1{"New or Existing?"}
    Q1 -->|New Build| Green["Performance-First Architecture:<br/>• Budget bundles (<200KB initial JS)<br/>• Route & Heavy Chunk Code Splitting<br/>• DB Indexes & Connection Pools<br/>• Skeleton UI & Debounced Inputs"]
    Q1 -->|Existing App| Inspect["Profile & Measure First:<br/>• Run production bundle analysis<br/>• Inspect DB query logs & schema<br/>• Check network waterfall & headers<br/>• Target top 20% bottlenecks causing 80% delay"]
    
    Green --> ScaleCheck{"High Read / Realtime Scale?"}
    Inspect --> ScaleCheck
    ScaleCheck -->|Yes| Infra["Redis Cache-Aside + Streams / Queues + CDN Edge"]
    ScaleCheck -->|No / Low Traffic| Lean["In-Memory LRU / DB Indexes / HTTP Caching (Keep it Lean)"]
```

> [!IMPORTANT]
> **Anti-Pattern Warning**: Do NOT blindly introduce Redis clusters, background queues, complex microservices, or Edge workers into low-traffic or single-instance applications where standard database indexing, HTTP compression, and Vite code-splitting solve the bottleneck cleanly.

---

## 2. Frontend Performance Engineering

### 2.1 Bundle Budget & Code Splitting
- **Dynamic Imports by Route & Heavy Libraries**: Never statically import multi-megabyte visualization, editor, or charting libraries (`monaco-editor`, `mermaid`, `three`, `skinview3d`, `quill`, `chart.js`, `katex`) in entry points or common layout components.
- **Vite `manualChunks` Partitioning**:
  Group vendor libraries into isolated chunks so updates to application code don't invalidate cached third-party bundles:
  ```javascript
  // vite.config.js
  export default defineConfig({
    build: {
      rollupOptions: {
        output: {
          manualChunks(id) {
            if (id.includes('node_modules')) {
              if (id.includes('mermaid') || id.includes('cytoscape') || id.includes('elkjs')) return 'vendor-mermaid';
              if (id.includes('quill') || id.includes('react-quill')) return 'vendor-quill';
              if (id.includes('monaco-editor')) return 'vendor-monaco';
              if (id.includes('three') || id.includes('skinview3d')) return 'vendor-3d';
              if (id.includes('chart.js')) return 'vendor-charts';
              if (id.includes('katex')) return 'vendor-katex';
              if (id.includes('framer-motion') || id.includes('motion-dom')) return 'vendor-motion';
              if (id.includes('lucide-react') || id.includes('react-icons')) return 'vendor-icons';
              return 'vendor';
            }
          }
        }
      }
    }
  });
  ```
- **Avoid Heavy Barrel File Imports**:
  Import directly from submodules where applicable (e.g. `import FaUser from 'react-icons/fa/FaUser'` or configured icons modules) rather than generic barrel exports that defeat tree-shaking.

### 2.2 Input Debouncing & Request Deduplication
- **Debounce Search & Autocomplete**: Always debounce user text input (`200ms`–`350ms`) before triggering state filters or network requests.
  ```typescript
  export function useDebounce<T>(value: T, delay: number): T {
    const [debounced, setDebounced] = useState<T>(value);
    useEffect(() => {
      const timer = setTimeout(() => setDebounced(value), delay);
      return () => clearTimeout(timer);
    }, [value, delay]);
    return debounced;
  }
  ```
- **Abort Stale In-Flight Requests**: Use `AbortController` in `useEffect` or Axios cancellation tokens so fast-changing inputs abort previous pending HTTP responses.
- **Request Deduplication**: Use SWR or TanStack Query (or custom in-flight promise maps) to deduplicate identical concurrent API requests across sibling components.

### 2.3 UX Loading States & Preventing Layout Shifts (CLS)
- **Skeletons Over Spinners**: Replace full-screen spinners or blank white screens with structure-matching skeleton components (cards, tables, text lines).
- **Explicit Dimensions**: Always provide explicit `width`, `height`, or CSS `aspect-ratio` on images, embeds, and hero banners to prevent Cumulative Layout Shifts (CLS).
- **Optimistic UI Updates**: Immediately update client state for high-confidence actions (e.g., likes, cart quantity toggles, bookmarking) while running API mutation in the background, rolling back on failure.

### 2.4 Re-render Optimization & List Virtualization
- **Strategic `React.memo`**: Wrap high-volume list items (product cards, message bubbles, table rows) with `React.memo` when the parent list updates frequently.
- **Stable Callbacks**: Use `useCallback` on event handlers passed to memoized children to prevent breaking memo equality.
- **List Virtualization**: When rendering >100 dynamic DOM nodes in a scrollable view, use virtualized windowing (`react-window` or `@tanstack/react-virtual`).

### 2.5 Images, Fonts & Assets
- **WebP & AVIF**: Serve raster images in WebP or AVIF with fallback to PNG/JPEG.
- **Lazy Loading**: Native `loading="lazy"` on all images below the initial viewport fold. Set `fetchpriority="high"` and `loading="eager"` exclusively on the single LCP Hero image.
- **Self-Host Subsetted Fonts**: Load only required font weights (e.g., `400`, `600`, `700`) using WOFF2 format with `font-display: swap`.

---

## 3. Backend & API Optimization

### 3.1 Response Compression
Enable Brotli or Gzip compression for all text-based API responses (`application/json`, `text/html`, `text/css`, `application/javascript`):
```typescript
import compression from 'compression';

app.use(compression({
  level: 6,
  threshold: 1024, // Only compress responses > 1 KB
  filter: (req, res) => {
    if (req.headers['x-no-compression']) return false;
    return compression.filter(req, res);
  }
}));
```

### 3.2 Selective Fields & Eliminating N+1 Queries
- **Select Only Necessary Columns**: Never query `SELECT *` / unconstrained `findMany` when only 3-4 fields are required by the UI.
  ```typescript
  // Bad
  const users = await prisma.users.findMany();
  
  // Good
  const users = await prisma.users.findMany({
    select: { id: true, minecraft_username: true, avatar_url: true }
  });
  ```
- **Eliminate N+1 Queries**: Replace loop-based child queries with relational `include`, batch `WHERE id IN (...)`, or SQL joins.

### 3.3 Database Connection Pooling & Timeouts
- Set optimal connection pool sizes according to available database memory and CPU cores (typically `pool_size = (num_cores * 2) + effective_spindle_count`).
- Set explicit statement timeouts (`statement_timeout = 5000ms`) on web queries to prevent runaway queries from tying up pool connections.

### 3.4 API Pagination & Limits
- Enforce strict default and maximum query limits (`take: Math.min(parseInt(limit) || 20, 100)`).
- For large datasets (>50,000 records), prefer keyset/cursor pagination (`WHERE id > last_seen_id ORDER BY id ASC LIMIT 20`) over expensive deep offsets (`OFFSET 10000`).

### 3.5 AI Response Streaming
- Wherever AI completions (Gemini, Claude, OpenAI) generate content, stream tokens chunk-by-chunk using Server-Sent Events (SSE) or HTTP chunked transfer encoding (`res.write(...)`) rather than blocking the HTTP connection until the entire multi-paragraph completion finishes.

---

## 4. Database Indexing & Query Strategy

### 4.1 Index Selection Rules
1. **Foreign Keys**: Every foreign key column used in joins (`category_id`, `user_id`, `order_id`) must have an index.
2. **Filtering Columns (`WHERE`)**: Columns frequently queried with equality or range filters (`status = 'Active'`, `is_featured = true`, `created_at DESC`) need composite or single indexes.
3. **Compound Indexes**: Order columns by selectivity and filter pattern: `[status, category_id, created_at]`.
4. **Unique Lookups**: Unique columns queried by URL or slug (`slug`, `custom_url`, `minecraft_username`) require unique or index constraints.

### 4.2 Non-Destructive Migrations
- Never drop columns or run destructive migrations during performance tuning tasks.
- In Prisma, add `@@index([column_name], map: "idx_table_column")` and validate with `prisma validate` before deployment.

---

## 5. Redis Caching & Invalidation Architecture

### 5.1 When to Cache in Redis
Cache read-heavy, low-mutation data accessed repeatedly across concurrent users:
- Global settings & navigation menus (`TTL: 1 hour`)
- Public store categories & featured catalog items (`TTL: 5-15 mins`)
- Leaderboards & aggregated stats (`TTL: 1-5 mins`)
- Rate-limiting counters & temporary session locks

### 5.2 Cache-Aside Pattern with Safe Fallback
Always design Redis operations so a Redis outage never crashes the web application:
```typescript
export async function getCachedOrFetch<T>(
  key: string,
  ttlSeconds: number,
  fetcher: () => Promise<T>
): Promise<T> {
  try {
    if (redisService.isReady()) {
      const cached = await redisService.get(key);
      if (cached) return JSON.parse(cached);
    }
  } catch (err) {
    console.warn(`[Cache] Read failed for ${key}, falling back to DB:`, err);
  }

  const freshData = await fetcher();

  try {
    if (redisService.isReady() && freshData) {
      await redisService.set(key, JSON.stringify(freshData), ttlSeconds);
    }
  } catch (err) {
    console.warn(`[Cache] Write failed for ${key}:`, err);
  }

  return freshData;
}
```

### 5.3 Deterministic Cache Invalidation
Whenever mutations occur (`createProduct`, `updateProduct`, `deleteProduct`), immediately invalidate the affected Redis keys or namespaces (`bharatmc:products:*`).

---

## 6. Static Asset Delivery & Caching Headers

### 6.1 Cache-Control Header Directives
| Asset Type | Cache-Control Header | Reason |
| :--- | :--- | :--- |
| **Hashed JS/CSS (`/assets/app-[hash].js`)** | `public, max-age=31536000, immutable` | Filename changes on every build |
| **Static Uploads/Images (`/uploads/*`)** | `public, max-age=604800, immutable` | High cache longevity |
| **HTML Entry Points (`index.html`)** | `no-cache, must-revalidate` | Ensures users immediately receive new chunk hashes on deploy |
| **Dynamic API Endpoints (`/api/*`)** | `no-store, private` | Real-time state protection |

---

## 7. Performance Monitoring & Core Web Vitals (RUM)

Track Core Web Vitals directly in the client without heavy third-party tracking scripts using native `PerformanceObserver`:

| Metric | Target | Description |
| :--- | :--- | :--- |
| **LCP** (Largest Contentful Paint) | `< 2.5s` | Render time of largest image or text block |
| **INP** (Interaction to Next Paint) | `< 200ms` | Responsiveness to user taps/clicks/keys |
| **CLS** (Cumulative Layout Shift) | `< 0.1` | Visual stability of layout during load |
| **TTFB** (Time to First Byte) | `< 600ms` | Server network + response preparation latency |

---

## 8. Performance Verification Checklist

Before completing any performance task:
1. [ ] **Build Validation**: Execute production build (`vite build` / `npm run build`) and confirm total initial vendor chunk size is within budget.
2. [ ] **Bundle Analysis**: Verify that no non-critical heavy modules are bundled in the primary entry chunk.
3. [ ] **Compression Check**: Ensure Gzip/Brotli headers (`content-encoding: gzip` or `.br`) are generated and served.
4. [ ] **Query Review**: Verify database queries select only required columns and utilize indexes.
5. [ ] **UX Verification**: Verify skeleton loaders render without layout jump before data loads.
6. [ ] **No Regression**: Confirm existing authentication, forms, mutations, and permissions remain functional.

