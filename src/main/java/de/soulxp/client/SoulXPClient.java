package de.soulxp.client;

import de.soulxp.network.SoulSyncPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public final class SoulXPClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(SoulSyncPayload.TYPE,
                (payload, context) -> SoulHud.setSouls(payload.souls()));

        SoulHud.register();
    }
}
