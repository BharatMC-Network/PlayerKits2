# 🚀 Universal Project Specification Framework
### Standardized PRD, TRD, App Flow, UI/UX Design Brief, Backend Schema & Implementation Plan

Use this multi-tier specification blueprint at the start of any new project before writing application code.

---

## 1. Product Requirements Document (PRD)

### 1.1 Executive Summary
- **Product Name:** [e.g., Nexus AI Studio]
- **Value Proposition:** What core problem does this solve in 1-2 sentences?
- **Target Audience:** Primary personas (e.g., Solo Founders, Data Analysts, Devs).

### 1.2 Core User Stories & Acceptance Criteria
- **User Story 1:** *As a [user type], I want to [action] so that [benefit].*
  - **Acceptance Criteria:**
    - [ ] Condition A is fulfilled.
    - [ ] Condition B is verified with zero latency regression.
    - [ ] Edge cases (empty results, invalid credentials) present actionable feedback.

### 1.3 Out-of-Scope (Non-Goals for v1)
Explicitly document features deferred to later versions to prevent scope creep during vibe coding.

---

## 2. Technical Requirements Document (TRD)

### 2.1 Architecture & Stack Matrix
| Layer | Chosen Technology | Rationale / Alternatives Considered |
| :--- | :--- | :--- |
| **Frontend Core** | React 19 / Vite / Next.js (App Router) | High-speed SSR/SPA bundling |
| **Styling** | Vanilla CSS Tokens or Tailwind + Radix UI | Accessible headless primitives |
| **State Management** | URL Search Params (`nuqs`) + Zustand | Ephemeral state stays shareable |
| **Backend & DB** | Node.js (Fastify/Express) / SQLite / Postgres | High throughput, local-first support |
| **Inference Router** | OmniRoute (`http://localhost:20128/v1`) | Free aggregated multi-provider fallback |

### 2.2 Performance & Non-Functional Requirements
- **First Contentful Paint (FCP):** < 800ms
- **API Response Latency:** P95 < 200ms
- **Accessibility:** Minimum WCAG 2.1 AA compliance

---

## 3. Application Flow & User Journey

### 3.1 End-to-End State Machine Diagram
```mermaid
stateDiagram-v2
    [*] --> LandingPage
    LandingPage --> Authentication: Click "Get Started"
    Authentication --> Dashboard: Token Verified
    Authentication --> ErrorModal: Auth Failed
    ErrorModal --> Authentication: Retry
    Dashboard --> CreateNewProject: User initiates workflow
    CreateNewProject --> ProcessingState: Submit Spec
    ProcessingState --> ActiveProjectView: Background Task Completes
    ProcessingState --> FallbackErrorState: Provider 429 / Timeout
    FallbackErrorState --> ProcessingState: Auto-Route Next LLM
    ActiveProjectView --> [*]
```

### 3.2 Navigation Routes
- `/` - Marketing / Landing page
- `/auth/login` & `/auth/register` - Authentication screens
- `/dashboard` - Overview & active projects list
- `/project/:id` - Primary workspace / editor canvas
- `/settings` - API keys & gateway provider preferences

---

## 4. UI/UX Design Brief & Visual Intelligence

### 4.1 Chosen Aesthetic Archetype
*(Select exactly one archetype to maintain cohesive visual harmony)*
- [ ] **Magic UI:** Dark slate `#090d16`, ambient glow, border beams, glassmorphic cards (`backdrop-filter: blur(16px)`), marquee badges.
- [ ] **Smooth UI:** Fluid spring physics, magnetic buttons, floating dock navigation, bezier easing (`cubic-bezier(0.16, 1, 0.3, 1)`).
- [ ] **Retro UI:** Neo-brutalist 2px hard borders, 4px solid drop shadows, high-saturation pastels, monospace headers.
- [ ] **Unlumen UI:** Monochromatic minimalism, 1px hairline rules, generous whitespace, pristine typographic hierarchy.

