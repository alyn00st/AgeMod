package com.agemod;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue REQUIRE_AXE_FOR_LOGS = BUILDER
            .comment("If true, logs (#minecraft:logs) only drop items when mined with an axe.")
            .define("requireAxeForLogs", true);

    public static final ModConfigSpec.DoubleValue DIRT_FLINT_DROP_CHANCE = BUILDER
            .comment("Chance (0.0 to 1.0) to drop flint when mining dirt blocks (#agemod:flint_dirt) without Silk Touch.")
            .defineInRange("dirtFlintDropChance", 0.35, 0.0, 1.0);

    public static final ModConfigSpec.DoubleValue LEAVES_STICK_DROP_CHANCE = BUILDER
            .comment("Chance (0.0 to 1.0) to drop a stick when breaking leaves (#minecraft:leaves) without Silk Touch or Shears.")
            .defineInRange("leavesStickDropChance", 0.40, 0.0, 1.0);

    static final ModConfigSpec SPEC = BUILDER.build();

    private Config() {
    }
}
