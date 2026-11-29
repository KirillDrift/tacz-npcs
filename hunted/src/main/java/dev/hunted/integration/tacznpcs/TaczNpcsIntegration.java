package dev.hunted.integration.tacznpcs;

import dev.hunted.config.HuntedConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

/** Optional, reflection-free boundary for recognizing TACZ: NPCs entities. */
public final class TaczNpcsIntegration {
    public static final String MOD_ID = "tacz_npc";
    private static final String BANDIT_PATH = "bandit";
    private static final String DUTY_PATH = "duty";

    private TaczNpcsIntegration() {
    }

    public static boolean isModLoaded() {
        return ModList.get().isLoaded(MOD_ID);
    }

    /**
     * Recognizes entity registry IDs from the inspected TACZ: NPCs source without linking to its classes.
     * This only identifies compatible entity types; it does not change their behavior.
     */
    public static boolean isSupportedNpc(Entity entity) {
        if (entity == null || !HuntedConfig.INTEGRATE_TACZ_NPCS.get() || !isModLoaded()) {
            return false;
        }

        ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType());
        return id != null
                && MOD_ID.equals(id.getNamespace())
                && (BANDIT_PATH.equals(id.getPath()) || DUTY_PATH.equals(id.getPath()));
    }
}
