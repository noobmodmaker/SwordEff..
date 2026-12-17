package com.example.firesweep.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import org.lwjgl.glfw.GLFW;

public final class ClientEvents {
    private static KeyMapping cycleColor;

    private ClientEvents() {}

    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        cycleColor = new KeyMapping(
            "key.firesweep.cycle_color",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_K,
            "key.categories.firesweep"
        );
        event.register(cycleColor);
    }

    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || cycleColor == null) return;

        while (cycleColor.consumeClick()) {
            SweepPalette.Tint tint = SweepPalette.next();
            if (net.minecraft.client.Minecraft.getInstance().player != null) {
                net.minecraft.client.Minecraft.getInstance().player.displayClientMessage(
                    Component.literal("Sweep colour: " + tint.name()), true
                );
            }
        }
    }
}
