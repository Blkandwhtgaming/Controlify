package dev.isxander.controlify.mixins.feature.ui;

import net.minecraft.client.gui.components.AbstractSelectionList;
import net.minecraft.resources.Identifier;
//? if <26 {
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
//?}

//? if <26 {
@Mixin(AbstractSelectionList.class)
//?}
public interface AbstractSelectionListAccessor {
    //? if >=26 {
    static Identifier getMenuListBackground() {
        return Identifier.withDefaultNamespace("textures/gui/menu_list_background.png");
    }

    static Identifier getInWorldMenuListBackground() {
        return Identifier.withDefaultNamespace("textures/gui/inworld_menu_list_background.png");
    }
    //?} else {
    /*
    @Accessor("MENU_LIST_BACKGROUND")
    static Identifier getMenuListBackground() {
        throw new AssertionError();
    }

    @Accessor("INWORLD_MENU_LIST_BACKGROUND")
    static Identifier getInWorldMenuListBackground() {
        throw new AssertionError();
    }
    *///?}
}
