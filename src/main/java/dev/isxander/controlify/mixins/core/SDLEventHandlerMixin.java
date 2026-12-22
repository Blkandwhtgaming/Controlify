package dev.isxander.controlify.mixins.core;

import com.mojang.blaze3d.platform.SDLEventHandler;
import dev.isxander.controlify.Controlify;
import dev.isxander.controlify.InputMode;
import org.lwjgl.sdl.SDL_Event;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SDLEventHandler.class)
public class SDLEventHandlerMixin {
    @Inject(method = "handleKeyEvent", at = @At("HEAD"))
    private void controlify$onKeyboardInput(SDL_Event event, CallbackInfo ci) {
        Controlify controlify = Controlify.instance();
        if (controlify.currentInputMode() != InputMode.MIXED) {
            controlify.setInputMode(InputMode.KEYBOARD_MOUSE);
        }
    }

    @Inject(method = "handleMouseMotionEvent", at = @At("HEAD"))
    private void controlify$onMouseMotion(SDL_Event event, CallbackInfo ci) {
        controlify$onMouseInput();
    }

    @Inject(method = "handleMouseButtonEvent", at = @At("HEAD"))
    private void controlify$onMouseButton(SDL_Event event, CallbackInfo ci) {
        controlify$onMouseInput();
    }

    @Inject(method = "handleMouseWheelEvent", at = @At("HEAD"))
    private void controlify$onMouseWheel(SDL_Event event, CallbackInfo ci) {
        controlify$onMouseInput();
    }

    @Unique
    private void controlify$onMouseInput() {
        Controlify controlify = Controlify.instance();
        if (controlify.currentInputMode() == InputMode.MIXED) {
            controlify.showCursorTemporarily();
        } else {
            controlify.setInputMode(InputMode.KEYBOARD_MOUSE);
        }
    }
}
