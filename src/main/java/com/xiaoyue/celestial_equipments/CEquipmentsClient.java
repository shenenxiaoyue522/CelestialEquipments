package com.xiaoyue.celestial_equipments;

import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableBow;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableCrossbow;
import com.xiaoyue.celestial_equipments.content.items.generic.UpgradeableTrident;
import com.xiaoyue.celestial_equipments.content.library.art.IWeaponArt;
import com.xiaoyue.celestial_equipments.content.library.client.CEModelLayers;
import com.xiaoyue.celestial_equipments.content.library.client.CelestialWitchModel;
import com.xiaoyue.celestial_equipments.content.library.client.EarthKnightModel;
import com.xiaoyue.celestial_equipments.content.library.client.anim.WeaponArtArmPose;
import com.xiaoyue.celestial_equipments.content.library.client.anim.WeaponArtItemModel;
import com.xiaoyue.celestial_equipments.utils.EquipmentUtils;
import com.xiaoyue.celestial_invoker.content.generic.item.CelestialCrossbowItem;
import com.xiaoyue.celestial_invoker.content.generic.item.CelestialTridentItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import java.util.HashSet;
import java.util.Set;

import static com.xiaoyue.celestial_equipments.CelestialEquipments.MODID;

@Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class CEquipmentsClient {

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(CEModelLayers.CELESTIAL_WITCH_ARMOR_LAYER, CelestialWitchModel::createBodyLayer);
        event.registerLayerDefinition(CEModelLayers.EARTH_KNIGHT_ARMOR_LAYER, EarthKnightModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            WeaponArtArmPose.init();
            CEquipmentsClient.registerBowProperties();
            CEquipmentsClient.registerCrossbowProperties();
            CEquipmentsClient.registerTridentProperties();
        });
    }

    @SubscribeEvent
    public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
        Set<ResourceLocation> ids = new HashSet<>();
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof IWeaponArt) {
                ids.add(BuiltInRegistries.ITEM.getKey(item));
            }
        }
        if (ids.isEmpty()) {
            return;
        }
        event.getModels().replaceAll((loc, model) -> model instanceof WeaponArtItemModel ? model
                : ids.contains(new ResourceLocation(loc.getNamespace(), loc.getPath())) ? WeaponArtItemModel.wrap(model) : model);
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
