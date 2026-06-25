package qituo.mild.mixin.entity;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityType.class)
public abstract class EntityTypeMixin {

    @Inject(method = "canSpawn(Lnet/minecraft/world/level/Level;)Z", at = @At("HEAD"), cancellable = true)
    private void allowMonsterSpawnInPeaceful(Level level, CallbackInfoReturnable<Boolean> cir) {
        if (level.getDifficulty() == Difficulty.PEACEFUL) {
            cir.setReturnValue(true);
        }
    }
}