package com.agemod;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue REQUIRE_AXE_FOR_LOGS = BUILDER
            .comment("If true, logs (#minecraft:logs) only drop items when mined with an axe.")
            .define("requireAxeForLogs", true);

    static final ModConfigSpec SPEC = BUILDER.build();

    private Config() {
    }
}
