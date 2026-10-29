---
name: openspec-workflow
description: Spec-Driven Development (SDD) framework to preserve context across AI coding sessions, track delta changes, and avoid architectural drift.
---

# OpenSpec Spec-Driven Development Skill

OpenSpec preserves project context, architecture decisions, and task checklists directly as version-controlled Markdown files in the repository.

## The OpenSpec Cycle

### 1. Initialize OpenSpec in Any Repository
```bash
openspec init
```
This generates the `openspec/` structure and registers commands across all coding agents.

### 2. Propose a Feature or Refactor
Instead of freeform vibe prompting, draft an isolated change proposal:
```bash
openspec change new <feature-name>
```
This creates:
- `proposal.md`: Why the change is being made and its scope.
- `specs/`: Detailed user scenarios and behavioral constraints.
- `design.md`: Technical approach, architecture choices, and database impacts.
- `tasks.md`: Atomic implementation checklist.

### 3. Verify Spec Status & Progress
```bash
openspec status
openspec list
```

### 4. Archive Completed Change
Once the task checklist is completed and verified by tests:
```bash
openspec archive <feature-name>
```
This merges the proposal into the project's living specs history, allowing any new AI session to immediately pick up full context with zero loss.
