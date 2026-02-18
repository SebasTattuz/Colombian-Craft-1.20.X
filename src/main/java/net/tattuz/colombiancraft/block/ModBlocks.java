package net.tattuz.colombiancraft.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.tattuz.colombiancraft.ColombianCraft;

public class ModBlocks {
    public static final Block CANGRI_BLOCK = registerBlock("cangri_block",
            new Block(AbstractBlock.Settings.create().strength(4f)
                    .requiresTool().sounds(BlockSoundGroup.GLASS)));

    private static Block registerBlock(String name, Block block) {
        registeredBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(ColombianCraft.MOD_ID, name), block);
    }

    public static void registeredBlockItem(String name, Block block){
        Registry.register(Registries.ITEM, Identifier.of(ColombianCraft.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        ColombianCraft.LOGGER.info("Registering Mod Blocks for " + ColombianCraft.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(ModBlocks.CANGRI_BLOCK);




        });
    }
}
