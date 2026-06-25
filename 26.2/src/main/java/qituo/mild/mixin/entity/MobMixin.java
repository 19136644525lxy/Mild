package qituo.mild.mixin.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mob.class)
public abstract class MobMixin {

    @Inject(method = "checkDespawn()V", at = @At("HEAD"), cancellable = true)
    private void preventDespawnInPeaceful(CallbackInfo ci) {
        Mob mob = (Mob) (Object) this;
        if (mob.level() instanceof ServerLevel serverLevel) {
            if (serverLevel.getDifficulty() == Difficulty.PEACEFUL) {
                if (!mob.getType().isAllowedInPeaceful()) {
                    ci.cancel();
                }
            }
        }
    }
}