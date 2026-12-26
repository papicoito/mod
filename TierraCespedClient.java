package com.example;

import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSources;

public class TierraCespedClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Color del césped según el bioma
		BlockColorRegistry.register(List.of(BlockTintSources.grassBlock()),
				TierraCesped.GRASS_STAIRS, TierraCesped.GRASS_SLAB);
	}
}
