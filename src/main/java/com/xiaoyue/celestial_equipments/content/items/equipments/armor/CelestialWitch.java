package com.xiaoyue.celestial_equipments.content.items.equipments.armor;

import com.xiaoyue.celestial_equipments.content.items.generic.GenericArmorItem;
import com.xiaoyue.celestial_equipments.content.library.client.CEModelLayers;
import com.xiaoyue.celestial_equipments.content.library.client.CelestialWitchModel;
import com.xiaoyue.celestial_equipments.register.CEItems;
import com.xiaoyue.celestial_invoker.content.common.entry.ArmorMate;
import com.xiaoyue.celestial_invoker.content.common.entry.ArmorSetEntry;
import com.xiaoyue.celestial_invoker.content.generic.item.api.ISetHandler;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import dev.xkmc.l2damagetracker.contents.attack.AttackCache;
import dev.xkmc.l2damagetracker.contents.attack.CreateSourceEvent;
import dev.xkmc.l2damagetracker.contents.attack.DamageModifier;
import dev.xkmc.l2damagetracker.contents.damage.DefaultDamageState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

public class CelestialWitch extends GenericArmorItem implements ISetHandler {
    public static final ArmorMate MATE = ArmorMate.builder().durability(22).defense(new int[]{3, 5, 7, 3}).toughness(2f).enchant(22).build();

    public CelestialWitch(Type pType) {
        super(MATE, pType, new Properties());
    }

    public static String createName(ArmorItem.Type type) {
        String name = switch (type) {
            case HELMET -> "celestial_witch_hat";
            case CHESTPLATE -> "celestial_witch_robe";
            case LEGGINGS -> "celestial_witch_dress";
            case BOOTS -> "celestial_witch_boots";
        };
        CEItems.ALL_EQUIPMENTS.add(name);
        return name;
    }

    @SubscribeTooltip(id = "celestial_witch_set_id")
    public static TooltipEntry setIdTooltip = TooltipEntry.define("Celestial Witch's Blessing");

    @ConfigHolderEntry(category = "armor")
    public static DoubleConfigEntry procChanceConfig = DoubleConfigEntry.defineChance("Celestial Witch Blessing Chance",
            0.5, "Celestial Witch: Chance of triggering the blessing when attacking");

    @ConfigHolderEntry(category = "armor")
    public static DoubleConfigEntry procDamageConfig = DoubleConfigEntry.defineSmallRange("Celestial Witch Blessing Damage",
            1.0, "Celestial Witch: Extra damage dealt by the blessing");

    @ConfigHolderEntry(category = "armor")
    public static DoubleConfigEntry reducePerPointConfig = DoubleConfigEntry.defineChance("Celestial Witch Damage Reduction Per Point",
            0.01, "Celestial Witch: Damage taken is reduced by this much per point of attack damage");

    @ConfigHolderEntry(category = "armor")
    public static DoubleConfigEntry maxReduceConfig = DoubleConfigEntry.defineChance("Celestial Witch Max Damage Reduction",
            0.9, "Celestial Witch: Upper limit of the damage taken reduction");

    @SubscribeTooltip(id = "celestial_witch_set")
    public static TooltipHolder tooltips = TooltipHolder.define(
            TooltipEntry.define("When attacking, there is a %s chance to increase damage dealt by %s"),
            TooltipEntry.define("And the damage pierces through armor protection"),
            TooltipEntry.define("When taking damage, every 1 point of attack damage reduces damage taken by %s"),
            TooltipEntry.define("Up to %s reduction"));

    @Override
    public MutableComponent getSetName() {
        return setIdTooltip.withColor(0x7c69ff);
    }

    @Override
    public void addSetTooltips(ItemStack stack, List<Component> list) {
        list.add(tooltips.get(0).withGray(TooltipEntry.per(procChanceConfig.get()), TooltipEntry.per(procDamageConfig.get())));
        list.add(tooltips.get(1).withGray());
        list.add(tooltips.get(2).withGray(TooltipEntry.per(reducePerPointConfig.get())));
        list.add(tooltips.get(3).withGray(TooltipEntry.per(maxReduceConfig.get())));
    }

      @Override
      public @Nullable String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
          return "celestial_equipments:textures/models/armor/celestial_witch_armor.png";
      }

    @Override
    public ArmorSetEntry<? extends Item> getArmorSet() {
        return CEItems.CELESTIAL_WITCH;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot slot, HumanoidModel<?> original) {
                EntityModelSet set = Minecraft.getInstance().getEntityModels();
                ItemStack chest = entity.getItemBySlot(EquipmentSlot.CHEST);
                boolean check = chest.is(CEItems.CELESTIAL_WITCH.getChestplate().get());
                return new CelestialWitchModel(check, slot, set.bakeLayer(CEModelLayers.CELESTIAL_WITCH_ARMOR_LAYER));
            }
        });
    }

    @Override
    public void onPlayerDamaged(Player player, LivingDamageEvent event, DamageSource source) {
        float amount = event.getAmount();
        float reduce = Math.min(maxReduceConfig.floatValue(), reducePerPointConfig.floatValue() * amount);
        event.setAmount(amount * (1 - reduce));
    }

    private static final Set<Player> BLESSED = new HashSet<>();

    public static void onCreateSource(CreateSourceEvent event) {
        LivingEntity attacker = event.getAttacker();
        if (!(attacker instanceof Player player)) return;
        if (!CEItems.CELESTIAL_WITCH.isFullSet(player)) return;
        BLESSED.remove(player);
        if (player.getRandom().nextDouble() >= procChanceConfig.get()) return;
        event.enable(DefaultDamageState.BYPASS_ARMOR);
        BLESSED.add(player);
    }

    public static void postAttack(AttackCache cache) {
        if (!(cache.getAttacker() instanceof Player player)) return;
        if (!BLESSED.remove(player)) return;
        cache.addHurtModifier(DamageModifier.multTotal(1 + procDamageConfig.floatValue()));
    }
}
