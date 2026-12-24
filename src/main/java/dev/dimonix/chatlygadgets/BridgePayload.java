package dev.dimonix.chatlygadgets;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** Small versioned handshake shared with the Chatly Gadgets Paper plugin. */
public record BridgePayload(String message) implements CustomPacketPayload {
    public static final Type<BridgePayload> TYPE = new Type<>(
            Identifier.fromNamespaceAndPath("chatly_gadgets", "bridge"));
    public static final StreamCodec<RegistryFriendlyByteBuf, BridgePayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.STRING_UTF8, BridgePayload::message, BridgePayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
