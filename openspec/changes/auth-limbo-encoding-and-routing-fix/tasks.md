# Tasks: auth-limbo-encoding-and-routing-fix

- [x] Create OpenSpec change proposal
- [x] Configure `JavaCompile` UTF-8 encoding in `Plugins/bharatmc-login/build.gradle`
- [x] Update `BaseAuthCommand.java` to auto-redirect authenticated players stuck in Limbo on `/login`
- [x] Verify `AuthUtils.java` encoding and serialization resilience
- [x] Compile and verify `bharatmc-login` using OpenJDK 25
- [x] Counter-verify compilation artifacts and string bytecodes
- [x] Run `graphify update .` to synchronize knowledge graph
