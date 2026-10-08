package com.xiaoyue.celestial_equipments.register;

import com.tterrag.registrate.util.entry.MenuEntry;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.container.CEForgeTableMenu;
import com.xiaoyue.celestial_equipments.content.container.CEForgeTableScreen;
import com.xiaoyue.celestial_equipments.content.container.IridescentBadgeMenu;
import com.xiaoyue.celestial_equipments.content.container.IridescentBadgeScreen;

public class CEMenus {

    public static final MenuEntry<CEForgeTableMenu> EQUIPMENT_FORGE_TABLE_MENU;
    public static final MenuEntry<IridescentBadgeMenu> IRIDESCENT_BADGE_MENU;

    static {
        EQUIPMENT_FORGE_TABLE_MENU = CelestialEquipments.REGISTRATE.menu("equipment_forge_table",
                CEForgeTableMenu::fromNetwork, () -> CEForgeTableScreen::new).register();
        IRIDESCENT_BADGE_MENU = CelestialEquipments.REGISTRATE.menu("iridescent_badge",
                IridescentBadgeMenu::fromNetwork, () -> IridescentBadgeScreen::new).register();
    }

    public static void register() {

    }
}
