package de.soulxp;

import de.soulxp.data.SoulData;
import de.soulxp.network.SoulNetworking;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ThreadLocalRandom;

public final class SoulXP implements ModInitializer {
    public static final String MOD_ID = "soulxp";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        SoulNetworking.register();

        ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.register((level, attacker, killed, damageSource) -> {
            if (!(attacker instanceof ServerPlayer player)) {
                return;
            }
            if (killed instanceof Player) {
                return;
            }

            int earned = ThreadLocalRandom.current().nextInt(1, 6);
            int total = SoulData.get(level.getServer()).add(player.getUUID(), earned);
            SoulNetworking.send(player, total);
            player.displayClientMessage(
                    Component.literal("+" + earned + " Seelen")
                            .withStyle(style -> style.withColor(0x55C8FF)),
                    true
            );
        });

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer player = handler.getPlayer();
            SoulNetworking.send(player, SoulData.get(server).get(player.getUUID()));
        });

        LOGGER.info("SoulXP wurde geladen.");
    }
}
