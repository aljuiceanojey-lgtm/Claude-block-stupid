package com.example.cloudmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class CloudMod implements ModInitializer {
    private static final Identifier ID = Identifier.of("cloudmod", "cloud");

    public static final Block CLOUD = new CloudBlock(AbstractBlock.Settings.create()
            .registryKey(RegistryKey.of(RegistryKeys.BLOCK, ID))
            .mapColor(MapColor.WHITE)
            .strength(0.2f)
            .sounds(BlockSoundGroup.WOOL)
            .noCollision()
            .nonOpaque()
            .allowsSpawning((state, world, pos, type) -> false)
            .solidBlock((state, world, pos) -> false)
            .suffocates((state, world, pos) -> false)
            .blockVision((state, world, pos) -> false));

    @Override
    public void onInitialize() {
        Registry.register(Registries.BLOCK, ID, CLOUD);
        Registry.register(Registries.ITEM, ID, new BlockItem(CLOUD, new Item.Settings()
                .registryKey(RegistryKey.of(RegistryKeys.ITEM, ID))
                .useBlockPrefixedTranslationKey()));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS)
                .register(entries -> entries.add(CLOUD));
    }
}
