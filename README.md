# Nametag Distance (Fabric, MC 1.21.11)

Appends `[<n>m]` to player nametags that the vanilla client already renders.
Bounded by vanilla visibility: if vanilla hides the tag (sneaking, out of range,
team rules), no distance shows either. Players only; whole blocks.

## Build

This cannot be compiled offline — Gradle must fetch Minecraft, Yarn mappings,
Fabric Loader, and Loom, then remap the output. You need internet at build time.

### Option A: GitHub Actions (no local setup)
Push to a GitHub repo. `.github/workflows/build.yml` builds it and uploads the
jar under the workflow run's Artifacts.

### Option B: local
    gradle wrapper        # once
    ./gradlew build       # -> build/libs/nametag-distance-1.0.0.jar
    ./gradlew runClient   # dev test

## Before first build
Confirm these two in `gradle.properties` against https://fabricmc.net/develop/ :
  - loader_version
  - loom_version
The MC version (1.21.11) and yarn (1.21.11+build.4) are verified.

## Install
Drop the jar in `.minecraft/mods/` alongside Fabric Loader 0.16+. Client-side only.
