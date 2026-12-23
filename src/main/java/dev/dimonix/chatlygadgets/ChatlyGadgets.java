package dev.dimonix.chatlygadgets;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main entrypoint for Chatly Gadgets.
 * Gadget blocks and the CHT-1 bridge will be registered in subsequent commits.
 */
public final class ChatlyGadgets implements ModInitializer {
    public static final String MOD_ID = "chatly_gadgets";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Chatly Gadgets initialized. Gadget registrations are coming next.");
    }
}
