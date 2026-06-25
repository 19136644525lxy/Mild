package qituo.mild.mixin.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class PlayerVoidProtectionMixin {

    @Inject(method = "checkBelowWorld()V", at = @At("HEAD"), cancellable = true)
    private void protectFromVoidInPeaceful(CallbackInfo ci) {
        Entity entity = (Entity) (Object) this;
        if (entity instanceof Player player) {
            if (player.level() instanceof ServerLevel serverLevel) {
                if (serverLevel.getDifficulty() == Difficulty.PEACEFUL) {
                    if (player.getY() < serverLevel.getMinY() - 64) {
                        teleportToSafeLocation(player, serverLevel);
                        ci.cancel();
                    }
                }
            }
        }
    }

    private static void teleportToSafeLocation(Player player, ServerLevel serverLevel) {
        BlockPos respawnPos = serverLevel.getRespawnData().pos();
        if (respawnPos != null && respawnPos.getY() > serverLevel.getMinY()) {
            player.teleportTo(respawnPos.getX() + 0.5, respawnPos.getY() + 1, respawnPos.getZ() + 0.5);
        } else {
            int safeY = serverLevel.getHeight() - 10;
            player.teleportTo(player.getX(), safeY, player.getZ());
        }
        player.setHealth(player.getMaxHealth());
    }
}