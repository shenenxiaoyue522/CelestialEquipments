package com.xiaoyue.celestial_equipments.register;

import com.tterrag.registrate.util.entry.RegistryEntry;
import com.xiaoyue.celestial_core.content.loot.CCConditionSerializer;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.loot.EnabledCondition;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

public class CELootModifier {

    public static final RegistryEntry<LootItemConditionType> ENABLED = CelestialEquipments.REGISTRATE.simple(
            "enabled", Registries.LOOT_CONDITION_TYPE,
            () -> new LootItemConditionType(new CCConditionSerializer<>(EnabledCondition.class)));

    public static void register() {
    }
}
