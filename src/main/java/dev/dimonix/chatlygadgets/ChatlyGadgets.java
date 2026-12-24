package dev.dimonix.chatlygadgets;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ChatlyGadgets implements ModInitializer {
    public static final String MOD_ID = "chatly_gadgets";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ChatlyConfig.load();
        GadgetRegistry.register();
        GadgetInteractions.register();
        LOGGER.info("Chatly Gadgets initialized with interactive devices!");
    }
}
