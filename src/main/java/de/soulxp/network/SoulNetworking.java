package de.soulxp.network;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;

public final class SoulNetworking {
    private SoulNetworking() {
    }

    public static void register() {
        PayloadTypeRegistry.playS2C().register(
                SoulSyncPayload.TYPE,
                SoulSyncPayload.STREAM_CODEC
        );
    }

    public static void send(ServerPlayer player, int souls) {
        ServerPlayNetworking.send(player, new SoulSyncPayload(souls));
    }
}
