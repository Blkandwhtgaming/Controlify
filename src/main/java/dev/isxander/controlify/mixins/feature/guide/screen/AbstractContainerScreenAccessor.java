package dev.isxander.controlify.mixins.feature.guide.screen;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
//? if >=26 {
import net.minecraft.client.gui.components.inventory.SlotWidget;
//?}
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {
    //? if >=26 {
    @Invoker("getHoveredSlot")
    SlotWidget invokeGetHoveredSlot();

    @Invoker("hasClickedOutside")
    boolean invokeHasClickedOutside(double mouseX, double mouseY);
    //?} elif >=1.21.9 {
    /*@Accessor
    Slot getHoveredSlot();

    @Invoker
    boolean invokeHasClickedOutside(double mouseX, double mouseY, int left, int top);

    @Accessor
    int getLeftPos();

    @Accessor
    int getTopPos();
    *///?} else {
    /*@Accessor
    Slot getHoveredSlot();

    @Invoker
    boolean invokeHasClickedOutside(double mouseX, double mouseY, int left, int top, int button);

    @Accessor
    int getLeftPos();

    @Accessor
    int getTopPos();
    *///?}
}
