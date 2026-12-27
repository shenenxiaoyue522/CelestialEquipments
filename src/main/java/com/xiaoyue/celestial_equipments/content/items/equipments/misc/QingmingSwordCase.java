package com.xiaoyue.celestial_equipments.content.items.equipments.misc;

import com.xiaoyue.celestial_equipments.content.entities.QingmingSwordEntity;
import com.xiaoyue.celestial_equipments.content.library.ICelestialEquip;
import com.xiaoyue.celestial_equipments.data.CETagGen;
import com.xiaoyue.celestial_equipments.utils.CombatUtils;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.IntConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class QingmingSwordCase extends ICelestialEquip.Impl {

    private static final String SWORDS = "swords";
    private static final int SLOTS = 5;

    public QingmingSwordCase(Properties properties) {
        super(properties.stacksTo(1).rarity(Rarity.RARE));
    }

    @ConfigHolderEntry(category = "misc")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineFromMinUsable("Qingming Sword Case Damage Factor",
            0.5, 10000, "Qingming Sword Case: Magic damage per sword based on its attack damage");

    @ConfigHolderEntry(category = "misc")
    public static IntConfigEntry durationConfig = IntConfigEntry.define("Qingming Sword Case Duration",
            20, 1, 1000000, "Qingming Sword Case: Summon duration and cooldown in seconds");

    @SubscribeTooltip(id = "qingming_sword_case")
    public static TooltipHolder tooltips = TooltipHolder.define(
            TooltipEntry.define("In your inventory, right-click the case with a sword to store it"),
            TooltipEntry.define("Right-click with an empty cursor to retrieve the last sword"),
            TooltipEntry.define("Right-click to summon the stored swords for %s seconds"),
            TooltipEntry.define("Each sword deals %s of its attack damage as magic damage"),
            TooltipEntry.define("Stored swords: %s / %s"),
            TooltipEntry.define("%s: %s magic damage"));

    @Override
    public Component getName(ItemStack stack) {
        return getItemName(stack);
    }

    @Override
    public boolean isUpgradeable() {
        return false;
    }

    private static ListTag getSwords(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag == null ? new ListTag() : tag.getList(SWORDS, Tag.TAG_COMPOUND);
    }

    private static boolean isSword(ItemStack stack) {
        return !stack.isEmpty() && !(stack.getItem() instanceof QingmingSwordCase)
                && (stack.is(CETagGen.QINGMING_SWORDS) || stack.getItem() instanceof SwordItem);
    }

    @Override
    public boolean overrideOtherStackedOnMe(ItemStack stack, ItemStack other, Slot slot, ClickAction action, Player player, SlotAccess carried) {
        if (action != ClickAction.SECONDARY || !slot.allowModification(player)) return false;
        ListTag swords = getSwords(stack);
        if (other.isEmpty()) {
            if (swords.isEmpty()) return false;
            int last = swords.size() - 1;
            if (carried.set(ItemStack.of(swords.getCompound(last)))) {
                swords.remove(last);
                if (swords.isEmpty()) stack.removeTagKey(SWORDS);
                player.playSound(SoundEvents.BUNDLE_REMOVE_ONE);
            }
        } else {
            if (!isSword(other)) return false;
            if (swords.size() >= SLOTS) return true;
            swords.add(other.split(1).save(new CompoundTag()));
            stack.getOrCreateTag().put(SWORDS, swords);
            player.playSound(SoundEvents.BUNDLE_INSERT);
        }
        slot.setChanged();
        return true;
    }

    private static float getSwordDamage(ItemStack sword) {
        // 按主手面板计算，保留玩家基础的 1 点攻击力。
        AttributeInstance atk = new AttributeInstance(Attributes.ATTACK_DAMAGE, a -> {});
        atk.setBaseValue(1);
        for (var mod : sword.getAttributeModifiers(EquipmentSlot.MAINHAND).get(Attributes.ATTACK_DAMAGE)) {
            atk.addTransientModifier(mod);
        }
        double damage = atk.getValue() + EnchantmentHelper.getDamageBonus(sword, MobType.UNDEFINED);
        return (float) (damage * dmgConfig.get());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        ListTag swords = getSwords(stack);
        if (!isEnabled() || !cooldownReady(player) || swords.isEmpty()) return InteractionResultHolder.fail(stack);
        if (!level.isClientSide()) {
            int time = durationConfig.get() * 20;
            int count = Math.min(swords.size(), SLOTS);
            boolean summoned = false;
            for (int i = 0; i < count; i++) {
                ItemStack sword = ItemStack.of(swords.getCompound(i));
                if (!isSword(sword) || sword.getItem() instanceof ICelestialEquip equip && !equip.isEnabled()) continue;
                QingmingSwordEntity entity = new QingmingSwordEntity(player, sword, getSwordDamage(sword), i, count, time);
                if (level.addFreshEntity(entity)) summoned = true;
            }
            if (!summoned) return InteractionResultHolder.fail(stack);
            CombatUtils.sound(level, player.position(), SoundEvents.TRIDENT_RETURN, 1f, 1.3f);
            addCooldown(player, time);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return !getSwords(stack).isEmpty();
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.min(13, Math.round(13f * getSwords(stack).size() / SLOTS));
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0x64EDD0;
    }

    public record SwordTooltip(List<ItemStack> swords) implements TooltipComponent {
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        ListTag swords = getSwords(stack);
        var items = NonNullList.withSize(SLOTS, ItemStack.EMPTY);
        for (int i = 0; i < SLOTS && i < swords.size(); i++) {
            items.set(i, ItemStack.of(swords.getCompound(swords.size() - 1 - i)));
        }
        return Optional.of(new SwordTooltip(items));
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> list, TooltipFlag flag) {
        list.add(tooltips.get(0).withGray());
        list.add(tooltips.get(1).withGray());
        list.add(tooltips.get(2).withGray(TooltipEntry.num(durationConfig.get())));
        list.add(tooltips.get(3).withGray(TooltipEntry.per(dmgConfig.get())));
        list.add(cooldownTooltip.withGray(TooltipEntry.num(durationConfig.get())));
        ListTag swords = getSwords(stack);
        list.add(tooltips.get(4).withGray(TooltipEntry.num(swords.size()), TooltipEntry.num(SLOTS)));
        for (int i = swords.size() - 1; i >= 0; i--) {
            ItemStack sword = ItemStack.of(swords.getCompound(i));
            if (isSword(sword)) list.add(tooltips.get(5).withGray(sword.getHoverName(), TooltipEntry.num(getSwordDamage(sword))));
        }
    }
}
