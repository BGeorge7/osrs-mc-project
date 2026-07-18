# Agent Development Notes

Use this file for durable version-specific discoveries and implementation traps.

- Baseline: Minecraft 1.21.1, NeoForge 21.1.233, ModDevGradle 2.0.141,
  Gradle 9.3.1, and Java 21.
- Minecraft 1.21.1 uses resource-pack format 34.
- The project uses NeoForge's default mappings; Parchment is not configured.
- ModDevGradle 2.0.141 does not create `localRuntime` implicitly. The build
  declares `runtimeClasspath.extendsFrom localRuntime` before using it.
- Keep development convenience mods on `localRuntime` so they are not published
  as dependencies or bundled into the mod JAR.
