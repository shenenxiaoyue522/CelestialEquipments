package com.xiaoyue.celestial_equipments.content.library.client.anim;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class WeaponArtClip {

    public record Key(float tick, float xRot, float yRot, float zRot) {
    }

    public record ShiftKey(float tick, float x, float z) {
    }

    private final Map<WeaponArtBone, List<Key>> tracks = new EnumMap<>(WeaponArtBone.class);
    private final Map<WeaponArtBone, List<ShiftKey>> shifts = new EnumMap<>(WeaponArtBone.class);
    private boolean fadeIn = true;
    private boolean fadeOut = true;

    public WeaponArtClip track(WeaponArtBone bone, Key... keys) {
        tracks.put(bone, List.of(keys));
        return this;
    }

    public WeaponArtClip shift(WeaponArtBone bone, ShiftKey... keys) {
        if (bone.isArm()) {
            shifts.put(bone, List.of(keys));
        }
        return this;
    }

    public WeaponArtClip noFadeIn() {
        this.fadeIn = false;
        return this;
    }

    public WeaponArtClip noFadeOut() {
        this.fadeOut = false;
        return this;
    }

    public void apply(HumanoidModel<?> model, float tick, int duration, boolean mirrorArms) {
        float fade = 1f;
        if (fadeIn) {
            fade = Math.min(fade, tick / 2f);
        }
        if (fadeOut) {
            fade = Math.min(fade, (duration - tick) / 2f);
        }
        fade = Mth.clamp(fade, 0f, 1f);
        for (Map.Entry<WeaponArtBone, List<Key>> entry : tracks.entrySet()) {
            Key key = sample(entry.getValue(), tick);
            ModelPart part = (mirrorArms ? entry.getKey().mirror() : entry.getKey()).part(model);
            part.xRot = blend(fade, part.xRot, key.xRot());
            part.yRot = blend(fade, part.yRot, key.yRot());
            part.zRot = blend(fade, part.zRot, key.zRot());
        }
        for (Map.Entry<WeaponArtBone, List<ShiftKey>> entry : shifts.entrySet()) {
            WeaponArtBone bone = mirrorArms ? entry.getKey().mirror() : entry.getKey();
            ShiftKey key = sampleShift(entry.getValue(), tick);
            ModelPart part = bone.part(model);
            float side = bone == WeaponArtBone.LEFT_ARM ? -1f : 1f;
            part.x = bone.restX() + side * key.x() * fade;
            part.z = key.z() * fade;
        }
    }

    private static ShiftKey sampleShift(List<ShiftKey> keys, float tick) {
        ShiftKey first = keys.get(0);
        if (tick <= first.tick()) {
            return first;
        }
        for (int i = 1; i < keys.size(); i++) {
            ShiftKey next = keys.get(i);
            if (tick <= next.tick()) {
                ShiftKey prev = keys.get(i - 1);
                float span = next.tick() - prev.tick();
                float f = span <= 0 ? 1 : (tick - prev.tick()) / span;
                f = f * f * (3 - 2 * f);
                return new ShiftKey(tick,
                        Mth.lerp(f, prev.x(), next.x()),
                        Mth.lerp(f, prev.z(), next.z()));
            }
        }
        return keys.get(keys.size() - 1);
    }

    private static float blend(float factor, float from, float to) {
        if (factor >= 1f) {
            return to;
        }
        float delta = Mth.wrapDegrees((to - from) * Mth.RAD_TO_DEG) * Mth.DEG_TO_RAD;
        return from + delta * factor;
    }

    private static Key sample(List<Key> keys, float tick) {
        Key first = keys.get(0);
        if (tick <= first.tick()) {
            return first;
        }
        for (int i = 1; i < keys.size(); i++) {
            Key next = keys.get(i);
            if (tick <= next.tick()) {
                Key prev = keys.get(i - 1);
                float span = next.tick() - prev.tick();
                float f = span <= 0 ? 1 : (tick - prev.tick()) / span;
                f = f * f * (3 - 2 * f);
                return new Key(tick,
                        Mth.lerp(f, prev.xRot(), next.xRot()),
                        Mth.lerp(f, prev.yRot(), next.yRot()),
                        Mth.lerp(f, prev.zRot(), next.zRot()));
            }
        }
        return keys.get(keys.size() - 1);
    }
}
