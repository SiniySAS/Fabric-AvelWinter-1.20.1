package net.sas.avelwinter;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.kyrptonaught.customportalapi.CustomPortalBlock;
import net.kyrptonaught.customportalapi.api.CustomPortalBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.block.ModBlocks;

import net.sas.avelwinter.effect.ModEffects;
import net.sas.avelwinter.entity.ModEntities;
import net.sas.avelwinter.entity.custom.BlueFerret.BlueFerretEntity;

import net.sas.avelwinter.entity.custom.BlueWolfEntity;
import net.sas.avelwinter.entity.custom.CactusDog.CactusDogEntity;
import net.sas.avelwinter.entity.custom.CactusDogPappyEntity;
import net.sas.avelwinter.entity.custom.DragonDecorationEntity.DragonDecorationEntity;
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
		ModEffects.registerEffects();
		ModLootTableModifiers.modifyLootTables();



		FabricDefaultAttributeRegistry.register(ModEntities.BLUEFERRET, BlueFerretEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.BLUEWOLF, BlueWolfEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.WALKING_CACTUS, WalkingCactusEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CACTUS_DOG, CactusDogEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CACTUS_PAPPY_DOG, CactusDogPappyEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.PIVO_DAVIDA, PivoDavidaEntity.setAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.DRAGONDECORATION, DragonDecorationEntity.setAttributes());

		PlayerBlockBreakEvents.AFTER.register(new PlayerBreakCactus());

		//Портал в шахты Вансе
		CustomPortalBuilder.beginPortal()
				.frameBlock(ModBlocks.REDMAPLE_LOG)
				.customPortalBlock((CustomPortalBlock) ModBlocks.MINE_PORTAL_BLOCK)
				.lightWithItem(ModItems.CHAOSEMERALD)
				.destDimID(new Identifier(AvelWinter.MOD_ID,"vanse_mine"))
				.tintColor(0,0,0)
				.registerPortal();
		//Портал в шахты Рокхара
		CustomPortalBuilder.beginPortal()
				.frameBlock(ModBlocks.IVA_LOG)
				.customPortalBlock((CustomPortalBlock) ModBlocks.MINE_PORTAL_BLOCK)
				.lightWithItem(ModItems.CHAOSEMERALD)
				.destDimID(new Identifier(AvelWinter.MOD_ID,"rokhar_mine"))
				.tintColor(0,0,0)
				.registerPortal();
		//Портал в Хаотичную Зону
		CustomPortalBuilder.beginPortal()
				.flatPortal()
				.frameBlock(Blocks.BARRIER)
				.customPortalBlock((CustomPortalBlock) ModBlocks.CHAOTIC_ZONE_PORTAL_BLOCK)
				.lightWithItem(ModItems.CHAOSEMERALD)
				.destDimID(new Identifier(AvelWinter.MOD_ID,"chaotic_zone"))
				.tintColor(0,255,60)
				.registerPortal();

	}
}