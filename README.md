# Yandex Rovers — Minecraft 1.21.1 / NeoForge

Java 21 mod project targeting NeoForge 21.1.x.

## Implemented so far
- Delivery rover entity with a saved nine-slot cargo container.
- Companion rover entity that can be claimed by right-clicking it.
- A claimed companion follows its owner using Minecraft's FollowOwnerGoal.
- Right-click the companion again as its owner to toggle between follow and stay.
- Both rover types have creative-mode spawn eggs.
- Shared client-side 3D rover model with a low rectangular chassis, top cover, six wheels and front sensor shapes.
- Rover renderers and entity attributes are registered on the correct mod event buses.
- English and Russian names for the new entities and spawn eggs.

## Companion controls
1. Take a Companion Rover Spawn Egg from the Tools & Utilities creative tab.
2. Spawn the rover and right-click it once to claim it.
3. Right-click it again to make it wait; right-click once more to resume following.

The companion has no attack or guard goals.

## Build
1. Install a Java 21 JDK.
2. Open this repository in IntelliJ IDEA as a Gradle project.
3. Run `gradle runClient` to launch a development client.
4. Run `gradle build`; the jar is placed in `build/libs`.

## Current limitations
This is still an early development build, not a finished playable release. The shared model currently uses a vanilla white-concrete texture as a temporary material; a dedicated Yandex-style texture (white body, yellow top, dark sensors and wheels), wheel rotation polish, and model preview/testing are still pending. The delivery rover's cargo screen, autonomous delivery AI, and player-controlled driving are also not implemented yet.

The project has not yet been compiled or tested in a Minecraft client, so API/build fixes may still be needed.
