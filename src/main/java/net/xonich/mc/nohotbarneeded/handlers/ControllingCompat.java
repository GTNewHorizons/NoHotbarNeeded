package net.xonich.mc.nohotbarneeded.handlers;

import net.minecraft.client.settings.KeyBinding;

import com.blamejared.controlling.api.ComboModifier;
import com.blamejared.controlling.api.ControllingApi;

final class ControllingCompat {

    private ControllingCompat() {}

    static int getBoundModifierMask(KeyBinding keyBinding) {
        final ComboModifier modifier = ControllingApi.getComboModifier(keyBinding);
        return switch (modifier) {
            case CONTROL -> KeyComboHelper.MODIFIER_CONTROL;
            case SHIFT -> KeyComboHelper.MODIFIER_SHIFT;
            case ALT -> KeyComboHelper.MODIFIER_ALT;
            default -> KeyComboHelper.MODIFIER_NONE;
        };
    }
}
