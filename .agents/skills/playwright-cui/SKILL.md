---
name: playwright-cui
description: Token-efficient headless browser automation, UI testing, and snapshot inspection via the official @playwright/cli tool.
---

# Playwright CUI / CLI Automation Skill

Use `@playwright/cli` to verify frontend layouts, test interactive user flows, and capture screenshots without bloating LLM context tokens.

## Common CLI Commands

### 1. Launch & Navigate
```bash
playwright-cli open http://localhost:3000 --headed
# or in headless mode
playwright-cli open http://localhost:3000
```

### 2. Element Interaction with Snapshot Refs
When interacting with elements, Playwright CLI returns lightweight accessibility references (e.g., `e12`, `e45`):
```bash
# Click a button using its snapshot ref or selector
playwright-cli click e12
playwright-cli click "button[type='submit']"

# Type into inputs
playwright-cli type e45 "testuser@example.com"
playwright-cli press Enter
```

### 3. Capture Screenshots & Visual Verification
```bash
playwright-cli screenshot ./screenshot.png
```

### 4. Cleanup
```bash
playwright-cli close
```
