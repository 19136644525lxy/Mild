package qituo.mild.mixin.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class PlayerMiningFatigueMixin {

    @Inject(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
    private void preventMiningFatigue(MobEffectInstance effect, net.minecraft.world.entity.Entity source, CallbackInfoReturnable<Boolean> cir) {
        if (effect.getEffect() == MobEffects.DIG_SLOWDOWN) {
            LivingEntity entity = (LivingEntity) (Object) this;
            if (entity instanceof net.minecraft.world.entity.player.Player) {
                if (entity.level() instanceof ServerLevel serverLevel) {
                    if (serverLevel.getDifficulty() == Difficulty.PEACEFUL) {
                        cir.setReturnValue(false);
                    }
                }
            }
        }
    }
}