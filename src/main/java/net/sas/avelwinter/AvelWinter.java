package net.sas.avelwinter;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.kyrptonaught.customportalapi.CustomPortalBlock;
import net.kyrptonaught.customportalapi.api.CustomPortalBuilder;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.block.ModBlocks;

import net.sas.avelwinter.entity.ModEntities;
import net.sas.avelwinter.entity.custom.BlueFerret.BlueFerretEntity;

import net.sas.avelwinter.entity.custom.BlueWolfEntity;
import net.sas.avelwinter.entity.custom.CactusDog.CactusDogEntity;
import net.sas.avelwinter.entity.custom.CactusDogPappyEntity;
import net.sas.avelwinter.entity.custom.PivoDavidaEntity;
import net.sas.avelwinter.entity.custom.WalkingCactus.WalkingCactusEntity;
import net.sas.avelwinter.event.PlayerBreakCactus;
import net.sas.avelwinter.item.ModItemGroups;
import net.sas.avelwinter.item.ModItems;
import net.sas.avelwinter.sound.ModSounds;

import net.sas.avelwinter.utils.ModLootTableModifiers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AvelWinter implements ModInitializer {
	public static final String MOD_ID = "avelwinter";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItemGroups.registerItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlock();
		ModSounds.registerSounds();
		ModLootTableModifiers.modifyLootTables();



		FabricDefaultAttributeRegistry.register(ModEntities.BLUEFERRET, BlueFerretEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.BLUEWOLF, BlueWolfEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.WALKING_CACTUS, WalkingCactusEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CACTUS_DOG, CactusDogEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CACTUS_PAPPY_DOG, CactusDogPappyEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.PIVO_DAVIDA, PivoDavidaEntity.setAttributes());

		PlayerBlockBreakEvents.AFTER.register(new PlayerBreakCactus());

		CustomPortalBuilder.beginPortal()
				.frameBlock(ModBlocks.REDMAPLE_LOG)
				.customPortalBlock((CustomPortalBlock) ModBlocks.MINE_PORTAL_BLOCK)
				.lightWithItem(ModItems.CHAOSEMERALD)
				.destDimID(new Identifier(AvelWinter.MOD_ID,"vanse_mine"))
				.tintColor(0,0,0)
				.registerPortal();
	}
}