---
name: context7-docs
description: Real-time documentation and code example lookup for over 2,000 modern libraries (Next.js, Supabase, Tailwind, etc.) preventing LLM hallucinations.
---

# Context 7 Documentation Lookup Skill

Use Context 7 to pull up-to-date syntax, API methods, and real-world examples directly into your prompt context.

## How to Trigger Documentation Lookups

### 1. In Prompt Queries
When drafting code using rapidly evolving frameworks, explicitly instruct:
> *"Use Context7 to inspect current API syntax for [Library/Feature], then generate the implementation."*

### 2. Context 7 CLI Mode
```bash
npx ctx7 query "supabase auth sign in with password react"
```

### 3. Verification Protocol
Always cross-reference generated code against the active Context 7 API signature before committing file changes to eliminate deprecated function calls.
