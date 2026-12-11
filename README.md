# Yandex Rovers — Minecraft 1.21.1 / NeoForge

Java 21 mod starter project.

## Included in this first scaffold
- `delivery_rover` entity registration and spawn egg
- nine-slot cargo container data stored in entity NBT
- package item
- charging station block
- basic interaction toggle and periodic rover sound

## Build
1. Install a Java 21 JDK.
2. Open this repository in IntelliJ IDEA as a Gradle project.
3. Run `gradle genIntellijRuns` if your IDE needs generated run configurations.
4. Run `gradle runClient`.
5. Build with `gradle build`; the jar is in `build/libs`.

## Important development notes
This is the initial scaffold, not a finished playable release. The next milestone is to add:
- a proper `MenuProvider` + `AbstractContainerMenu` + screen for the 9-slot cargo UI
- a `PathfinderMob` navigation implementation and delivery target block/waypoint system
- a controllable riding implementation with synchronized steering
- client renderer, model, textures, animation states and custom sound assets
- charging station interaction and autonomous package delivery AI

The first pass intentionally keeps the rover as a registered mob entity. Rendering requires client-side model/renderer registration and assets, which are not yet included.

## Planned features
- creative-mode spawn items
- a companion rover that follows its owner
- delivery rover with cargo storage
- no guard or combat behavior
- rover dimensions targeted at roughly 1.5 blocks long, 1 block wide and 1 block tall
