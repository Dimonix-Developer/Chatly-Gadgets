package dev.dimonix.chatlygadgets;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionResult;

public final class ChatlyGadgetsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        try {
            // Right-click in the air while holding the registered smartphone.
            UseItemCallback.EVENT.register((player, world, hand) -> {
                if (!world.isClientSide() || player.isSpectator()
                        || !ChatlyConfig.areGadgetsEnabled()
                        || (!player.getItemInHand(hand).is(GadgetRegistry.SMARTPHONE.asItem())
                        && !player.getItemInHand(hand).is(GadgetRegistry.TABLET.asItem()))) {
                    return InteractionResult.PASS;
                }

                Minecraft.getInstance().setScreenAndShow(new GadgetScreen(
                        player.getItemInHand(hand).is(GadgetRegistry.TABLET.asItem()) ? "Планшет" : "Смартфон"
                ));
                return InteractionResult.SUCCESS;
            });

            // Right-clicking a block with the phone also opens it.
            UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
                if (player == null || !world.isClientSide() || player.isSpectator()
                        || !ChatlyConfig.areGadgetsEnabled()) {
                    return InteractionResult.PASS;
                }

                if (player.getItemInHand(hand).is(GadgetRegistry.SMARTPHONE.asItem())
                        || player.getItemInHand(hand).is(GadgetRegistry.TABLET.asItem())) {
                    Minecraft.getInstance().setScreenAndShow(new GadgetScreen(
                            player.getItemInHand(hand).is(GadgetRegistry.TABLET.asItem()) ? "Планшет" : "Смартфон"
                    ));
                    return InteractionResult.SUCCESS;
                }

                var state = world.getBlockState(hit.getBlockPos());
                String device = null;
                if (state.is(GadgetRegistry.SMARTPHONE)) device = "Смартфон";
                else if (state.is(GadgetRegistry.TABLET)) device = "Планшет";
                else if (state.is(GadgetRegistry.DESKTOP_PC)) device = "Компьютер";
                else if (state.is(GadgetRegistry.LAPTOP)) device = "Ноутбук";
                else if (state.is(GadgetRegistry.SMART_TV)) device = "Телевизор";
                else if (state.is(GadgetRegistry.SMART_SPEAKER)) device = "Колонка";
                else if (state.is(GadgetRegistry.SECURITY_CAMERA)) device = "Камера";
                else if (state.is(GadgetRegistry.SMART_LAMP)) device = "Лампа";

                if (device == null) return InteractionResult.PASS;
                Minecraft.getInstance().setScreenAndShow(new GadgetScreen(device));
                return InteractionResult.SUCCESS;
            });
        } catch (LinkageError | RuntimeException exception) {
            ChatlyGadgets.LOGGER.error(
                    "Client gadget controls could not be registered; Minecraft startup will continue.",
                    exception
            );
        }
    }
}
