package net.sas.avelwinter.item;

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.PlaceableOnWaterItem;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.block.ModBlocks;
import net.sas.avelwinter.entity.ModEntities;
import net.sas.avelwinter.item.custom.ChaosEmeraldItem;

public class ModItems {
    //Тут добавлять другие прелметы...
    public static final Item CHAOSEMERALD = registerItem("chaosemerald",
            new ChaosEmeraldItem(new FabricItemSettings()));
    public static final Item COLD_CRYSTAL_SHARD = registerItem("cold_crystal_shard",
            new Item(new FabricItemSettings()));
    public static final Item CACTUS_LEATHER = registerItem("cactus_leather",
            new Item(new FabricItemSettings()));

    public static final Item BIG_LILY_PAD_ITEM = registerItem("big_lily_pad_item",
            new PlaceableOnWaterItem(ModBlocks.BIG_LILY_PAD, new Item.Settings()));
    public static final Item LITLE_LILY_PAD_ITEM = registerItem("litle_lily_pad_item",
            new PlaceableOnWaterItem(ModBlocks.LITLE_LILY_PAD, new Item.Settings()));
    public static final Item WATER_LOTUS_WHITE_ITEM = registerItem("water_lotus_white_item",
            new PlaceableOnWaterItem(ModBlocks.WATER_LOTUS_WHITE, new Item.Settings()));
    public static final Item WATER_LOTUS_RED_ITEM = registerItem("water_lotus_red_item",
            new PlaceableOnWaterItem(ModBlocks.WATER_LOTUS_RED, new Item.Settings()));

    public static final Item BLUE_FERRET_SPAWN_EGG = registerItem("blue_ferret_spawn_egg",
            new SpawnEggItem(ModEntities.BLUEFERRET,0x008bff, 0xb9dfff, new FabricItemSettings()));
    public static final Item BLUE_WOLF_SPAWN_EGG = registerItem("blue_wolf_spawn_egg",
            new SpawnEggItem(ModEntities.BLUEWOLF,0x8fbceb, 0x31c5f8, new FabricItemSettings()));
    public static final Item WALKING_CACTUS_SPAWN_EGG =registerItem("walking_cactus_spawn_egg",
            new SpawnEggItem(ModEntities.WALKING_CACTUS,0x006600,0x00CC33, new FabricItemSettings()));
    public static final Item CACTUS_DOG_SPAWN_EGG =registerItem("cactus_dog_spawn_egg",
            new SpawnEggItem(ModEntities.CACTUS_DOG,0x006633,0xFF3300, new FabricItemSettings()));
    public static final Item PIVO_DAVIDA_SPAWN_EGG =registerItem("pivo_davida_spawn_egg",
            new SpawnEggItem(ModEntities.PIVO_DAVIDA,0xb15f2d,0x251f13, new FabricItemSettings()));
    public static final Item DRAGON_DECORATION_SPAWN_EGG = registerItem("dragon_decoration_spawn_egg",
            new SpawnEggItem(ModEntities.DRAGONDECORATION, 0x000000, 0x202020, new FabricItemSettings()));

    private static void addItemsToIngredientItemGroup(FabricItemGroupEntries entries) {
        //Тут добавлять другие прелметы...
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(AvelWinter.MOD_ID, name), item);
    }

    public static void registerModItems() {
        AvelWinter.LOGGER.info("Registring Mod Items For" + AvelWinter.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::addItemsToIngredientItemGroup);
    }
}
