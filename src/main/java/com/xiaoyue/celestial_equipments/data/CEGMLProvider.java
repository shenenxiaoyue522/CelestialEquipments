package com.xiaoyue.celestial_equipments.data;

import com.xiaoyue.celestial_core.content.loot.*;
import com.xiaoyue.celestial_equipments.content.items.ArtifactDesign;
import com.xiaoyue.celestial_equipments.register.CEItems;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import dev.xkmc.l2library.util.data.LootTableTemplate;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;

import java.util.Locale;
import java.util.function.BiConsumer;

import static com.xiaoyue.celestial_equipments.CelestialEquipments.CONFIG;
import static com.xiaoyue.celestial_equipments.CelestialEquipments.MODID;

public class CEGMLProvider extends GlobalLootModifierProvider {
    public CEGMLProvider(PackOutput output) {
        super(output, MODID);
    }

    public static void addInfo(BiConsumer<ItemStack, Component> cons) {
        for (var e : CELootTableGen.values()) {
            Component desc = Component.translatable("jei.find",
                    Component.translatable("jei.loot." + e.name().toLowerCase(Locale.ROOT)));
            for (var item : e.item) {
                cons.accept(item.get().getDefaultInstance(), desc);
            }
        }
        cons.accept(CEItems.IRIDESCENT_BADGE.asStack(), Component.translatable("jei.find",
                Component.translatable("jei.loot.iridescent_badge")));
        cons.accept(CEItems.ARTIFACT_DESIGN.asStack(), ArtifactDesign.tooltip.withGray(
                TooltipEntry.per(ArtifactDesign.artifactDesignChanceConfig.get()),
                TooltipEntry.num(ArtifactDesign.artifactDesignMinHealthConfig.get())));
    }

    @Override
    protected void start() {
        add("drops/artifact_design", new AddItemModifier(CEItems.ARTIFACT_DESIGN.get(),
                DoubleConfigValue.of(CONFIG.configPath.path(), ArtifactDesign.artifactDesignChanceConfig.entry),
                new EntityHealthCondition(IntConfigValue.of(CONFIG.configPath.path(), ArtifactDesign.artifactDesignMinHealthConfig.entry)),
                LootTableTemplate.byPlayer().build()));
        for (var e : CELootTableGen.values()) {
            add(e.id().getPath(), new AddLootTableModifier(e.id(), LootTableIdCondition.builder(e.target).build()));
        }
    }
}
