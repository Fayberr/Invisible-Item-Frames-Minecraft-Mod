package net.fayber.invisibleitemframes.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import net.fayber.invisibleitemframes.InvisibleItemFramesConfig;
import net.minecraft.client.Minecraft;

// Client-only, real-time check of the configurable toggle keybind (default
// Left Alt, no extra modifiers). Only ever called from client-side branches,
// same pattern as the rest of the client package - a dedicated
// server never executes this class. Callers: SignInteractionHandler
// (client branch of onUseBlock) and ItemFrameInteractionHandler
// (client branch of onUseEntity) - both guard the call with
// level.isClientSide().
public final class InvisibleItemFramesClientKeybind {
    private InvisibleItemFramesClientKeybind() {}

    public static boolean isDown(InvisibleItemFramesConfig config) {
        if (config.keybindKeyCode <= 0) {
            return false;
        }
        Window window = Minecraft.getInstance().getWindow();
        if (!InputConstants.isKeyDown(config.keybindKeyCode)) {
            return false;
        }
        if (config.keybindAlt && !isAltDown(window)) {
            return false;
        }
        if (config.keybindControl && !isControlDown(window)) {
            return false;
        }
        if (config.keybindShift && !isShiftDown(window)) {
            return false;
        }
        return true;
    }

    private static boolean isAltDown(Window window) {
        return InputConstants.isKeyDown(InputConstants.KEY_LALT)
                || InputConstants.isKeyDown(InputConstants.KEY_RALT);
    }

    private static boolean isControlDown(Window window) {
        return InputConstants.isKeyDown(InputConstants.KEY_LCONTROL)
                || InputConstants.isKeyDown(InputConstants.KEY_RCONTROL);
    }

    private static boolean isShiftDown(Window window) {
        return InputConstants.isKeyDown(InputConstants.KEY_LSHIFT)
                || InputConstants.isKeyDown(InputConstants.KEY_RSHIFT);
    }
}
