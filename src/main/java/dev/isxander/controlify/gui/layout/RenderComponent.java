package dev.isxander.controlify.gui.layout;
//? if >=26 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else {
/*import net.minecraft.client.gui.GuiGraphics;
*///?}
import org.joml.Vector2ic;

public interface RenderComponent {
    //? if >=26 {
    void extractRenderState(GuiGraphicsExtractor graphics, int x, int y, float deltaTime);
    //?} else {
    /*void render(GuiGraphics graphics, int x, int y, float deltaTime);
    *///?}

    Vector2ic size();

    default boolean isVisible() {
        return true;
    }
}
