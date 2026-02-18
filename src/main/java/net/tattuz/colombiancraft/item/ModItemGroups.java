package net.tattuz.colombiancraft.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.tattuz.colombiancraft.ColombianCraft;
import net.tattuz.colombiancraft.block.ModBlocks;

public class ModItemGroups {
    public static final ItemGroup COLOMBIANCRAFT_ITEMS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(ColombianCraft.MOD_ID, "colombiancraft_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.AREPA))
                    .displayName(Text.translatable("itemgroup.colombiancraft_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.AREPA);
                        entries.add(ModItems.BUNUELO);
                        entries.add(ModItems.COLOMBIANA);

                    }).build());

    public static final ItemGroup COLOMBIANCRAFT_BLOCKS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(ColombianCraft.MOD_ID, "colombiancraft_blocks"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModBlocks.CANGRI_BLOCK))
                    .displayName(Text.translatable("itemgroup.colombiancraft_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.CANGRI_BLOCK);


                    }).build());

    public static void registerItemGroups() {
        ColombianCraft.LOGGER.info("Registering Item Groups for " + ColombianCraft.MOD_ID);
    }
}
