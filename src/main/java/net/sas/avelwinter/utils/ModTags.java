package net.sas.avelwinter.utils;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;

public class ModTags {
    public static class Blocks {

        public static final TagKey<Block> AVEL_FLOWERS =
                createTag("avel_flowers");

        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, new Identifier(AvelWinter.MOD_ID, name));
        }
    }
    public static class Items {

        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, new Identifier(AvelWinter.MOD_ID, name));
        }
    }
}
