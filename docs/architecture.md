# Architecture

## Entry Point

`com.example.osrsmc.OsrsMcMod` is the NeoForge entry point. It registers block
and item deferred registers and adds mod items to creative tabs.

## Registries

- `registry.ModBlocks` owns block registrations.
- `registry.ModItems` owns item and block-item registrations.

## Resources

Static JSON under `src/main/resources` defines block states, models, loot,
mining tags, and localization. Mod metadata is generated from
`src/main/templates/META-INF/neoforge.mods.toml` using values from
`gradle.properties`.

There is currently no networking, saved data, menu, entity, or world-generation
code.
