package com.infrastructuresickos.shippingcontainer;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(ShippingContainerMod.MOD_ID)
public class ShippingContainerMod {
    public static final String MOD_ID = "shippingcontainer";
    private static final Logger LOGGER = LogManager.getLogger();

    public ShippingContainerMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::setup);
    }

    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("Shipping Container Mod initialized");
    }
}
