package com.xiaoyue.celestial_equipments.content.library.client.anim;

import net.minecraft.util.Mth;

import java.util.List;

public class WeaponArtViewClip {

    public record Key(float tick, float x, float y, float z, float xRot, float yRot, float zRot) {
    }

    private final List<Key> keys;

    public WeaponArtViewClip(Key... keys) {
        this.keys = List.of(keys);
    }

    public Key sample(float tick) {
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
                        Mth.lerp(f, prev.x(), next.x()),
                        Mth.lerp(f, prev.y(), next.y()),
                        Mth.lerp(f, prev.z(), next.z()),
                        Mth.lerp(f, prev.xRot(), next.xRot()),
                        Mth.lerp(f, prev.yRot(), next.yRot()),
                        Mth.lerp(f, prev.zRot(), next.zRot()));
            }
        }
        return keys.get(keys.size() - 1);
    }
}
