package dev.isxander.controlify.utils;

//? if >=26 {
import net.minecraft.resources.Identifier;

public final class SelectionListBackgrounds {
    private SelectionListBackgrounds() {
    }

    public static Identifier menuListBackground() {
        return Identifier.withDefaultNamespace("textures/gui/menu_list_background.png");
    }

    public static Identifier inWorldMenuListBackground() {
        return Identifier.withDefaultNamespace("textures/gui/inworld_menu_list_background.png");
    }
}
//?}
