package com.xiaoyue.celestial_equipments.data;

import com.tterrag.registrate.providers.loot.RegistrateLootTableProvider;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.loot.EnabledCondition;
import com.xiaoyue.celestial_equipments.register.CEItems;
import dev.xkmc.l2library.util.data.LootTableTemplate;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

public enum CELootTableGen {
    ABANDONED_MINESHAFT(BuiltInLootTables.ABANDONED_MINESHAFT, 7, CEItems.TALOS_BRACER),
    SIMPLE_DUNGEON(BuiltInLootTables.SIMPLE_DUNGEON, 9, CEItems.AMETHYST_GAUNTLETS),
    JUNGLE_TEMPLE(BuiltInLootTables.JUNGLE_TEMPLE, 12, CEItems.GALE_GRIP),
    WOODLAND_MANSION(BuiltInLootTables.WOODLAND_MANSION, 6, CEItems.BLADEBITER_GAUNTLETS),
    NETHER_BRIDGE(BuiltInLootTables.NETHER_BRIDGE, 5, CEItems.WRATH_HAND),
    BASTION_TREASURE(BuiltInLootTables.BASTION_TREASURE, 4, CEItems.AVARICE_GRIP),
    ANCIENT_CITY(BuiltInLootTables.ANCIENT_CITY, 10, CEItems.AFFLICTION_REBORN, CEItems.CURSED_VISAGE, CEItems.SOUL_BELT),
    END_CITY_TREASURE(BuiltInLootTables.END_CITY_TREASURE, 7, CEItems.LIGHT_OF_DAWN, CEItems.SOVEREIGN_CROWN);

    public final List<Supplier<? extends Item>> item;
    public final ResourceLocation target;
    public final int odds;

    @SafeVarargs
    CELootTableGen(ResourceLocation target, int odds, Supplier<? extends Item>... item) {
        this.item = List.of(item);
        this.target = target;
        this.odds = odds - item.length;
    }

    public static void onLootGen(RegistrateLootTableProvider pvd) {
        pvd.addLootAction(LootContextParamSets.EMPTY, cons -> {
            for (var e : values()) {
                LootPool.Builder pool = LootPool.lootPool();
                for (var item : e.item) {
                    var entry = LootTableTemplate.getItem(item.get(), 1).setWeight(1);
                    entry.when(new EnabledCondition(item.get()));
                    pool.add(entry);
                }
                pool.add(LootTableTemplate.getItem(Items.AIR, 0).setWeight(e.odds));
                cons.accept(e.id(), LootTable.lootTable().withPool(pool));
            }
        });
    }

    public ResourceLocation id() {
        return CelestialEquipments.loc("chests/" + name().toLowerCase(Locale.ROOT));
    }
}
