package net.sas.avelwinter.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.sas.avelwinter.block.ModBlocks;
import net.sas.avelwinter.utils.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup arg) {
        getOrCreateTagBuilder(ModTags.Blocks.AVEL_FLOWERS)
                .add(ModBlocks.REDMAPLE_FLOWER);

        getOrCreateTagBuilder(BlockTags.FENCES)
                .add(ModBlocks.REDMAPLE_FENSE)
                .add(ModBlocks.WILDHAZEL_FENSE);
        getOrCreateTagBuilder(BlockTags.FENCE_GATES)
                .add(ModBlocks.REDMAPLE_FENSE_GATE)
                .add(ModBlocks.WILDHAZEL_FENSE_GATE);
    }
}
