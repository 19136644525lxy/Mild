package qituo.mild.mixin.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerCanEatMixin {

    @Inject(method = "canEat(Z)Z", at = @At("RETURN"), cancellable = true)
    private void allowEatingInPeaceful(boolean ignoreHunger, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue()) {
            Player player = (Player) (Object) this;
            if (player.level() instanceof ServerLevel serverLevel) {
                if (serverLevel.getDifficulty() == Difficulty.PEACEFUL) {
                    cir.setReturnValue(true);
                }
            }
        }
    }
}