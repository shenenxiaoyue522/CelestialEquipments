package com.xiaoyue.celestial_equipments.content.items.equipments.armor;

import com.xiaoyue.celestial_core.utils.EntityUtils;
import com.xiaoyue.celestial_equipments.content.items.generic.GenericArmorItem;
import com.xiaoyue.celestial_equipments.content.library.client.CEModelLayers;
import com.xiaoyue.celestial_equipments.content.library.client.ChasingSummerModel;
import com.xiaoyue.celestial_equipments.register.CEItems;
import com.xiaoyue.celestial_invoker.content.common.entry.ArmorMate;
import com.xiaoyue.celestial_invoker.content.common.entry.ArmorSetEntry;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public class ChasingSummer extends GenericArmorItem {
    public static final ArmorMate MATE = ArmorMate.builder().durability(22).defense(new int[]{3, 4, 6, 3}).enchant(24).build();

    public ChasingSummer(Type pType) {
        super(MATE, pType, new Properties());
    }

    public static String createName(Type type) {
        String name = switch (type) {
            case HELMET -> "chasing_summer_hat";
            case CHESTPLATE -> "chasing_summer_clothes";
            case LEGGINGS -> "chasing_summer_dress";
            case BOOTS -> "chasing_summer_socks";
        };
        CEItems.ALL_EQUIPMENTS.add(name);
        return name;
    }

    @ConfigHolderEntry(category = "armor")
    public static DoubleConfigEntry healConfig = DoubleConfigEntry.defineSmallRange("Chasing Summer Heal Factor",
            0.03, "Chasing Summer: Change amount heal multiplier");

    @ConfigHolderEntry(category = "armor")
    public static DoubleConfigEntry hpTransferConfig = DoubleConfigEntry.defineSmallRange("Chasing Summer Health Transfer",
            0.5, "Chasing Summer: Transferring health to the victim multiplier");

    @SubscribeTooltip(id = "chasing_summer_set_id")
    public static TooltipEntry setIdTooltip = TooltipEntry.define("Maiden's Past Remembrance");

    @SubscribeTooltip(id = "chasing_summer_set")
    public static TooltipHolder tooltips = TooltipHolder.define(
            TooltipEntry.define("When the wearer's health changes"),
            TooltipEntry.define("The %s of the change amount is used to heal itself"),
            TooltipEntry.define("When a nearby player is about to die, help them block the damage"),
            TooltipEntry.define("And %s of the wearer's remaining health is given to the player"));

    @Override
    public MutableComponent getSetName() {
        return setIdTooltip.withColor(ChatFormatting.LIGHT_PURPLE);
    }

    @Override
    public void addSetTooltips(ItemStack stack, List<Component> list) {
        list.add(tooltips.get(0).withGray());
        list.add(tooltips.get(1).withGray(TooltipEntry.per(healConfig.get())));
        list.add(tooltips.get(2).withGray());
        list.add(tooltips.get(3).withGray(TooltipEntry.per(hpTransferConfig.get())));
    }

    @Override
    public @Nullable String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return "celestial_equipments:textures/models/armor/chasing_summer_armor.png";
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot slot, HumanoidModel<?> original) {
                return new ChasingSummerModel(slot, Minecraft.getInstance().getEntityModels().bakeLayer(CEModelLayers.CHASING_SUMMER_ARMOR_LAYER));
            }
        });
    }

    @Override
    public ArmorSetEntry<? extends Item> getArmorSet() {
        return CEItems.CHASING_SUMMER;
    }

    public static void onDamaged(LivingEntity entity, LivingDamageEvent event) {
        EntityUtils.getExceptForCentralEntity(entity, 32, 8, e -> e instanceof Player).forEach(player -> {
            if (CEItems.CHASING_SUMMER.isFullSet(player) && entity.getHealth() <= event.getAmount() && player.getHealth() > event.getAmount()) {
                event.setCanceled(true);
                player.hurt(event.getSource(), event.getAmount());
                float hp = player.getHealth() * hpTransferConfig.floatValue();
                player.setHealth(hp);
                entity.setHealth(hp);
            }
        });
    }
}
