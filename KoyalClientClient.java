package com.koyal.client.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;

public class KoyalClientClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementAfter(
            VanillaHudElements.HOTBAR,
            Identifier.of("koyal-client", "fps"),
            (context, tickCounter) -> {
                MinecraftClient mc = MinecraftClient.getInstance();
                context.drawTextWithShadow(mc.textRenderer, "FPS " + mc.getCurrentFps(), 6, 6, 0xFFFFFFFF);
            });
    }
}
