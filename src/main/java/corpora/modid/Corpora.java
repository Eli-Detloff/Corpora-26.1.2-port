package corpora.modid;

import corpora.modid.block.ModBlocks;
import corpora.modid.components.ModDataComponents;
import corpora.modid.creativemodetab.ModCreativeModeTabs;
import corpora.modid.entity.ModEntities;
import corpora.modid.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Corpora implements ModInitializer {
	public static final String MOD_ID = "corpora";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModDataComponents.registerModComponents();
		ModItems.registerModItems();
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModBlocks.registerModBlocks();
		ModEntities.registerModEntityTypes();
		ModEntities.registerAttributes();


	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
