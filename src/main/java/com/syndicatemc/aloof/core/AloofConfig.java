package com.syndicatemc.aloof.core;

import com.teamabnormals.blueprint.core.annotations.ConfigKey;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class AloofConfig {
    public static class Common {
        @ConfigKey("cobbled_stones")
        public final ModConfigSpec.ConfigValue<Integer> loofahAbsorptionRadius;
        public final ModConfigSpec.ConfigValue<Integer> loofahAbsorptionAmount;

        public final ModConfigSpec.ConfigValue<Double> salveHealAmount;

        public final ModConfigSpec.ConfigValue<Double> harvestChildChance;

        public Common(ModConfigSpec.Builder builder) {
            builder.push("loofah");
            this.loofahAbsorptionRadius = builder.comment("The maximum radius at which a Loofah Sponge can absorb water").define("Radius", 4);
            this.loofahAbsorptionAmount = builder.comment("The maximum blocks of water a Loofah Sponge can absorb").define("Amount", 32);
            builder.pop();
            builder.push("silphium");
            this.salveHealAmount = builder.comment("Functions as a multiplier for how much healing Healing Salves provide when used (both on self and on others)").defineInRange("Multiplier", 1.0D, 0.0D, Double.MAX_VALUE);
            builder.pop();
            builder.push("pitcher_plant");
            this.harvestChildChance = builder.comment("The chance of a Harvest Child replacing the drops of a grown Pitcher Plant crop").defineInRange("Chance", 0.01D, 0.0D, 1.0D);
        }
    }

    public static final ModConfigSpec COMMON_SPEC;
    public static final Common COMMON;

    static {
        final Pair<Common, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(Common::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }
}
