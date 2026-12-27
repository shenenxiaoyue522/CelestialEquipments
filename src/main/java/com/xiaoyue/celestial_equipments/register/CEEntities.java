package com.xiaoyue.celestial_equipments.register;

import com.tterrag.registrate.util.entry.EntityEntry;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.entities.*;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.world.entity.MobCategory;

public class CEEntities {

    public static final EntityEntry<SimpleTridentEntity> SIMPLE_TRIDENT;
    public static final EntityEntry<EnderThrowingAxeEntity> ENDER_THROWING_AXE;
    public static final EntityEntry<SakuraBladeEntity> SAKURA_BLADE;
    public static final EntityEntry<QingmingSwordEntity> QINGMING_SWORD;
    public static final EntityEntry<VoiceNoteEntity> VOICE_NOTE;
    public static final EntityEntry<LeekEntity> LEEK;

    static {
        SIMPLE_TRIDENT = CelestialEquipments.REGISTRATE.<SimpleTridentEntity>entity("simple_trident",
                SimpleTridentEntity::new, MobCategory.MISC).properties((b) -> b
                .sized(0.5f, 0.5f).clientTrackingRange(4)
                .updateInterval(20).setShouldReceiveVelocityUpdates(true))
                .renderer(() -> SimpleTridentEntity.Render::new)
                .defaultLang().register();
        ENDER_THROWING_AXE = CelestialEquipments.REGISTRATE.<EnderThrowingAxeEntity>entity("ender_throwing_axe",
                EnderThrowingAxeEntity::new, MobCategory.MISC).properties((b) -> b
                .sized(0.5f, 0.5f).clientTrackingRange(4)
                .updateInterval(20).setShouldReceiveVelocityUpdates(true))
                .renderer(() -> EnderThrowingAxeEntity.Render::new).defaultLang().register();
        SAKURA_BLADE = CelestialEquipments.REGISTRATE.<SakuraBladeEntity>entity("sakura_blade",
                SakuraBladeEntity::new, MobCategory.MISC).properties((b) -> b
                .sized(0.5f, 0.5f).clientTrackingRange(4)
                .updateInterval(20).setShouldReceiveVelocityUpdates(true))
                .renderer(() -> SakuraBladeEntity.Render::new)
                .defaultLang().register();
        QINGMING_SWORD = CelestialEquipments.REGISTRATE.<QingmingSwordEntity>entity("qingming_sword",
                QingmingSwordEntity::new, MobCategory.MISC).properties((b) -> b
                .sized(0.4f, 0.4f).clientTrackingRange(4).updateInterval(1).noSave().noSummon())
                .renderer(() -> QingmingSwordEntity.Render::new)
                .defaultLang().register();
        VOICE_NOTE = CelestialEquipments.REGISTRATE.<VoiceNoteEntity>entity("voice_note",
                VoiceNoteEntity::new, MobCategory.MISC).properties(b -> b
                .sized(0.1f, 0.1f).clientTrackingRange(4).updateInterval(20).noSave().noSummon())
                .renderer(() -> NoopRenderer::new).defaultLang().register();
        LEEK = CelestialEquipments.REGISTRATE.<LeekEntity>entity("leek",
                LeekEntity::new, MobCategory.MISC).properties(b -> b
                .sized(0.5f, 0.5f).clientTrackingRange(4).updateInterval(1).noSave().noSummon())
                .renderer(() -> LeekEntity.Render::new).defaultLang().register();
    }

    public static void register() {

    }
}
