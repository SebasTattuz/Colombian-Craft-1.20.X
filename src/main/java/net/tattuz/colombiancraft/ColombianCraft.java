package net.tattuz.colombiancraft;

import net.fabricmc.api.ModInitializer;

import net.tattuz.colombiancraft.block.ModBlocks;
import net.tattuz.colombiancraft.item.ModItemGroups;
import net.tattuz.colombiancraft.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ColombianCraft implements ModInitializer {
	public static final String MOD_ID = "colombiancraft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}