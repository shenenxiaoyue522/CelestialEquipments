package com.xiaoyue.celestial_equipments.content.loot;

import com.xiaoyue.celestial_equipments.data.CEModConfig;
import com.xiaoyue.celestial_equipments.register.CELootModifier;
import dev.xkmc.l2serial.serialization.SerialClass;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

@SerialClass
public class EnabledCondition implements LootItemCondition, LootItemCondition.Builder {

    @SerialClass.SerialField
    public Item item;

    @Deprecated
    public EnabledCondition() {
    }

    public EnabledCondition(Item item) {
        this.item = item;
    }

    @Override
    public LootItemConditionType getType() {
        return CELootModifier.ENABLED.get();
    }

    @Override
    public boolean test(LootContext context) {
        return item == null || CEModConfig.enabled(item);
    }

    @Override
    public LootItemCondition build() {
        return this;
    }
}
