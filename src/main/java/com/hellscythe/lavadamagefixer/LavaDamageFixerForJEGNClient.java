package com.hellscythe.lavadamagefixer;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(value = LavaDamageFixerForJEGN.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = LavaDamageFixerForJEGN.MODID, value = Dist.CLIENT)
public class LavaDamageFixerForJEGNClient {

    public LavaDamageFixerForJEGNClient(ModContainer container) {
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
    }
}