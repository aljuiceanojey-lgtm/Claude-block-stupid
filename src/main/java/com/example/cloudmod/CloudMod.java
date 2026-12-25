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
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class CloudMod implements ModInitializer {
    public static final Block CLOUD = new CloudBlock(AbstractBlock.Settings.create()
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
        Identifier id = Identifier.of("cloudmod", "cloud");
        Registry.register(Registries.BLOCK, id, CLOUD);
        Registry.register(Registries.ITEM, id, new BlockItem(CLOUD, new Item.Settings()));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS)
                .register(entries -> entries.add(CLOUD));
    }
}