### 4.2 Design Tokens & Theme Variables
```css
:root {
  /* Spacing Scale (8pt Grid) */
  --space-xs: 4px;
  --space-sm: 8px;
  --space-md: 16px;
  --space-lg: 24px;
  --space-xl: 32px;

  /* Typography */
  --font-sans: 'Inter', -apple-system, sans-serif;
  --font-mono: 'JetBrains Mono', monospace;

  /* Semantic HSL Colors */
  --bg-primary: hsl(224, 71%, 4%);
  --bg-surface: hsl(224, 71%, 7%);
  --border-subtle: hsla(217, 33%, 20%, 0.8);
  --accent-primary: hsl(263, 70%, 58%);
  --text-main: hsl(210, 40%, 98%);
  --text-muted: hsl(215, 20%, 65%);
}
```

### 4.3 The 4 Mandatory Component States
1. **Loading State:** Skeleton shimmering shapes matching actual content dimensions.
2. **Empty State:** Illustrated or clean typographic prompt with a direct call-to-action button.
3. **Error State:** Friendly human copy, diagnostic code snippet, and actionable "Retry" button.
4. **Ready State:** Complete functional view with keyboard focus-visible rings (`outline: 2px solid var(--accent-primary)`).

---

## 5. Backend Schema & Data Models

### 5.1 Database Entity Relationship (ERD)
```mermaid
erDiagram
    USERS ||--o{ PROJECTS : owns
    PROJECTS ||--o{ GENERATIONS : contains
    PROJECTS ||--o{ ATTACHMENTS : includes

    USERS {
        uuid id PK
        string email UK
        string password_hash
        timestamp created_at
    }

    PROJECTS {
        uuid id PK
        uuid user_id FK
        string title
        string status
        json metadata
        timestamp updated_at
    }

    GENERATIONS {
        uuid id PK
        uuid project_id FK
        string provider_model
        text prompt
        text output_response
        int token_usage
        timestamp created_at
    }
```

### 5.2 SQL / DDL Schema Blueprint
```sql
CREATE TABLE IF NOT EXISTS users (
    id TEXT PRIMARY KEY,
    email TEXT UNIQUE NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS projects (
    id TEXT PRIMARY KEY,
    user_id TEXT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    title TEXT NOT NULL,
    status TEXT CHECK(status IN ('draft', 'active', 'archived')) DEFAULT 'draft',
    settings JSON,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS generations (
    id TEXT PRIMARY KEY,
    project_id TEXT NOT NULL REFERENCES projects(id) ON DELETE CASCADE,
    provider_model TEXT NOT NULL,
    prompt TEXT NOT NULL,
    response TEXT NOT NULL,
    token_count INTEGER DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_projects_user ON projects(user_id);
CREATE INDEX IF NOT EXISTS idx_generations_project ON generations(project_id);
```

---

## 6. Implementation Plan & Execution Phases

### Phase 1: Foundation & Design Tokens
- [ ] Initialize repository and clean directory structure.
- [ ] Configure `index.css` with CSS variables, design tokens, and chosen UI archetype styles.
- [ ] Set up database connection and run migration scripts.

### Phase 2: Atomic Component Library
- [ ] Implement headless accessible primitives (Dialog, Dropdown, Tabs).
- [ ] Build the 4 mandatory states (Skeleton, Empty, Error, Ready).
- [ ] Ensure WCAG AA contrast (4.5:1) and minimum 44x44px touch targets.

### Phase 3: Business Logic & API Layer
- [ ] Implement backend routes with input validation (e.g., Zod schemas).
- [ ] Connect LLM gateway endpoint (`http://localhost:20128/v1`).
- [ ] Test rate-limit fallback across providers (Gemini -> Groq -> OpenRouter).

### Phase 4: Integration, Self-Testing & Polish
- [ ] Run terminal test suite (`npm run build` / `npm test`).
- [ ] Audit micro-interactions and smooth transitions.
- [ ] Verify zero console errors and clean responsive layouts across mobile & desktop.
