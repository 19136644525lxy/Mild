package qituo.mild.mixin.item;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @Unique
    private static final List<Holder<MobEffect>> BENEFICIAL_EFFECTS = new ArrayList<>();
    @Unique
    private static final Random RANDOM = new Random();

    static {
        BENEFICIAL_EFFECTS.add(MobEffects.REGENERATION);
        BENEFICIAL_EFFECTS.add(MobEffects.SPEED);
        BENEFICIAL_EFFECTS.add(MobEffects.STRENGTH);
        BENEFICIAL_EFFECTS.add(MobEffects.JUMP_BOOST);
        BENEFICIAL_EFFECTS.add(MobEffects.FIRE_RESISTANCE);
        BENEFICIAL_EFFECTS.add(MobEffects.WATER_BREATHING);
        BENEFICIAL_EFFECTS.add(MobEffects.INVISIBILITY);
        BENEFICIAL_EFFECTS.add(MobEffects.NIGHT_VISION);
        BENEFICIAL_EFFECTS.add(MobEffects.HEALTH_BOOST);
        BENEFICIAL_EFFECTS.add(MobEffects.ABSORPTION);
        BENEFICIAL_EFFECTS.add(MobEffects.HASTE);
        BENEFICIAL_EFFECTS.add(MobEffects.LUCK);
    }

    @Inject(method = "finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;", at = @At("RETURN"))
    private void addRandomEffectOnEat(Level level, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
        if (user instanceof Player player) {
            if (player.level() instanceof ServerLevel serverLevel) {
                if (serverLevel.getDifficulty() == Difficulty.PEACEFUL) {
                    ItemStack stack = (ItemStack) (Object) this;
                    FoodProperties food = stack.get(DataComponents.FOOD);
                    if (food != null) {
                        applyRandomEffects(player);
                    }
                }
            }
        }
    }

    @Unique
    private static void applyRandomEffects(Player player) {
        int effectCount = RANDOM.nextInt(3) + 1;
        for (int i = 0; i < effectCount; i++) {
            Holder<MobEffect> effect = BENEFICIAL_EFFECTS.get(RANDOM.nextInt(BENEFICIAL_EFFECTS.size()));
            int duration = (RANDOM.nextInt(300) + 60) * 20;
            int amplifier = RANDOM.nextInt(3);
            player.addEffect(new MobEffectInstance(effect, duration, amplifier));
        }
    }
}