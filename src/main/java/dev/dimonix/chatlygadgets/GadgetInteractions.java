package dev.dimonix.chatlygadgets;

import net.fabricmc.fabric.api.event.player.BlockEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;

public final class GadgetInteractions {
    private GadgetInteractions() {}

    public static void register() {
        BlockEvents.USE_WITHOUT_ITEM.register((state, level, pos, player, hit) -> {
            if (!ChatlyConfig.areGadgetsEnabled()) return null;
            String messageKey;
            float pitch;

            if (state.is(GadgetRegistry.SMART_SPEAKER)) {
                messageKey = "chatly_gadgets.device.speaker";
                pitch = 1.15F;
            } else if (state.is(GadgetRegistry.SMARTPHONE)) {
                messageKey = "chatly_gadgets.device.phone";
                pitch = 1.35F;
            } else if (state.is(GadgetRegistry.TABLET)) {
                messageKey = "chatly_gadgets.device.tablet";
                pitch = 1.25F;
            } else if (state.is(GadgetRegistry.DESKTOP_PC) || state.is(GadgetRegistry.LAPTOP)) {
                messageKey = "chatly_gadgets.device.pc";
                pitch = 0.95F;
            } else if (state.is(GadgetRegistry.SMART_TV)) {
                messageKey = "chatly_gadgets.device.tv";
                pitch = 1.05F;
            } else if (state.is(GadgetRegistry.SECURITY_CAMERA)) {
                messageKey = "chatly_gadgets.device.camera";
                pitch = 1.45F;
            } else if (state.is(GadgetRegistry.SMART_LAMP)) {
                messageKey = "chatly_gadgets.device.lamp";
                pitch = 1.25F;
            } else {
                return null;
            }

            if (!level.isClientSide()) {
                player.displayClientMessage(Component.translatable(messageKey), true);
                level.playSound(null, pos, SoundEvents.NOTE_BLOCK_PLING.value(), SoundSource.BLOCKS, 0.65F, pitch);
            }

            return InteractionResult.SUCCESS;
        });
    }
}
