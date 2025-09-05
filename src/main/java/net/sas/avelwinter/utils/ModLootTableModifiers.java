package net.sas.avelwinter.utils;

import net.fabricmc.fabric.api.loot.v2.LootTableEvents;

public class ModLootTableModifiers {
    //Здесь добовляется айди дропа








    public static void modifyLootTables(){
        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
            //Здесь добовляется модификация дропа



        });

    }
}
