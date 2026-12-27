package com.xiaoyue.celestial_equipments.content.items.equipments.crossbow;

import com.xiaoyue.celestial_equipments.content.entities.LeekEntity;
import com.xiaoyue.celestial_equipments.content.entities.VoiceNoteEntity;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableCrossbow;
import com.xiaoyue.celestial_equipments.utils.CombatUtils;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public class FutureVoice extends UpgradeableCrossbow {

    private static final String CHEER = "Cheer";
    private static final String VOICE = "FutureVoice";
    private static final String SHOT = "VoiceShot";

    public FutureVoice() {
        super(new Properties().durability(3939));
    }

    @ConfigHolderEntry(category = "crossbow")
    public static DoubleConfigEntry dmgConfig = DoubleConfigEntry.defineSmallRange("Future Voice Note Damage Factor",
            0.39, "Future Voice: Magic damage per note based on arrow damage");

    @SubscribeTooltip(id = "future_voice")
    public static TooltipHolder tooltips = TooltipHolder.define(
            TooltipEntry.define("Stereo: Two notes spiral in from either side after an arrow hits"),
            TooltipEntry.define("Each note deals %s of the arrow's damage as magic damage"),
            TooltipEntry.define("Each successful shot grants 1 Cheer. At 3, a leek loads for free"),
            TooltipEntry.define("Showtime: The leek creates a 6-block radius stage for 3.9 seconds on impact"),
            TooltipEntry.define("Enemies on stage are struck by 9 waves of notes"),
            TooltipEntry.define("Cheer: %s / 3"),
            TooltipEntry.define("「39！」"));

    @Override
    public float getAttack(int lv) {
        return 1 + 0.6f * lv;
    }

    private static int cheer(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag == null ? 0 : Math.min(3, tag.getInt(CHEER));
    }

    public static boolean hasLeek(ItemStack stack) {
        return isCharged(stack) && containsChargedProjectile(stack, Items.ALLIUM);
    }

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltips.get(0).withGray());
        list.add(tooltips.get(1).withGray(TooltipEntry.per(dmgConfig.get())));
        list.add(tooltips.get(2).withGray());
        list.add(tooltips.get(3).withGray());
        list.add(tooltips.get(4).withGray());
        list.add(tooltips.get(5).withColor(ChatFormatting.AQUA, TooltipEntry.num(cheer(stack))));
        list.add(tooltips.get(6).withColor(ChatFormatting.LIGHT_PURPLE));
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (!(entity instanceof Player player) || !level.isClientSide() || player.tickCount % 10 != 0) return;
        if (!selected && player.getOffhandItem() != stack) return;
        int count = cheer(stack);
        for (int i = 0; i < count; i++) {
            double angle = player.tickCount * 0.08 + i * Math.PI * 2 / count;
            level.addParticle(ParticleTypes.NOTE, player.getX() + Math.cos(angle) * 0.8, player.getY() + 1.2,
                    player.getZ() + Math.sin(angle) * 0.8, 0.75, 0, 0);
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!isCharged(stack)) return super.use(level, player, hand);
        boolean leek = hasLeek(stack);
        var result = super.use(level, player, hand);
        stack.removeTagKey(SHOT);
        if (leek) stack.removeTagKey(CHEER);
        if (!level.isClientSide() && cheer(stack) == 3) loadLeek(player, stack);
        return result;
    }

    private static void loadLeek(Player player, ItemStack stack) {
        // 远距离命中时可能已经装好了下一发，先保留原弹药。
        if (isCharged(stack) || stack.isEmpty()) return;
        if (player.getUseItem() == stack) player.stopUsingItem();
        ListTag ammo = new ListTag();
        ammo.add(new ItemStack(Items.ALLIUM).save(new CompoundTag()));
        stack.getOrCreateTag().put("ChargedProjectiles", ammo);
        setCharged(stack, true);
        CombatUtils.sound(player.level(), player.position(), SoundEvents.AMETHYST_BLOCK_CHIME, 1, 1.6f);
    }

    @Override
    protected Projectile getCustomProjectile(LivingEntity shooter, InteractionHand hand, ItemStack crossbow, ItemStack ammo, Projectile origin) {
        return ammo.is(Items.ALLIUM) ? new LeekEntity(shooter) : origin;
    }

    @Override
    protected void onConfigShoot(LivingEntity shooter, InteractionHand hand, ItemStack crossbow, ItemStack ammo,
                                 Projectile projectile, @Nullable AbstractArrow arrow, int lv) {
        if (arrow == null || arrow instanceof LeekEntity || !(shooter instanceof Player) || !isEnabled()) return;
        CompoundTag tag = crossbow.getOrCreateTag();
        if (!tag.hasUUID(VOICE)) tag.putUUID(VOICE, UUID.randomUUID());
        // 同一轮多重射击共用命中标记，穿透也只积攒一次应援。
        CompoundTag shot = crossbow.getOrCreateTagElement(SHOT);
        shot.putUUID(VOICE, tag.getUUID(VOICE));
        arrow.getPersistentData().put(SHOT, shot);
        shooter.level().addFreshEntity(new VoiceNoteEntity(shooter, arrow, 0));
    }

    public static void onArrowHit(LivingHurtEvent event) {
        if (!(event.getSource().getDirectEntity() instanceof AbstractArrow arrow) || event.getAmount() <= 0) return;
        if (!(arrow.getOwner() instanceof Player player) || player.level().isClientSide()) return;
        if (!(arrow.getPersistentData().get(SHOT) instanceof CompoundTag shot) || !shot.hasUUID(VOICE)) return;
        player.level().addFreshEntity(new VoiceNoteEntity(player, event.getEntity(), event.getAmount() * dmgConfig.floatValue()));
        if (shot.getBoolean("Hit")) return;
        shot.putBoolean("Hit", true);
        var inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (!(stack.getItem() instanceof FutureVoice)) continue;
            CompoundTag tag = stack.getTag();
            if (tag == null || !tag.hasUUID(VOICE) || !tag.getUUID(VOICE).equals(shot.getUUID(VOICE))) continue;
            int count = Math.min(3, cheer(stack) + 1);
            tag.putInt(CHEER, count);
            if (count == 3) loadLeek(player, stack);
            break;
        }
    }
}
