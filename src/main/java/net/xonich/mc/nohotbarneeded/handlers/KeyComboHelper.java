package net.xonich.mc.nohotbarneeded.handlers;

import net.minecraft.client.settings.KeyBinding;

import org.lwjgl.input.Keyboard;

import cpw.mods.fml.common.Loader;

public final class KeyComboHelper {

    public static final int MODIFIER_NONE = 0;
    public static final int MODIFIER_CONTROL = 1;
    public static final int MODIFIER_SHIFT = 2;
    public static final int MODIFIER_ALT = 4;

    private static final boolean CONTROLLING_LOADED = Loader.isModLoaded("controlling");

    private KeyComboHelper() {}

    public static boolean isBoundKeyPressed(KeyBinding keyBinding, int keyID) {
        if (Keyboard.isRepeatEvent()) {
            return false;
        }
        final int keyCode = keyBinding.getKeyCode();
        if (keyCode == 0 || keyCode != keyID) {
            return false;
        }
        if (isModifierKey(keyCode)) {
            return true;
        }
        return getActiveModifierMask() == getBoundModifierMask(keyBinding);
    }

    private static int getBoundModifierMask(KeyBinding keyBinding) {
        if (!CONTROLLING_LOADED) {
            return MODIFIER_NONE;
        }
        return ControllingCompat.getBoundModifierMask(keyBinding);
    }

    private static int getActiveModifierMask() {
        int mask = MODIFIER_NONE;
        if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL) || Keyboard.isKeyDown(Keyboard.KEY_RCONTROL)) {
            mask |= MODIFIER_CONTROL;
        }
        if (Keyboard.isKeyDown(Keyboard.KEY_LSHIFT) || Keyboard.isKeyDown(Keyboard.KEY_RSHIFT)) {
            mask |= MODIFIER_SHIFT;
        }
        if (Keyboard.isKeyDown(Keyboard.KEY_LMENU) || Keyboard.isKeyDown(Keyboard.KEY_RMENU)) {
            mask |= MODIFIER_ALT;
        }
        return mask;
    }

    private static boolean isModifierKey(int keyCode) {
        return keyCode == Keyboard.KEY_LCONTROL || keyCode == Keyboard.KEY_RCONTROL
            || keyCode == Keyboard.KEY_LSHIFT
            || keyCode == Keyboard.KEY_RSHIFT
            || keyCode == Keyboard.KEY_LMENU
            || keyCode == Keyboard.KEY_RMENU;
    }
}
