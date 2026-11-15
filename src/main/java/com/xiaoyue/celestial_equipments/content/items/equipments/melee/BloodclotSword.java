package com.xiaoyue.celestial_equipments.content.items.equipments.melee;

import com.xiaoyue.celestial_core.data.CCDamageTypes;
import com.xiaoyue.celestial_core.utils.EntityUtils;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableMelee;
import com.xiaoyue.celestial_equipments.content.library.art.IWeaponArt;
import com.xiaoyue.celestial_equipments.content.library.art.WeaponArtAnim;
import com.xiaoyue.celestial_equipments.content.library.art.WeaponArts;
import com.xiaoyue.celestial_equipments.content.library.type.MeleeType;
import com.xiaoyue.celestial_equipments.register.CEEffects;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.IntConfigEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipHolder;
import dev.xkmc.l2library.base.effects.EffectUtil;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

public class BloodclotSword extends UpgradeableMelee implements IWeaponArt {
    public BloodclotSword() {
        super(MeleeType.SMALL);
    }

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry healthCostConfig = DoubleConfigEntry.defineChance("Bloodclot Sword Health Cost",
            0.08, "Bloodclot Sword: On attack, consumes health based on maximum health");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry targetHealthCostConfig = DoubleConfigEntry.defineChance("Bloodclot Target Health Cost",
            0.11, "Bloodclot Sword: On attack, consumes health based on the target's current health");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artMomentumConfig = IntConfigEntry.define("Bloodclot Sword Art Momentum Cost",
            20, 0, 1000, "Bloodclot Sword: Bloody Slash momentum cost");

    @ConfigHolderEntry(category = "melee")
    public static IntConfigEntry artCooldownConfig = IntConfigEntry.define("Bloodclot Sword Art Cooldown Time",
            8, 1, 1000000, "Bloodclot Sword: Bloody Slash cooldown time");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry artDamageConfig = DoubleConfigEntry.defineBigRange("Bloodclot Sword Art Damage Factor",
            1.8, "Bloodclot Sword: Bloody Slash damage factor");

    @ConfigHolderEntry(category = "melee")
    public static DoubleConfigEntry artHealthCostConfig = DoubleConfigEntry.defineChance("Bloodclot Sword Art Health Cost",
            0.1, "Bloodclot Sword: Bloody Slash health cost based on maximum health");

    @SubscribeTooltip(id = "bloodclot_sword")
    public static TooltipHolder tooltips = TooltipHolder.define(
            TooltipEntry.define("On attack, consume %s of your maximum health"),
            TooltipEntry.define("Also consumes %s of the target's current health"),
            TooltipEntry.define("And apply %s effect to the target"));

    @SubscribeTooltip(id = "bloodclot_sword_art")
    public static TooltipHolder artTooltips = TooltipHolder.define(
            TooltipEntry.define(">Bloody Slash"),
            TooltipEntry.define("Consume %s of your maximum health and unleash a bloody slash, dealing %s attack damage"),
            TooltipEntry.define("And applying %s effect to enemies"));

    @Override
    public void addTooltips(ItemStack stack, List<Component> list, int lv) {
        list.add(tooltips.get(0).withGray(TooltipEntry.per(healthCostConfig.get())));
        list.add(tooltips.get(1).withGray(TooltipEntry.per(targetHealthCostConfig.get())));
        list.add(tooltips.get(2).withGray(TooltipEntry.eff(CEEffects.MORTAL_WOUND.get())));
        list.add(artTooltips.get(0).withGray().append(IWeaponArt.ART_HINT.withGray()));
        list.add(artTooltips.get(1).withGray(TooltipEntry.per(artHealthCostConfig.get()), TooltipEntry.per(artDamageConfig.get())));
        list.add(artTooltips.get(2).withGray(TooltipEntry.eff(CEEffects.MORTAL_WOUND.get())));
        list.add(momentumCostTooltip.withGray(TooltipEntry.num(this.momentumCost())));
        list.add(cooldownTooltip.withGray(TooltipEntry.num(artCooldownConfig.get())));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (player.isShiftKeyDown()) {
            return useWeaponArt(level, player, hand);
        }
        return InteractionResultHolder.pass(player.getItemInHand(hand));
    }

    @Override
    public int artMomentumCost() {
        return artMomentumConfig.get();
    }

    @Override
    public int artCooldownSeconds() {
        return artCooldownConfig.get();
    }

    @Override
    public WeaponArtAnim weaponArtAnim() {
        return WeaponArtAnim.BLOODY_SLASH;
    }

    @Override
    public boolean canPerformArt(Player player, ItemStack stack) {
        if (player.getHealth() > player.getMaxHealth() * artHealthCostConfig.get()) {
            return true;
        }
        player.displayClientMessage(Component.translatable("message.celestial_equipments.not_enough_health"), true);
        return false;
    }

    @Override
    public void performArt(Player player, ItemStack stack, InteractionHand hand) {
        Level level = player.level();
        player.setHealth((float) (player.getHealth() - player.getMaxHealth() * artHealthCostConfig.get()));
        float damage = WeaponArts.damage(player, artDamageConfig.get());
        for (LivingEntity target : WeaponArts.cone(player, 5, 100)) {
            target.hurt(CCDamageTypes.abyss(player), damage);
            EntityUtils.addEct(target, CEEffects.MORTAL_WOUND.get(), 200, 0);
        }
        WeaponArts.arc(level, player, 4.2, 100, 0.1, ParticleTypes.DAMAGE_INDICATOR);
        WeaponArts.arc(level, player, 4.6, 100, 0.4, ParticleTypes.CRIMSON_SPORE);
        WeaponArts.sound(level, player.position(), SoundEvents.PLAYER_ATTACK_CRIT, 1, 0.7f);
    }

    @Override
    protected void attacked(ItemStack stack, LivingEntity target, LivingEntity attacker, int lv) {
        float cost = attacker.getMaxHealth() * healthCostConfig.floatValue();
        if (attacker.getHealth() > cost) {
            attacker.setHealth(attacker.getHealth() - cost);
            float targetCost = target.getHealth() * targetHealthCostConfig.floatValue();
            MobEffectInstance effect = new MobEffectInstance(CEEffects.MORTAL_WOUND.get(), 600, 0);
            EffectUtil.addEffect(target, effect, EffectUtil.AddReason.FORCE, attacker);
            if (targetCost < 1f) return;
            target.setHealth(target.getHealth() - targetCost);
        }
    }
}
