package com.github.mechalopa.strangebiomez.registry;

import com.github.mechalopa.strangebiomez.StrangeBiomez;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

public class ModLootTables
{
	@Deprecated(forRemoval = true)
	public static final ResourceKey<LootTable> EXTRA_MONSTER_ROOM_ARCHAEOLOGY = createKey("archaeology/extra_monster_room");
	@Deprecated(forRemoval = true)
	public static final ResourceKey<LootTable> EXTRA_SIMPLE_DUNGEON = createKey("chests/extra_simple_dungeon");

	private static ResourceKey<LootTable> createKey(String name)
	{
		return ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, name));
	}
}