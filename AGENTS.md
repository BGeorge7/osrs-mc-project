# Repository Instructions

- Target Minecraft 1.21.1, NeoForge 21.1.233, and Java 21.
- Check `git status --short` and preserve existing user changes.
- Read the relevant files under `docs/` before changing behavior or architecture.
- Update `docs/` when a decision or game mechanic should survive the current task.
- Use the Gradle Wrapper and keep JEI/Jade development-only.
- Run `.\gradlew.bat --no-daemon build` after changes.
- Never terminate unrelated Java or Minecraft processes.
