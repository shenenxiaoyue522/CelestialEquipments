package com.xiaoyue.celestial_equipments.content.library.client.anim;

import com.xiaoyue.celestial_equipments.content.library.art.WeaponArtAnim;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.Map;

public class WeaponArtAnimState {

    public record Sample(WeaponArtAnim anim, float tick) {
    }

    private record Active(WeaponArtAnim anim, long start, Level level) {
    }

    private static final Map<Integer, Active> ACTIVE = new HashMap<>();

    public static void play(int entityId, int animId) {
        if (animId < 0) {
            ACTIVE.remove(entityId);
            return;
        }
        WeaponArtAnim anim = WeaponArtAnim.byId(animId);
        Level level = Minecraft.getInstance().level;
        if (anim == null || level == null) {
            return;
        }
        long now = level.getGameTime();
        ACTIVE.entrySet().removeIf(e -> !e.getValue().anim.holdWhileUsing()
                && now - e.getValue().start > e.getValue().anim.duration() + 40);
        ACTIVE.put(entityId, new Active(anim, now - 1, level));
    }

    public static Sample sample(LivingEntity entity) {
        Active active = ACTIVE.get(entity.getId());
        if (active == null) {
            return null;
        }
        if (entity.level() != active.level) {
            ACTIVE.remove(entity.getId());
            return null;
        }
        double tick = entity.level().getGameTime() + Minecraft.getInstance().getFrameTime() - active.start;
        if (tick < 0) {
            tick = 0;
        }
        if (tick > active.anim.duration()) {
            if (active.anim.holdWhileUsing() && entity.isUsingItem()) {
                tick = active.anim.duration();
            } else {
                ACTIVE.remove(entity.getId());
                return null;
            }
        }
        return new Sample(active.anim, (float) tick);
    }
}
