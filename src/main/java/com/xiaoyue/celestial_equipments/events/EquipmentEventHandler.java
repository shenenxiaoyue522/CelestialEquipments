package com.xiaoyue.celestial_equipments.events;

import com.xiaoyue.celestial_core.utils.ItemUtils;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.items.curios.AfflictionReborn;
import com.xiaoyue.celestial_equipments.content.items.curios.LightOfDawn;
import com.xiaoyue.celestial_equipments.content.items.equipments.armor.ChasingSummer;
import com.xiaoyue.celestial_equipments.content.items.equipments.melee.AvariceBlade;
import com.xiaoyue.celestial_equipments.content.items.equipments.tool.LifeHoe;
import com.xiaoyue.celestial_equipments.content.library.network.ClickEmptyPayload;
import com.xiaoyue.celestial_equipments.register.CEItems;
import com.xiaoyue.celestial_equipments.utils.EquipmentUtils;
import com.xiaoyue.celestial_invoker.event.api.LivingHealthChangeEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

import static com.xiaoyue.celestial_equipments.CelestialEquipments.MODID;

@EventBusSubscriber(modid = MODID, bus = Bus.FORGE)
public class EquipmentEventHandler {

    @SubscribeEvent
    public static void onExpDrop(LivingExperienceDropEvent event) {
        Player player = event.getAttackingPlayer();
        if (player != null) {
            ItemStack stack = player.getMainHandItem();
            if (stack.is(CEItems.AVARICE_BLADE.get())) {
                int exp = event.getDroppedExperience();
                event.setDroppedExperience(exp + AvariceBlade.extraExp(stack, exp, player.getRandom()));
            }
        }
    }

    @SubscribeEvent
    public static void onHeal(LivingHealEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity instanceof Player player) {
            for (ItemStack stack : player.getInventory().items) {
                if (stack.is(CEItems.LIFE_HOE.get())) {
                    ItemUtils.repairStack(stack, LifeHoe.durabilityRecoveryConfig.get());
                }
            }
        }
        AfflictionReborn.onHeal(entity, event);
    }

    @SubscribeEvent
    public static void onChangeHp(LivingHealthChangeEvent event) {
        LivingEntity entity = event.getEntity();
        if (!entity.isAddedToWorld()) return;
        if (!CEItems.CHASING_SUMMER.isFullSet(entity)) return;
        float change = Math.abs(event.getNewHealth() - event.getOriginalHealth());
        if (change <= 0) return;
        event.setNewHealth(event.getNewHealth() + change * ChasingSummer.healConfig.floatValue());
    }

    @SubscribeEvent
    public static void leftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (event.getAction() == PlayerInteractEvent.LeftClickBlock.Action.START) {
            LightOfDawn.onLeftClick(event.getEntity());
        }
    }

    @SubscribeEvent
    public static void leftClickEmpty(PlayerInteractEvent.LeftClickEmpty event) {
        Player player = event.getEntity();
        if (EquipmentUtils.hasCurio(player, CEItems.LIGHT_OF_DAWN.get())) {
            CelestialEquipments.HANDLER.toServer(new ClickEmptyPayload(false));
        }
    }
}
