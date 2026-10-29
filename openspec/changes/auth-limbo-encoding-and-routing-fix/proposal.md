# Change: auth-limbo-encoding-and-routing-fix

## Why
1. Mojibake characters (`Â`, `â€¢`) appeared across client in-game UI (Bossbar, Actionbar, Chat, Title) because Gradle compiled `bharatmc-login` without an explicit `options.encoding = 'UTF-8'` on Windows, causing `javac` to default to `windows-1252`.
2. When players are in Limbo and an active Redis/proxy session already exists (or backend lobbies were unreachable during initial routing), running `/login <password>` blocked them with `"You are already logged in!"` / `"You are already authenticated."`, locking players into Limbo.
3. In `AuthUtils.color(...)`, strings containing UTF-8 characters without `§` or `&` were falling through to standard or failing deserializers rather than safely normalizing legacy § and MiniMessage markup.

## Scope
- `Plugins/bharatmc-login/build.gradle`: Explicitly configure `options.encoding = 'UTF-8'` across `JavaCompile`.
- `Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java`: When `authenticated == true` and player is currently in Limbo, instead of denying the command, attempt an immediate redirect to available lobby via `RedirectUtil.releaseAndRedirect(player, plugin)`.
- Rebuild `bharatmc-login-5.0.0-all.jar` using OpenJDK 25 and distribute to plugin runtime paths.
- Update Graphify knowledge graph AST.
