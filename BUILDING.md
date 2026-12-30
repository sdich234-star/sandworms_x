# Building Sandworm Mod

This branch contains a reconstructed Gradle build for the decompiled Sandworm Mod 1.2.0 sources targeting Minecraft 1.21.1 / NeoForge 21.1.269.

## Required files

Keep these files in the repository root (they are already present on the decompile branch):

- `sandworm_mod-1.2.0.jar` — original mod; its non-class resources and metadata are reused unchanged.
- `aaa_particles-neoforge-1.21.1-2.2.3.jar`
- `architectury-13.0.12-neoforge.jar`
- `geckolib-neoforge-1.21.1-4.9.6.jar`
- `lodestone-1.21.1-1.8.2.jar`

Java sources are compiled from `decompiled/sandworm_mod`.

## Build

Use Java 21 and Gradle 8.10.2:

```bash
gradle clean build
```

The output JAR is written to `build/libs/`.

GitHub Actions runs the same build on pushes to this branch and on manual workflow dispatch.

## Important

The Java files were reconstructed from bytecode by CFR. A successful Gradle setup does not guarantee every decompiled source file is valid Java source. Any compiler errors must be fixed carefully and checked against the original bytecode. The original JAR is retained as the source of truth for all untouched resources.
