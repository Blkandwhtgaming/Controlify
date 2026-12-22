package dev.isxander.controlify.mixins.feature.rumble.waterland;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=26 {
@Mixin(Entity.class)
public abstract class PlayerMixin {
//?} else {
/*@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity {
*///?}
    @Shadow
    public abstract boolean isSpectator();

    //? if >=26 {
    protected PlayerMixin() {}
    //?} else {
    /*protected PlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }
    *///?}

    @Inject(method = "doWaterSplashEffect", at = @At("HEAD"))
    protected void splashRumble(CallbackInfo ci) {
    }
}
