package com.syndicatemc.aloof.common.block;

import com.syndicatemc.aloof.core.AloofConfig;
import com.syndicatemc.aloof.core.registry.AloofBlocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class LoofahSpongeBlock extends AbstractSpongeBlock {
    public LoofahSpongeBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected int getMaxDepth() {
        return AloofConfig.COMMON.loofahAbsorptionRadius.get();
    }

    @Override
    protected int getMaxCount() {
        return AloofConfig.COMMON.loofahAbsorptionAmount.get();
    }

    @Override
    protected BlockState getSaturatedBlock() {
        return AloofBlocks.WET_LOOFAH_SPONGE.get().defaultBlockState();
    }
}
