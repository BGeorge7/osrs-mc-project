# Dependency Strategy

## Required

NeoForge 21.1.233 is the only dependency required by the built mod.

## Development Only

The development client loads these through `localRuntime`:

- JEI `19.39.0.368` for item and recipe browsing.
- Jade `15.10.5+neoforge` for inspecting blocks and entities.

Both are resolved from Modrinth's Maven repository. They are not bundled into
the OSRS MC Project JAR and are not required by players who install the JAR.

Add future optional APIs as `compileOnly` where possible and runtime testing
tools as `localRuntime`.
