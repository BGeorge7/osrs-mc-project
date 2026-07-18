# OSRS MC Project

A bare-bones Minecraft 1.21.1 mod using NeoForge 21.1.233 and Java 21.

The starter content is `osrsmc:copper_slate`, a stone-like block available in
the Building Blocks creative tab.

## Development

```powershell
.\gradlew.bat --no-daemon build
.\gradlew.bat --no-daemon runClient
```

The built mod JAR is written to `build/libs`.

The development client also includes JEI for item/recipe browsing and Jade for
showing information about the block or entity under the crosshair. These tools
are development-only and are not bundled in the built mod JAR.

Durable implementation notes for developers and coding agents live under
[`docs/`](docs/).
