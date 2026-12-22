package dev.isxander.controlify.mixins.core;

import dev.isxander.controlify.utils.animation.impl.Animator;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Unique
    private void controlify$tickAnimator(DeltaTracker deltaTracker) {
        Animator.INSTANCE.tick(deltaTracker.getGameTimeDeltaTicks());
    }

    //? if >=26 {
    @Inject(method = "extract", at = @At("HEAD"))
    private void tickAnimator(DeltaTracker deltaTracker, boolean advanceGameTime, CallbackInfo ci) {
        controlify$tickAnimator(deltaTracker);
    }
    //?} else {
    /*@Inject(method = "render", at = @At("HEAD"))
    private void tickAnimator(DeltaTracker deltaTracker, boolean renderLevel, CallbackInfo ci) {
        controlify$tickAnimator(deltaTracker);
    }
    *///?}
}
