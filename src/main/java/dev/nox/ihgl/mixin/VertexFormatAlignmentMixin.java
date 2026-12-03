package dev.nox.ihgl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import it.unimi.dsi.fastutil.ints.IntList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * Adapted from Aligner by Maksim Belov (artDev):
 * https://github.com/artdeell/Aligner
 *
 * Original implementation is licensed under the MIT License.
 * See THIRD_PARTY_NOTICES.md for the required notice.
 */
@Mixin(VertexFormat.Builder.class)
@SuppressWarnings("unused")
public abstract class VertexFormatAlignmentMixin {
    @Shadow
    private int offset;

    @Inject(method = "add", at = @At("HEAD"))
    private void ihgl$stashVertexMetadata(
            String attributeName,
            VertexFormatElement element,
            CallbackInfoReturnable<VertexFormat.Builder> cir,
            @Share("ihgl$element") LocalRef<VertexFormatElement> elementRef,
            @Share("ihgl$name") LocalRef<String> nameRef
    ) {
        elementRef.set(element);
        nameRef.set(attributeName);
    }

    @WrapOperation(
            method = "add",
            at = @At(
                    value = "INVOKE",
                    target = "Lit/unimi/dsi/fastutil/ints/IntList;add(I)Z"
            )
    )
    private boolean ihgl$alignVertexAttributeOffset(
            IntList offsets,
            int requestedOffset,
            Operation<Boolean> original,
            @Share("ihgl$element") LocalRef<VertexFormatElement> elementRef,
            @Share("ihgl$name") LocalRef<String> nameRef
    ) {
        VertexFormatElement element = elementRef.get();
        int requiredAlignment = element.type().size();
        int misalignment = requestedOffset % requiredAlignment;

        if (misalignment != 0) {
            int alignedOffset = requestedOffset + requiredAlignment - misalignment;

            // Keep the builder's running offset consistent with the corrected entry.
            this.offset = alignedOffset;

            // Keep this diagnostic: it helps identify formats that need correction.
            dev.nox.ihgl.IHGLClient.LOGGER.warn(
                    "Aligned vertex attribute '{}' to {}-byte boundary (offset {}).",
                    nameRef.get(),
                    requiredAlignment,
                    alignedOffset
            );

            requestedOffset = alignedOffset;
        }

        return original.call(offsets, requestedOffset);
    }
}
