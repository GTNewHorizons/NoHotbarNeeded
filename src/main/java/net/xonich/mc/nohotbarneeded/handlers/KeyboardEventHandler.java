package net.xonich.mc.nohotbarneeded.handlers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.xonich.mc.nohotbarneeded.NoHotbarNeeded;
import net.xonich.mc.nohotbarneeded.api.ActivatableFromInventoryServerSide;
import net.xonich.mc.nohotbarneeded.network.ActivateItemRequest;

import org.lwjgl.input.Keyboard;

import codechicken.nei.guihook.GuiContainerManager;
import codechicken.nei.guihook.IContainerInputHandler;
import cpw.mods.fml.client.registry.ClientRegistry;

public class KeyboardEventHandler implements IContainerInputHandler {

    public static final KeyboardEventHandler INSTANCE = new KeyboardEventHandler();

    public final KeyBinding keyBinding;

    public KeyboardEventHandler() {
        keyBinding = new KeyBinding("Activate item in inventory", Keyboard.KEY_G, "Miscellaneous");
        ClientRegistry.registerKeyBinding(keyBinding);
    }

    @Override
    public boolean keyTyped(GuiContainer gui, char keyChar, int keyCode) {
        return false;
    }

    @Override
    public void onKeyTyped(GuiContainer gui, char keyChar, int keyID) {

    }

    @Override
    public boolean lastKeyTyped(GuiContainer gui, char keyChar, int keyID) {
        final int keyCode = keyBinding.getKeyCode();
        if (keyCode != 0 && keyCode == keyID) {
            Slot slot = GuiContainerManager.getSlotMouseOver(gui);
            if (slot == null) return false;
            int slotIdx = getPlayerInventorySlotIndex(slot);
            if (slotIdx < 0) return false;

            EntityClientPlayerMP player = Minecraft.getMinecraft().thePlayer;
            if (slot.inventory == player.inventory) {
                ItemStack stack = slot.getStack();

                if (stack != null && stack.getItem() instanceof ActivatableFromInventoryServerSide) {
                    NoHotbarNeeded.NETWORK.sentActivateItemMessage(new ActivateItemRequest(slotIdx));
                    return true;
                }
            }

        }
        return false;
    }

    private static int getPlayerInventorySlotIndex(Slot slot) {
        int slotIdx = slot.getSlotIndex();
        if (slotIdx >= 36 && slotIdx <= 44) {
            return slotIdx - 36;
        }
        return slotIdx >= 0 && slotIdx <= 35 ? slotIdx : -1;
    }

    @Override
    public boolean mouseClicked(GuiContainer gui, int mousex, int mousey, int button) {
        return false;
    }

    @Override
    public void onMouseClicked(GuiContainer gui, int mousex, int mousey, int button) {

    }

    @Override
    public void onMouseUp(GuiContainer gui, int mousex, int mousey, int button) {

    }

    @Override
    public boolean mouseScrolled(GuiContainer gui, int mousex, int mousey, int scrolled) {
        return false;
    }

    @Override
    public void onMouseScrolled(GuiContainer gui, int mousex, int mousey, int scrolled) {

    }

    @Override
    public void onMouseDragged(GuiContainer gui, int mousex, int mousey, int button, long heldTime) {

    }
}
