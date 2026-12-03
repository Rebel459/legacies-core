package net.rebel459.legacies;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Screenshot;
import net.rebel459.unified.api.client.core.UnifiedClientEvents;
import net.rebel459.unified.api.client.core.UnifiedClientHelpers;
import net.rebel459.unified.api.event.EventTiming;
import org.lwjgl.glfw.GLFW;

public class LegaciesClient implements ClientModInitializer {

    public static final KeyMapping SCREENSHOT_KEY = new KeyMapping(
            "key.legacies.screenshot",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F2,
            KeyMapping.Category.MISC
    );

    @Override
    public void onInitializeClient() {
        UnifiedClientHelpers.KEY_MAPPINGS.register(SCREENSHOT_KEY);
        UnifiedClientEvents.Instance.onTick(EventTiming.POST, client -> {
            while (SCREENSHOT_KEY.consumeClick()) {
                Screenshot.grab(
                        client.gameDirectory,
                        client.getMainRenderTarget(),
                        message -> {
                            if (client.player != null) client.player.sendSystemMessage(message);
                        }
                );
            }
        });
    }
}