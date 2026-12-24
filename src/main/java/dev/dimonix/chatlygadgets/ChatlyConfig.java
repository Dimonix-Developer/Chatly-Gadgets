package dev.dimonix.chatlygadgets;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Shared Chatly feature switches. Stored separately from world save data. */
public final class ChatlyConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("chatly-gadgets.properties");
    private static boolean worldGenerationEnabled = true;
    private static boolean gadgetsEnabled = true;

    private ChatlyConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(FILE)) {
            properties.load(input);
            worldGenerationEnabled = Boolean.parseBoolean(properties.getProperty("worldGeneration", "true"));
            gadgetsEnabled = Boolean.parseBoolean(properties.getProperty("gadgets", "true"));
        } catch (IOException exception) {
            ChatlyGadgets.LOGGER.error("Could not load Chatly settings", exception);
        }
    }

    public static void save() {
        Properties properties = new Properties();
        properties.setProperty("worldGeneration", Boolean.toString(worldGenerationEnabled));
        properties.setProperty("gadgets", Boolean.toString(gadgetsEnabled));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream output = Files.newOutputStream(FILE)) {
                properties.store(output, "Chatly Gadgets settings");
            }
        } catch (IOException exception) {
            ChatlyGadgets.LOGGER.error("Could not save Chatly settings", exception);
        }
    }

    public static boolean isWorldGenerationEnabled() {
        return worldGenerationEnabled;
    }

    public static boolean areGadgetsEnabled() {
        return gadgetsEnabled;
    }

    public static void setWorldGenerationEnabled(boolean enabled) {
        worldGenerationEnabled = enabled;
        save();
    }

    public static void setGadgetsEnabled(boolean enabled) {
        gadgetsEnabled = enabled;
        save();
    }
}
