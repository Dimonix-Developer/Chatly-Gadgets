package dev.dimonix.chatlygadgets;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Simple configuration screen exposed through Mod Menu. */
public final class ChatlyConfigScreen extends Screen {
    private final Screen parent;

    public ChatlyConfigScreen(Screen parent) {
        super(Component.translatable("chatly_gadgets.config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 105;
        int top = this.height / 4;

        addRenderableWidget(Button.builder(worldGenerationLabel(), button -> {
            ChatlyConfig.setWorldGenerationEnabled(!ChatlyConfig.isWorldGenerationEnabled());
            button.setMessage(worldGenerationLabel());
        }).bounds(left, top, 210, 24).build());

        addRenderableWidget(Button.builder(gadgetsLabel(), button -> {
            ChatlyConfig.setGadgetsEnabled(!ChatlyConfig.areGadgetsEnabled());
            button.setMessage(gadgetsLabel());
        }).bounds(left, top + 32, 210, 24).build());

        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose())
                .bounds(left, top + 72, 210, 24).build());
    }

    private static Component worldGenerationLabel() {
        return Component.translatable("chatly_gadgets.config.world_generation")
                .append(": ")
                .append(state(ChatlyConfig.isWorldGenerationEnabled()));
    }

    private static Component gadgetsLabel() {
        return Component.translatable("chatly_gadgets.config.gadgets")
                .append(": ")
                .append(state(ChatlyConfig.areGadgetsEnabled()));
    }

    private static Component state(boolean enabled) {
        return Component.translatable(enabled ? "chatly_gadgets.config.enabled" : "chatly_gadgets.config.disabled");
    }

    @Override
    public void onClose() {
        // Return to the parent screen using the Minecraft 26.4 screen API.
        this.minecraft.setScreenAndShow(this.parent);
    }
}
