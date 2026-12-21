package de.soulxp.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Weltweit gespeicherte Seelenstände, getrennt nach Spieler-UUID.
 * Die Daten liegen in der Overworld-Datei data/soulxp_souls.dat.
 */
public final class SoulData extends SavedData {
    private static final Codec<Map<String, Integer>> SOUL_MAP_CODEC =
            Codec.unboundedMap(Codec.STRING, Codec.INT);

    public static final Codec<SoulData> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    SOUL_MAP_CODEC.optionalFieldOf("souls", Map.of())
                            .forGetter(data -> data.souls)
            ).apply(instance, SoulData::new)
    );

    public static final SavedDataType<SoulData> TYPE =
            new SavedDataType<>("soulxp_souls", SoulData::new, CODEC);

    private final Map<String, Integer> souls;

    public SoulData() {
        this(new HashMap<>());
    }

    private SoulData(Map<String, Integer> souls) {
        this.souls = new HashMap<>(souls);
    }

    public static SoulData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(TYPE);
    }

    public int get(UUID playerId) {
        return souls.getOrDefault(playerId.toString(), 0);
    }

    public int add(UUID playerId, int amount) {
        if (amount <= 0) {
            return get(playerId);
        }

        int updated = souls.merge(playerId.toString(), amount, Integer::sum);
        setDirty();
        return updated;
    }
}
