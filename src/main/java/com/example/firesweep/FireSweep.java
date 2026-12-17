package com.example.firesweep;

import com.example.firesweep.client.ClientEvents;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FireSweep.MOD_ID)
public class FireSweep {
    public static final String MOD_ID = "firesweep";

    public FireSweep() {
        var modBus = FMLJavaModLoadingContext.get().getModEventBus();
        modBus.addListener(ClientEvents::registerKeyMappings);
        MinecraftForge.EVENT_BUS.addListener(ClientEvents::onClientTick);
    }
}
