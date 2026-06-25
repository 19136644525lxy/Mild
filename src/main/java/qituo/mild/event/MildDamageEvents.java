package qituo.mild.event;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.player.Player;

public class MildDamageEvents {

    public static void register() {
        // 屏蔽所有伤害
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (entity instanceof Player player) {
                if (player.level() instanceof ServerLevel serverLevel) {
                    if (serverLevel.getDifficulty() == Difficulty.PEACEFUL) {
                        return false;
                    }
                }
            }
            return true;
        });
    }
}