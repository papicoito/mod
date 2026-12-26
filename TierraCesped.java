package com.example;

import java.util.function.Function;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class TierraCesped implements ModInitializer {
	public static final String ID = "tierracesped";

	public static final Block DIRT_STAIRS = register("dirt_stairs",
			p -> new StairBlock(Blocks.DIRT.defaultBlockState(), p), SoundType.GRAVEL);
	public static final Block DIRT_SLAB = register("dirt_slab", SlabBlock::new, SoundType.GRAVEL);
	public static final Block GRASS_STAIRS = register("grass_stairs",
			p -> new StairBlock(Blocks.DIRT.defaultBlockState(), p), SoundType.GRASS);
	public static final Block GRASS_SLAB = register("grass_slab", SlabBlock::new, SoundType.GRASS);

	private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory, SoundType sound) {
		Identifier id = Identifier.fromNamespaceAndPath(ID, name);
		ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
		Block block = factory.apply(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT).sound(sound).setId(blockKey));
		Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
		Registry.register(BuiltInRegistries.ITEM, itemKey,
				new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));
		return block;
	}

	@Override
	public void onInitialize() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(out -> {
			out.accept(DIRT_STAIRS);
			out.accept(DIRT_SLAB);
			out.accept(GRASS_STAIRS);
			out.accept(GRASS_SLAB);
		});
	}
}
