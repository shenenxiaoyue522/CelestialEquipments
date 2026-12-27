package com.xiaoyue.celestial_equipments;

import com.xiaoyue.celestial_equipments.content.items.equipments.crossbow.FutureVoice;
import com.xiaoyue.celestial_equipments.content.items.equipments.misc.QingmingSwordCase;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableBow;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableCrossbow;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableTrident;
import com.xiaoyue.celestial_equipments.content.library.client.*;
import com.xiaoyue.celestial_equipments.register.CEItems;
import com.xiaoyue.celestial_equipments.utils.EquipmentUtils;
import com.xiaoyue.celestial_invoker.content.generic.item.CelestialCrossbowItem;
import com.xiaoyue.celestial_invoker.content.generic.item.CelestialTridentItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Items;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import static com.xiaoyue.celestial_equipments.CelestialEquipments.MODID;

@Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class CEquipmentsClient {

    @SubscribeEvent
    public static void registerTooltip(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(QingmingSwordCase.SwordTooltip.class, QingmingSwordTooltip::new);
    }

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(CEModelLayers.CELESTIAL_WITCH_ARMOR_LAYER, CelestialWitchModel::createBodyLayer);
        event.registerLayerDefinition(CEModelLayers.EARTH_KNIGHT_ARMOR_LAYER, EarthKnightModel::createBodyLayer);
        event.registerLayerDefinition(CEModelLayers.CHASING_SUMMER_ARMOR_LAYER, ChasingSummerModel::createBodyLayer);
        event.registerLayerDefinition(CEModelLayers.MORTAL_SHADOW_ARMOR_LAYER, MortalShadowModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            CEquipmentsClient.registerBowProperties();
            CEquipmentsClient.registerCrossbowProperties();
            CEquipmentsClient.registerTridentProperties();
        });
    }

    public static void registerTridentProperties() {
        for (CelestialTridentItem trident : UpgradeableTrident.TRIDENTS) {
            ItemProperties.register(trident, new ResourceLocation("using"), (stack, level, entity, i) ->
                    entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0f : 0f);
        }
    }

    public static void registerBowProperties() {
        for(UpgradeableBow bow : UpgradeableBow.BOWS) {
            ItemProperties.register(bow, new ResourceLocation("pull"), (stack, level, entity, i) ->
                    entity != null && entity.getUseItem() == stack ? bow.getBowPowerForTime(EquipmentUtils.getLevel(stack), (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks())) : 0f);
            ItemProperties.register(bow, new ResourceLocation("pulling"), (stack, level, entity, i) ->
                    entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0f : 0f);
        }
    }

    public static void registerCrossbowProperties() {
        ItemProperties.register(CEItems.FUTURE_VOICE.get(), CelestialEquipments.loc("leek"),
                (stack, level, entity, i) -> FutureVoice.hasLeek(stack) ? 1f : 0f);
        for (CelestialCrossbowItem crossbow : UpgradeableCrossbow.CROSSBOWS) {
            ItemProperties.register(crossbow, new ResourceLocation("pull"), (stack, level, entity, i) -> {
                if (entity == null) {
                    return 0.0F;
                } else {
                    return CrossbowItem.isCharged(stack) ? 0.0F : (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / (float) CelestialCrossbowItem.getChargeDuration(stack);
                }
            });
            ItemProperties.register(crossbow, new ResourceLocation("pulling"), (stack, level, entity, i)
                    -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack && !CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);
            ItemProperties.register(crossbow, new ResourceLocation("charged"), (stack, level, entity, i) ->
                    CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);
            ItemProperties.register(crossbow, new ResourceLocation("firework"), (stack, level, entity, i) ->
                    CrossbowItem.isCharged(stack) && CrossbowItem.containsChargedProjectile(stack, Items.FIREWORK_ROCKET) ? 1.0F : 0.0F);
        }
    }
}
