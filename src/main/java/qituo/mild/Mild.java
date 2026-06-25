package qituo.mild;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Mild implements ModInitializer {
	public static final String MOD_ID = "mild";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Mild mod loaded - Creating a peaceful world!");
		LOGGER.info("Features:");
		LOGGER.info("  - Monsters won't attack players");
		LOGGER.info("  - Boss entities are neutral");
		LOGGER.info("  - Guardian mining fatigue disabled");
		LOGGER.info("  - Food gives random beneficial effects");
		LOGGER.info("  - Void protection enabled");
		LOGGER.info("  - Player damage protection in peaceful mode");
		
		qituo.mild.event.MildDamageEvents.register();
	}

	public static ResourceLocation id(String path) {
		return new ResourceLocation(MOD_ID, path);
	}
}