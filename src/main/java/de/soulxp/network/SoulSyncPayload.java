package de.soulxp.network;

import de.soulxp.SoulXP;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record SoulSyncPayload(int souls) implements CustomPacketPayload {
    public static final Type<SoulSyncPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(SoulXP.MOD_ID, "souls_sync"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SoulSyncPayload> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT,
                    SoulSyncPayload::souls,
                    SoulSyncPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
