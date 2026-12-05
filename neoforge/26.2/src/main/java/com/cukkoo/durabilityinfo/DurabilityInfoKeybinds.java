package com.cukkoo.durabilityinfo;

import com.cukkoo.durabilityinfo.screen.ModConfigScreen;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

/**
 * Adds a rebindable key (default: Numpad 2) that opens the DurabilityInfo settings screen.
 * It shows up under Options > Controls > Key Binds in the Miscellaneous section.
 */
@EventBusSubscriber(modid = DurabilityInfo.MOD_ID, value = Dist.CLIENT)
final class DurabilityInfoKeybinds {
    static final KeyMapping OPEN_CONFIG = new KeyMapping(
            "key.durabilityinfo.open_config",
            GLFW.GLFW_KEY_KP_2,
            KeyMapping.Category.MISC);

    private DurabilityInfoKeybinds() {}

    @SubscribeEvent
    static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(OPEN_CONFIG);
    }

    @SubscribeEvent
    static void clientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        while (OPEN_CONFIG.consumeClick()) {
            // Key presses only register while playing (not inside another menu),
            // so closing the settings screen returns straight to the game.
            if (mc.player != null) mc.gui.setScreen(new ModConfigScreen(null));
        }
    }
}
