package qituo.mild.mixin.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class PlayerVoidProtectionMixin {

    @Inject(method = "tick()V", at = @At("TAIL"))
    private void checkVoidAndTeleport(CallbackInfo ci) {
        ServerPlayer player = (ServerPlayer) (Object) this;
        if (player.level() instanceof ServerLevel serverLevel) {
            if (serverLevel.getDifficulty() != Difficulty.PEACEFUL) {
                return;
            }

            if (player.getY() < -64.0) {
                Vec3 safePos = findSafePosition(player, serverLevel);
                if (safePos != null) {
                    player.teleportTo(safePos.x, safePos.y, safePos.z);
                    player.fallDistance = 0;
                }
            }
        }
    }

    private Vec3 findSafePosition(ServerPlayer player, ServerLevel level) {
        int maxSearchRadius = 200;
        int step = 10;

        for (int radius = 0; radius <= maxSearchRadius; radius += step) {
            for (int dx = -radius; dx <= radius; dx += step) {
                for (int dz = -radius; dz <= radius; dz += step) {
                    int playerX = (int) player.getX();
                    int playerZ = (int) player.getZ();
                    int checkX = playerX + dx;
                    int checkZ = playerZ + dz;

                    for (int y = level.getMaxBuildHeight() - 1; y > 60; y--) {
                        net.minecraft.core.BlockPos pos = new net.minecraft.core.BlockPos(checkX, y, checkZ);
                        net.minecraft.core.BlockPos groundPos = pos.below();

                        if (level.getBlockState(groundPos).isSolid() &&
                            level.getBlockState(pos).isAir() &&
                            level.getBlockState(pos.above()).isAir()) {
                            return new Vec3(pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5);
                        }
                    }
                }
            }
        }

        return new Vec3(0, 64, 0);
    }
}