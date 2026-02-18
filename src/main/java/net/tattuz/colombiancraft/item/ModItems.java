package net.tattuz.colombiancraft.item;


import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.util.UseAction;
import net.tattuz.colombiancraft.ColombianCraft;
import net.minecraft.item.Item;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;


public class ModItems {
    public static final Item AREPA = registerItem("arepa", new Item(new Item.Settings().food(ModFoodComponents.AREPA)));
    public static final Item COLOMBIANA = registerItem("colombiana",new DrinkItem(new Item.Settings().food(ModFoodComponents.COLOMBIANA).maxCount(1)
    ));

    public static final Item BUNUELO = registerItem("bunuelo", new Item(new Item.Settings().food(ModFoodComponents.BUNUELO)));
    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(ColombianCraft.MOD_ID, name), item);
    }

    public static void registerModItems() {
         ColombianCraft.LOGGER.info("Registering Mod Items for " + ColombianCraft.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.add(BUNUELO);
            entries.add(COLOMBIANA);
            entries.add(AREPA);
        });
}
}
