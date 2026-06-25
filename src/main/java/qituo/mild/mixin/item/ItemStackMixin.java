package qituo.mild.mixin.item;

import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @Inject(method = "isEdible()Z", at = @At("RETURN"), cancellable = true)
    private void allowEatingInPeaceful(CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue()) {
            ItemStack stack = (ItemStack) (Object) this;
            if (stack.getItem().getFoodProperties() != null) {
                cir.setReturnValue(true);
            }
        }
    }
}