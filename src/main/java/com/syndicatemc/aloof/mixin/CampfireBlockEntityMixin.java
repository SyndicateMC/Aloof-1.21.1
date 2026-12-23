package com.syndicatemc.aloof.mixin;

import com.syndicatemc.aloof.core.other.AloofUtils;
import com.syndicatemc.aloof.core.other.tags.AloofEntityTypeTags;
import com.syndicatemc.aloof.core.registry.AloofBlocks;
import com.syndicatemc.aloof.core.registry.AloofParticleTypes;
import com.teamabnormals.blueprint.common.network.particle.SpawnParticlesPayload;
import com.teamabnormals.blueprint.core.util.NetworkUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(CampfireBlockEntity.class)
public class CampfireBlockEntityMixin {
    @Inject(method = "cookTick", at = @At("HEAD"))
    private static void aloof$cookTick(Level level, BlockPos pos, BlockState state, CampfireBlockEntity blockEntity, CallbackInfo ci) {
        if (!level.getBlockState(pos.below()).is(AloofBlocks.SILPHIUM_BUNDLE)) return;

        if (level.getDayTime() % 20 == 0) for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, new AABB(pos).inflate(2.0D, 2.0D, 2.0))) {
            if (!entity.getType().is(AloofEntityTypeTags.HEALING_BLACKLIST) && level instanceof ServerLevel serverLevel) {
                entity.heal(0.5F);
                NetworkUtil.spawnParticle(serverLevel, AloofParticleTypes.SILPHIUM_HEART.get(), List.of(
                        new SpawnParticlesPayload.ParticleInstance(
                                entity.getX() + AloofUtils.getVariance(serverLevel.random, 0.1F),
                                entity.getY() + entity.getBbHeight() + 0.05F + AloofUtils.getVariance(serverLevel.random, 0.05F),
                                entity.getZ() + AloofUtils.getVariance(serverLevel.random, 0.1F),
                                0.0D, 0.0D, 0.0D
                        ))
                );
            }
        }
    }

    @Inject(method = "particleTick", at = @At("HEAD"))
    private static void aloof$particleTick(Level level, BlockPos pos, BlockState state, CampfireBlockEntity blockEntity, CallbackInfo ci) {
        if (!level.getBlockState(pos.below()).is(AloofBlocks.SILPHIUM_BUNDLE)) return;

        RandomSource random = level.random;
        double posX = pos.getX() + 0.5D + AloofUtils.getVariance(random, 0.5F);
        double posY = pos.getY() + 0.5D + random.nextDouble() * 0.5D;
        double posZ = pos.getZ() + 0.5D + AloofUtils.getVariance(random, 0.5F);

        if (random.nextFloat() < 0.05F) {
            level.addParticle(AloofParticleTypes.SILPHIUM_HEART.get(), posX , posY, posZ, 0D, 0D, 0D);
        }
    }
}
