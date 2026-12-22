package dev.isxander.controlify.mixins.feature.reacharound;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.isxander.controlify.reacharound.ReachAroundHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

//? if >=26 {
@Mixin(Minecraft.class)
//?} else {
/*@Mixin(GameRenderer.class)
*///?}
public abstract class GameRendererMixin {
    //? if >=26 {
    @Shadow
    public abstract Entity getCameraEntity();
    //?} else {
    /*@Shadow @Final
    private Minecraft minecraft;
    *///?}

    //? if >=26 {
    @ModifyExpressionValue(
            method = "pick(F)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/player/LocalPlayer;raycastHitResult(FLnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/HitResult;"
            )
    )
    //?} else if >=1.21.11 {
    @ModifyExpressionValue(
            method = "pick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/player/LocalPlayer;raycastHitResult(FLnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/HitResult;"
            )
    )
    //?} else {
    /*@ModifyExpressionValue(
            method = "pick(Lnet/minecraft/world/entity/Entity;DDF)Lnet/minecraft/world/phys/HitResult;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;pick(DFZ)Lnet/minecraft/world/phys/HitResult;"
            )
    )
    *///?}
    private HitResult modifyPick(HitResult hitResult) {
        //? if >=26 {
        return ReachAroundHandler.getReachAroundHitResult(getCameraEntity(), hitResult);
        //?} else {
        /*return ReachAroundHandler.getReachAroundHitResult(minecraft.getCameraEntity(), hitResult);
        *///?}
    }
}
