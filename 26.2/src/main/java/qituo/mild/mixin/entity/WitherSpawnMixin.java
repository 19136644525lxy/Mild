package qituo.mild.mixin.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WitherBoss.class)
public abstract class WitherSpawnMixin {

    @Inject(method = "checkDespawn()V", at = @At("HEAD"), cancellable = true)
    private void preventWitherDespawnInPeaceful(CallbackInfo ci) {
        WitherBoss wither = (WitherBoss) (Object) this;
        if (wither.level() instanceof ServerLevel serverLevel) {
            if (serverLevel.getDifficulty() == Difficulty.PEACEFUL) {
                ci.cancel();
            }
        }
    }
}