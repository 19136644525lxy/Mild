package qituo.mild.mixin.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(net.minecraft.world.entity.SpawnPlacements.class)
public abstract class SpawnPlacementsMixin {

    @Inject(method = "checkSpawnRules(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/entity/EntitySpawnReason;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)Z", at = @At("RETURN"), cancellable = true)
    private static void allowMonsterSpawnInPeaceful(EntityType<?> type, net.minecraft.world.level.ServerLevelAccessor level, EntitySpawnReason spawnReason, net.minecraft.core.BlockPos pos, net.minecraft.util.RandomSource random, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue() && level instanceof ServerLevel serverLevel) {
            if (serverLevel.getDifficulty() == Difficulty.PEACEFUL) {
                cir.setReturnValue(true);
            }
        }
    }
}