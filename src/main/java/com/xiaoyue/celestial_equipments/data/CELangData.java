package com.xiaoyue.celestial_equipments.data;

import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;

public class CELangData {

    @SubscribeTooltip(key = "celestial_equipments.attribute.mining_speed")
    public static TooltipEntry miningSpeed = TooltipEntry.define("Mining Speed");

    @SubscribeTooltip(key = "hud.celestial_equipments.momentum")
    public static TooltipEntry momentum = TooltipEntry.define("Momentum");

    @SubscribeTooltip(key = "message.celestial_equipments.not_enough_momentum")
    public static TooltipEntry notEnoughMomentum = TooltipEntry.define("Not enough Momentum");

    @SubscribeTooltip(key = "message.celestial_equipments.not_enough_health")
    public static TooltipEntry notEnoughHealth = TooltipEntry.define("Not enough Health");

    @SubscribeTooltip(key = "jei.find")
    public static TooltipEntry jeiFind = TooltipEntry.define("Can be found in %s");

    @SubscribeTooltip(key = "jei.loot.abandoned_mineshaft")
    public static TooltipEntry lootAbandonedMineshaft = TooltipEntry.define("the chests of abandoned mineshafts");

    @SubscribeTooltip(key = "jei.loot.simple_dungeon")
    public static TooltipEntry lootSimpleDungeon = TooltipEntry.define("the chests of dungeons");

    @SubscribeTooltip(key = "jei.loot.jungle_temple")
    public static TooltipEntry lootJungleTemple = TooltipEntry.define("the chests of jungle temples");

    @SubscribeTooltip(key = "jei.loot.woodland_mansion")
    public static TooltipEntry lootWoodlandMansion = TooltipEntry.define("the chests of woodland mansions");

    @SubscribeTooltip(key = "jei.loot.nether_bridge")
    public static TooltipEntry lootNetherBridge = TooltipEntry.define("the chests of nether fortresses");

    @SubscribeTooltip(key = "jei.loot.bastion_treasure")
    public static TooltipEntry lootBastionTreasure = TooltipEntry.define("the chests of bastion remnants");

    @SubscribeTooltip(key = "jei.loot.ancient_city")
    public static TooltipEntry lootAncientCity = TooltipEntry.define("the chests of ancient cities");

    @SubscribeTooltip(key = "jei.loot.end_city_treasure")
    public static TooltipEntry lootEndCityTreasure = TooltipEntry.define("the chests of end cities");

    @SubscribeTooltip(key = "jei.loot.iridescent_badge")
    public static TooltipEntry lootIridescentBadge = TooltipEntry.define("the first unopened chest");
}
