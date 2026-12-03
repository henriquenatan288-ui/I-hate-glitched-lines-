package dev.nox.ihgl.mixin;

import dev.nox.ihgl.IHGLConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Avoids generating ground-shadow geometry for distant living entities.
 * The entity model, hitbox, AI, and player shadows are left unchanged.
 */
@Mixin(EntityRenderer.class)
public abstract class DistantLivingEntityShadowMixin {
    @Inject(
            method = "updateShadow(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/world/World;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void ihgl$skipDistantLivingEntityShadow(
            EntityRenderState renderState,
            MinecraftClient client,
            World world,
            CallbackInfo ci
    ) {
        if (IHGLConfig.shouldSkipDistantLivingEntityShadow(renderState)) {
            renderState.shadowPieces.clear();
            ci.cancel();
        }
    }
}
