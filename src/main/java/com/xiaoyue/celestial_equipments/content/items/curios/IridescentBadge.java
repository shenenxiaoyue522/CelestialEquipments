package com.xiaoyue.celestial_equipments.content.items.curios;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import com.xiaoyue.celestial_core.content.generic.PlayerFlagData;
import com.xiaoyue.celestial_equipments.content.container.IridescentBadgeMenu;
import com.xiaoyue.celestial_equipments.content.container.SimpleInventory;
import com.xiaoyue.celestial_equipments.content.items.generic.SimpleCurioItem;
import com.xiaoyue.celestial_equipments.content.library.DyeAttribute;
import com.xiaoyue.celestial_equipments.register.CEItems;
import com.xiaoyue.celestial_equipments.register.CEMenus;
import com.xiaoyue.celestial_invoker.content.common.entry.AttributeAdder;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.SlotResult;

import java.util.*;

public class IridescentBadge extends SimpleCurioItem {

    public static final String SLOT = "iridescent";
    public static final int SLOTS = 20;

    private static final String GRANTED = "celestial_equipments:iridescent_badge_granted";

    @SubscribeTooltip(id = "iridescent_badge")
    public static TooltipHolder tooltips = TooltipHolder.define(
            TooltipEntry.define("Put different dyes in it to gain attribute bonuses"),
            TooltipEntry.define("%s: %s"),
            TooltipEntry.define("%s: %s"));

    @SubscribeTooltip(id = "dye_in_badge")
    public static TooltipEntry dyeTooltip = TooltipEntry.define("When placed in the Iridescent Badge, grants %s %s");

    private static final Component MINING_SPEED = Component.translatable("celestial_equipments.attribute.mining_speed");

    public IridescentBadge(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            serverPlayer.openMenu(new SimpleMenuProvider((id, inv, p) ->
                    new IridescentBadgeMenu(CEMenus.IRIDESCENT_BADGE_MENU.get(), id, inv, stack),
                    stack.getHoverName()));
            return InteractionResultHolder.success(stack);
        }
        return InteractionResultHolder.fail(stack);
    }

    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return false;
    }

    public static SimpleContainer getInv(ItemStack stack) {
        return new SimpleInventory(stack, SLOTS);
    }

    public static Map<DyeAttribute, Integer> countDyes(ItemStack badge) {
        Map<DyeAttribute, Integer> counts = new EnumMap<>(DyeAttribute.class);
        if (badge.isEmpty()) return counts;
        SimpleContainer inv = getInv(badge);
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            DyeAttribute entry = DyeAttribute.byStack(stack);
            if (entry != null) counts.merge(entry, stack.getCount(), Integer::sum);
        }
        return counts;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(SlotContext slotContext, UUID uuid, ItemStack stack) {
        Multimap<Attribute, AttributeModifier> map = LinkedHashMultimap.create();
        AttributeAdder builder = AttributeAdder.builder().uuid(uuid);
        countDyes(stack).forEach((entry, count) -> {
            Attribute attribute = entry.getAttribute();
            if (attribute == null) return;
            builder.attr(attribute).name(bonusModifierName(entry.getKey()))
                    .operation(entry.getOperation()).value(entry.value(count)).toMap(map);
        });
        return map;
    }

    public static Optional<ItemStack> equipped(Player player) {
        return CuriosApi.getCuriosInventory(player).resolve()
                .flatMap(handler -> handler.findFirstCurio(CEItems.IRIDESCENT_BADGE.get()))
                .map(SlotResult::stack);
    }

    public static float miningSpeed(Player player) {
        return equipped(player)
                .map(stack -> (float) DyeAttribute.CYAN.multiplier(countDyes(stack).getOrDefault(DyeAttribute.CYAN, 0)))
                .orElse(1F);
    }

    public static void grantOnFirstLootChest(ServerPlayer player, Level level, BlockPos pos) {
        if (player.isSpectator()) return;
        if (PlayerFlagData.hasFlag(player, GRANTED)) return;
        if (!(level.getBlockEntity(pos) instanceof RandomizableContainerBlockEntity container)) return;
        if (!hasPendingLoot(level, pos, container)) return;
        PlayerFlagData.addFlag(player, GRANTED);
        container.unpackLootTable(player);
        ItemStack badge = CEItems.IRIDESCENT_BADGE.asStack();
        for (int i = 0; i < container.getContainerSize(); i++) {
            if (container.getItem(i).isEmpty()) {
                container.setItem(i, badge);
                return;
            }
        }
        if (!player.getInventory().add(badge)) {
            player.drop(badge, false);
        }
    }

    private static boolean hasPendingLoot(Level level, BlockPos pos, RandomizableContainerBlockEntity container) {
        if (isUnlooted(container)) return true;
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof ChestBlock)) return false;
        Direction dir = ChestBlock.getConnectedDirection(state);
        return level.getBlockEntity(pos.relative(dir)) instanceof RandomizableContainerBlockEntity other && isUnlooted(other);
    }

    private static boolean isUnlooted(RandomizableContainerBlockEntity container) {
        return container.saveWithoutMetadata().contains(RandomizableContainerBlockEntity.LOOT_TABLE_TAG, Tag.TAG_STRING);
    }

    public static void refresh(Player player) {
        CuriosApi.getCuriosInventory(player).resolve()
                .flatMap(handler -> handler.findFirstCurio(CEItems.IRIDESCENT_BADGE.get()))
                .ifPresent(result -> apply(player, result.stack(), result.slotContext()));
    }

    private static void apply(Player player, ItemStack stack, SlotContext slotContext) {
        UUID uuid = modifierUUID(slotContext);
        for (DyeAttribute entry : DyeAttribute.values()) {
            Attribute attribute = entry.getAttribute();
            if (attribute == null) continue;
            AttributeInstance instance = player.getAttribute(attribute);
            if (instance != null) instance.removeModifier(uuid);
        }
        player.getAttributes().addTransientAttributeModifiers(
                CuriosApi.getAttributeModifiers(slotContext, uuid, stack));
    }

    private static UUID modifierUUID(SlotContext slotContext) {
        return UUID.nameUUIDFromBytes((slotContext.identifier() + slotContext.index()).getBytes());
    }

    public static Component attributeName(DyeAttribute entry) {
        Attribute attribute = entry.getAttribute();
        return attribute == null ? MINING_SPEED : TooltipEntry.attr(attribute);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> list, TooltipFlag flag) {
        list.add(tooltips.get(0).withGray());
        if (!countDyes(stack).isEmpty()) {
            list.add(Component.empty());
        }
        countDyes(stack).forEach((entry, count) -> {
            Component name = new ItemStack(DyeItem.byColor(entry.getColor())).getHoverName();
            Component target = attributeName(entry);
            list.add(entry.getAttribute() == null ? tooltips.get(2).withGray(name, target) : tooltips.get(1).withGray(name, target));
        });
    }
}
