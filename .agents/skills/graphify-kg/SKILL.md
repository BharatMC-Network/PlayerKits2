---
name: graphify-kg
description: Turn any codebase or documentation into a local AST knowledge graph using graphify, preventing token waste and mapping full project architecture.
---

# Graphify Knowledge Graph Skill

`graphify` indexes codebases via tree-sitter AST parsing into a local, queryable graph (`graphify-out/`), eliminating fuzzy file grepping and reducing AI token usage by up to 80%.

## Core Commands

### 1. Build Codebase Knowledge Graph
```bash
graphify .
# or for AST code extraction without external LLM calls
graphify extract . --code-only
```

### 2. Export Visual Graph & Call Flow
```bash
# Interactive HTML visualization
graphify export html

# Call-flow architecture diagrams
graphify export callflow-html
```

### 3. Querying Graph in Prompts
Whenever onboarding into an unfamiliar codebase or planning complex refactors:
- Inspect `graphify-out/GRAPH_REPORT.md`
- Query symbol connections directly before editing files.
