package com.hellscythe.lavadamagefixer;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@Mod(LavaDamageFixerForJEGN.MODID)
public class LavaDamageFixerForJEGN {
    public static final String MODID = "lavadamagefixerforjegn";

    public LavaDamageFixerForJEGN(IEventBus modEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onPlayerDamage(LivingDamageEvent.Pre event) {
        if (event.getEntity() instanceof Player player) {
            DamageSource source = event.getSource();

            if (source.is(DamageTypes.LAVA)
                    || source.is(DamageTypes.IN_FIRE)
                    || source.is(DamageTypes.ON_FIRE)
                    || source.is(DamageTypes.FALL)
                    || source.is(DamageTypes.DROWN)) {

                player.invulnerableTime = 20;
                player.hurtDuration = 10;
            }
        }
    }
}