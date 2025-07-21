package com.github.mechalopa.strangebiomez.registry;

import com.github.mechalopa.strangebiomez.StrangeBiomez;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import net.neoforged.neoforge.registries.datamaps.builtin.MonsterRoomMob;

public class ModDataMaps
{
	@Deprecated(forRemoval = true)
	public static final DataMapType<EntityType<?>, MonsterRoomMob> EXTRA_MONSTER_ROOM_MOBS = DataMapType.builder(ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, "extra_monster_room_mobs"), Registries.ENTITY_TYPE, MonsterRoomMob.CODEC).synced(MonsterRoomMob.WEIGHT_CODEC, false).build();
}