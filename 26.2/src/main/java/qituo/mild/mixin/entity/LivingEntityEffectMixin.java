package qituo.mild.mixin.entity;

import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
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
                    Holder<MobEffect> effectHolder = effect.getEffect();
                    if (isNegativeEffect(effectHolder)) {
                        cir.setReturnValue(false);
                    }
                }
            }
        }
    }

    @Unique
    private static boolean isNegativeEffect(Holder<MobEffect> effect) {
        return effect.is(MobEffects.POISON) ||
               effect.is(MobEffects.WITHER) ||
               effect.is(MobEffects.HUNGER) ||
               effect.is(MobEffects.SLOWNESS) ||
               effect.is(MobEffects.WEAKNESS) ||
               effect.is(MobEffects.BLINDNESS) ||
               effect.is(MobEffects.NAUSEA) ||
               effect.is(MobEffects.GLOWING) ||
               effect.is(MobEffects.LEVITATION) ||
               effect.is(MobEffects.UNLUCK) ||
               effect.is(MobEffects.DARKNESS) ||
               effect.is(MobEffects.MINING_FATIGUE);
    }
}