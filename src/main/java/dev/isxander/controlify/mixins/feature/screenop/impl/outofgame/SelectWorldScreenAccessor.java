package dev.isxander.controlify.mixins.feature.screenop.impl.outofgame;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldSelectionList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(SelectWorldScreen.class)
public interface SelectWorldScreenAccessor {
    //? if >=26 {
    @Accessor("playWorldButton")
    //?} else {
    @Accessor
    //?}
    Button getSelectButton();

    @Accessor
    WorldSelectionList getList();
}
