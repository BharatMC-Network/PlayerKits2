# Clean Workspace Policy: Temporary and One-Time Scripts

## Rule:
1. **Never create temporary, diagnostic, one-off test, check, or scratch scripts directly in the workspace root.**
2. When creating any temporary test script (e.g. `test_*.py`, `check_*.js`, `find_*.cjs`, `check_*.py`, etc.), always place it inside:
   - `scripts/temp/` (for workspace scripts), or
   - `<appDataDir>\brain\<conversation-id>\scratch\` (agent scratch dir).
3. If temporary scripts are created inside subprojects (like `bmc/backend/scratch/`), keep them inside dedicated `scratch/` or `temp/` folders and never directly in project root folders.
4. Clean up disposable one-off verification scripts when done if they are no longer needed, or keep them neatly organized inside `scripts/temp/`.

