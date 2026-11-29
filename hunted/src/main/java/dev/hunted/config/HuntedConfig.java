package dev.hunted.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class HuntedConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue INTEGRATE_TACZ_NPCS;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("integration");
        INTEGRATE_TACZ_NPCS = builder
                .comment("Allow HUNTED's optional TACZ: NPCs integration adapter to activate when that mod is installed.")
                .define("taczNpcsEnabled", true);
        builder.pop();
        SPEC = builder.build();
    }

    private HuntedConfig() {
    }
}
