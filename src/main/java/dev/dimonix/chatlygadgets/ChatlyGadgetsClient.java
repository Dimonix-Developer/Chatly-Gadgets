package dev.dimonix.chatlygadgets;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.world.InteractionResult;

public final class ChatlyGadgetsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
            if (player == null || !world.isClientSide()) return InteractionResult.PASS;
            var state = world.getBlockState(hit.getBlockPos());
            String device = null;
            if (state.is(GadgetRegistry.SMARTPHONE)) device = "Смартфон";
            else if (state.is(GadgetRegistry.DESKTOP_PC)) device = "Компьютер";
            else if (state.is(GadgetRegistry.SMART_TV)) device = "Телевизор";
            else if (state.is(GadgetRegistry.SMART_SPEAKER)) device = "Колонка";
            else if (state.is(GadgetRegistry.SECURITY_CAMERA)) device = "Камера";
            else if (state.is(GadgetRegistry.SMART_LAMP)) device = "Лампа";
            if (device == null || !ChatlyConfig.areGadgetsEnabled()) return InteractionResult.PASS;
            net.minecraft.client.Minecraft.getInstance().setScreen(new GadgetScreen(device));
            return InteractionResult.SUCCESS;
        });
    }
}
