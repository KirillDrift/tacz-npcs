package dev.hunted.world;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

/** Versioned, per-dimension persistence boundary for future HUNTED server state. */
public final class HuntedWorldData extends SavedData {
    private static final String DATA_NAME = "hunted_world_data";
    private static final int CURRENT_SCHEMA_VERSION = 1;

    private HuntedWorldData() {
    }

    public static HuntedWorldData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(
                HuntedWorldData::load,
                HuntedWorldData::new,
                DATA_NAME
        );
    }

    private static HuntedWorldData load(CompoundTag tag) {
        tag.getInt("schema_version");
        return new HuntedWorldData();
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.putInt("schema_version", CURRENT_SCHEMA_VERSION);
        return tag;
    }
}
