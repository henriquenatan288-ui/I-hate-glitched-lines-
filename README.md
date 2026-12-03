# I Hate Glitched Lines

Client-side Fabric mod for Minecraft Java 1.21.11.

## Features

### Rendering bug fix

Fixes the corrupted lines/rectangles that can appear around the block targeted by the crosshair, while preserving the vanilla block-selection outline.

The fix aligns vertex attribute offsets to the byte size required by each attribute before the vertex format is finalized. This is adapted from [Aligner by artDev](https://github.com/artdeell/Aligner). The original implementation is MIT-licensed; the required notice is included in `THIRD_PARTY_NOTICES.md`.

### Performance: distant living-entity shadows

IHGL can skip generating ground-shadow geometry for non-player living entities beyond a configurable distance. The entity itself is still rendered normally; this does not change AI, movement, hitboxes, or entity visibility. Player shadows are preserved.

The default limit is 32 blocks. This can reduce shadow-generation work in scenes with many distant mobs, but the gain depends on the scene and hardware. It is not a guaranteed FPS increase.

Settings are created at `config/ihgl.properties` on first launch:

```properties
reduce_distant_living_entity_shadows=true
max_entity_shadow_distance=32
```

- Set `reduce_distant_living_entity_shadows=false` to turn the optimization off.
- Set `max_entity_shadow_distance` to a value from 1 to 256 blocks to change the limit.
- Changes are read when Minecraft starts; restart the game after editing the file.

## Compatibility and testing

- Minecraft Java 1.21.11
- Fabric Loader 0.18.0+
- Java 21+
- Client-side only

The shadow optimization hooks into vanilla's entity-shadow update method. It is designed not to replace terrain rendering or entity culling, but compatibility with every renderer mod still needs in-game testing. In particular, test the complete mod list with Sodium, ImmediatelyFast, Entity Culling, Better Block Entities, and ScalableLux enabled.

## Build

Run `gradle build` from the project root. The JAR will be in `build/libs/`.

## Compatibility principles

- Preserve the vanilla block-selection outline.
- Do not cancel all line or outline rendering.
- Keep the vertex-format alignment fix isolated.
- Avoid duplicating terrain rendering and entity-culling systems already handled by other optimization mods.
- Measure frame times in the same world and settings before claiming performance gains.
