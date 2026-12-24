package dev.dimonix.chatlygadgets;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;\nimport net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public final class ChatlyGadgets implements ModInitializer {
    public static final String MOD_ID = "chatly_gadgets";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        // Keep configuration and registry initialization independent from optional
        // interaction hooks so a callback/API linkage problem cannot abort startup.
        ChatlyConfig.load();\n        PayloadTypeRegistry.playC2S().register(BridgePayload.TYPE, BridgePayload.CODEC);\n        PayloadTypeRegistry.playS2C().register(BridgePayload.TYPE, BridgePayload.CODEC);
        GadgetRegistry.register();

        try {
            GadgetInteractions.register();
        } catch (LinkageError | RuntimeException exception) {
            LOGGER.error("Gadget interaction hooks could not be registered; devices remain available.", exception);
        }

        LOGGER.info("Chatly Gadgets initialized.");
    }
}
