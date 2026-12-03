# I Hate Glitched Lines

Client-side Fabric mod for Minecraft Java 1.21.11.

## Goal

Fix the corrupted lines/rectangles that appear around the block targeted by the crosshair, while preserving the vanilla block-selection outline.

## Current implementation

The first fix targets misaligned vertex attributes in `VertexFormat.Builder.add`. It aligns each attribute offset to the byte size required by that attribute before the vertex format is finalized.

This approach is adapted from [Aligner by artDev](https://github.com/artdeell/Aligner), which reports fixing the same 1.21.11 line-rendering glitch on MojoLauncher with LTW. The original implementation is MIT-licensed; the required notice is included in `THIRD_PARTY_NOTICES.md`.

## Compatibility and testing

- Minecraft Java 1.21.11
- Fabric Loader 0.18.0+
- Java 21+
- Client-side only

**Important:** Aligner documents its fix specifically for MojoLauncher + LTW. This adaptation has not yet been verified on Zalith Launcher or other rendering backends. Test it there before treating the issue as fixed.

## Build

Run `gradle build` from the project root. The JAR will be in `build/libs/`.

## Compatibility principles

- Preserve the vanilla block-selection outline.
- Do not cancel all line or outline rendering.
- Keep the fix isolated and log corrected vertex formats for diagnosis.
- Test with and without Sodium and record the renderer/launcher used.
