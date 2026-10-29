---
name: skillui-extractor
description: Reverse-engineer design systems from any live URL, local codebase, or Git repository using the skillui engine, outputting DESIGN.md and SKILL tokens.
---

# SkillUI Design System Extractor Skill

Use `skillui` to statically extract typography, color palettes, spacing hierarchies, component structure, and animations from any target reference.

## Extraction Commands

### 1. Extract from a Live URL
```bash
skillui --url https://example.com --out ./design-tokens --mode ultra
```

### 2. Extract from a Local Project Directory
```bash
skillui --dir ./my-reference-app --out ./design-system
```

### 3. Extract from a Git Repository
```bash
skillui --repo https://github.com/shadcn-ui/ui.git --out ./shadcn-tokens
```

## Integrating Extracted Tokens
Extracted tokens in `DESIGN.md` should be immediately converted into CSS custom properties (`:root { ... }`) in `index.css` according to your project's chosen UI archetype.
