package qituo.mild.mixin.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityEffectMixin {

    @Inject(method = "addEffect(Lnet/minecraft/world/effect/MobEffectInstance;)Z", at = @At("HEAD"), cancellable = true)
    private void blockNegativeEffectsInPeaceful(MobEffectInstance effect, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (entity instanceof Player player) {
            if (player.level() instanceof ServerLevel serverLevel) {
                if (serverLevel.getDifficulty() == Difficulty.PEACEFUL) {
                    MobEffect mobEffect = effect.getEffect();
                    if (isNegativeEffect(mobEffect)) {
                        cir.setReturnValue(false);
                    }
                }
            }
        }
    }

    private static boolean isNegativeEffect(MobEffect effect) {
        return effect == MobEffects.POISON ||
               effect == MobEffects.WITHER ||
               effect == MobEffects.HUNGER ||
               effect == MobEffects.MOVEMENT_SLOWDOWN ||
               effect == MobEffects.WEAKNESS ||
               effect == MobEffects.BLINDNESS ||
               effect == MobEffects.CONFUSION ||
               effect == MobEffects.GLOWING ||
               effect == MobEffects.LEVITATION ||
               effect == MobEffects.UNLUCK ||
               effect == MobEffects.DARKNESS;
    }
}