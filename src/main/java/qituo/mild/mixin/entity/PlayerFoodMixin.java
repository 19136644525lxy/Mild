package qituo.mild.mixin.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Mixin(Player.class)
public abstract class PlayerFoodMixin {

    private static final List<MobEffect> BENEFICIAL_EFFECTS = new ArrayList<>();
    private static final Random RANDOM = new Random();

    static {
        BENEFICIAL_EFFECTS.add(MobEffects.REGENERATION);
        BENEFICIAL_EFFECTS.add(MobEffects.MOVEMENT_SPEED);
        BENEFICIAL_EFFECTS.add(MobEffects.DAMAGE_BOOST);
        BENEFICIAL_EFFECTS.add(MobEffects.JUMP);
        BENEFICIAL_EFFECTS.add(MobEffects.FIRE_RESISTANCE);
        BENEFICIAL_EFFECTS.add(MobEffects.WATER_BREATHING);
        BENEFICIAL_EFFECTS.add(MobEffects.INVISIBILITY);
        BENEFICIAL_EFFECTS.add(MobEffects.NIGHT_VISION);
        BENEFICIAL_EFFECTS.add(MobEffects.HEALTH_BOOST);
        BENEFICIAL_EFFECTS.add(MobEffects.ABSORPTION);
        BENEFICIAL_EFFECTS.add(MobEffects.DIG_SPEED);
        BENEFICIAL_EFFECTS.add(MobEffects.LUCK);
    }

    @Inject(method = "eat(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/item/ItemStack;", at = @At("RETURN"))
    private void addRandomEffect(Level level, ItemStack stack, CallbackInfoReturnable<ItemStack> cir) {
        Player player = (Player) (Object) this;
        if (!player.level().isClientSide && stack.isEdible()) {
            if (player.level() instanceof ServerLevel serverLevel) {
                if (serverLevel.getDifficulty() == Difficulty.PEACEFUL) {
                    applyRandomEffects(player);
                }
            }
        }
    }

    private static void applyRandomEffects(Player player) {
        int effectCount = RANDOM.nextInt(3) + 1;
        for (int i = 0; i < effectCount; i++) {
            MobEffect effect = BENEFICIAL_EFFECTS.get(RANDOM.nextInt(BENEFICIAL_EFFECTS.size()));
            int duration = (RANDOM.nextInt(300) + 60) * 20;
            int amplifier = RANDOM.nextInt(3);
            player.addEffect(new MobEffectInstance(effect, duration, amplifier));
        }
    }
}