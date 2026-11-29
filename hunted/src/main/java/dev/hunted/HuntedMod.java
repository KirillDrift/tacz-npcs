package dev.hunted;

import dev.hunted.config.HuntedConfig;
import dev.hunted.integration.tacznpcs.TaczNpcsIntegration;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(HuntedMod.MOD_ID)
public final class HuntedMod {
    public static final String MOD_ID = "hunted";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public HuntedMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, HuntedConfig.SPEC);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            if (HuntedConfig.INTEGRATE_TACZ_NPCS.get() && TaczNpcsIntegration.isModLoaded()) {
                LOGGER.info("TACZ: NPCs detected; the optional integration adapter is available.");
            } else {
                LOGGER.info("TACZ: NPCs integration is inactive.");
            }
        });
    }
}
