package dev.skincosmetics;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.uku3lig.ukulib.config.ConfigManager;
import org.lwjgl.glfw.GLFW;

public class SkinCosmetics implements ClientModInitializer {
    public static final String ID = "skincosmetics";
    public static final ConfigManager<Config> CONFIG = ConfigManager.createDefault(Config.class, ID);

    @Override
    public void onInitializeClient() {
        Parts.load();

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof PlayerRenderer player) helper.register(new CosmeticLayer(player));
        });

        KeyMapping open = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.skincosmetics.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_O, "key.categories.skincosmetics"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (open.consumeClick()) client.setScreen(new CosmeticScreen(client.screen));
        });
    }
}
