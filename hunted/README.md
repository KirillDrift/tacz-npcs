# HUNTED: Adaptive Hunters — Foundation

HUNTED is a separate Forge mod Gradle subproject in this repository. The original TACZ: NPCs project remains the root project; its Java sources and `build.gradle` are not copied or replaced. HUNTED has its own `modId` (`hunted`), build configuration, config, metadata, source tree, and output JAR.

## Requirements

- JDK 17
- Minecraft 1.20.1
- Minecraft Forge 47.4.20
- Repository Gradle wrapper (Gradle 8.8)

HUNTED depends only on Forge. TACZ: NPCs is an optional runtime integration, not a compile-time dependency.

## Build

Run commands from the repository root:

```bash
./gradlew build
```

This builds the root TACZ: NPCs project. Gradle's root `build` task does not automatically build the HUNTED subproject.

```bash
./gradlew :hunted:build
```

This builds HUNTED only. Its JAR is written to `hunted/build/libs/`; the root mod JAR remains in `build/libs/`.

```bash
./gradlew build :hunted:build
```

This requests the root TACZ: NPCs build and the HUNTED build in one Gradle invocation.

## Optional TACZ: NPCs integration boundary

The adapter at `src/main/java/dev/hunted/integration/tacznpcs/TaczNpcsIntegration.java` checks `ModList` for the actual TACZ: NPCs mod ID (`tacz_npc`) and recognizes the `tacz_npc:bandit` and `tacz_npc:duty` entity registry IDs found in the source. It imports no TACZ: NPCs classes and adds no required dependency in `mods.toml`. If the mod is absent or `taczNpcsEnabled` is false, this adapter reports no active integration.

At this foundation stage the adapter only detects compatible entities; it does not alter NPC behavior or register duplicate entities. That avoids fragile linkage to implementation classes and leaves the original JAR untouched.

## Server data

`HuntedWorldData` is a minimal, versioned `SavedData` entry point scoped to each `ServerLevel`'s data storage. It currently persists only its schema version; no unimplemented AI or tactical data is represented as working functionality.

## Current scope

Implemented: independent Forge mod metadata/build, common config switch, safe optional mod/entity detection, and a per-dimension persistence boundary.

Not implemented: NPC AI changes, tactical memory, patrol/group logic, weapons, event-driven behavior, client rendering, or commands. No TACZ or TACZ: NPCs API is called by this foundation.
