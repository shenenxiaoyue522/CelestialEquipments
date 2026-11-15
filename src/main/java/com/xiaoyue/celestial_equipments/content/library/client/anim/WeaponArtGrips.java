package com.xiaoyue.celestial_equipments.content.library.client.anim;

import com.xiaoyue.celestial_equipments.content.library.art.WeaponArtAnim;
import net.minecraft.util.Mth;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class WeaponArtGrips {

    public record Key(float tick, float degrees) {
    }

    private static final Map<WeaponArtAnim, List<Key>> GRIPS = new EnumMap<>(WeaponArtAnim.class);

    static {
        GRIPS.put(WeaponArtAnim.RAPID_THRUST, List.of(
                k(0, 0), k(3, 15), k(5, 15), k(6, 25),
                k(8, 38), k(10, 38),
                k(12, 15), k(13, 15), k(14, 25),
                k(16, 38), k(18, 38),
                k(20, 15), k(21, 15), k(22, 25),
                k(24, 38), k(26, 38),
                k(27, 20), k(29, 8), k(32, 0)));
    }

    public static float offset(WeaponArtAnim anim, float tick) {
        List<Key> keys = GRIPS.get(anim);
        return keys == null ? 0 : sample(keys, tick);
    }

    private static float sample(List<Key> keys, float tick) {
        Key first = keys.get(0);
        if (tick <= first.tick()) {
            return first.degrees();
        }
        for (int i = 1; i < keys.size(); i++) {
            Key next = keys.get(i);
            if (tick <= next.tick()) {
                Key prev = keys.get(i - 1);
                float span = next.tick() - prev.tick();
                float f = span <= 0 ? 1 : (tick - prev.tick()) / span;
                f = f * f * (3 - 2 * f);
                return Mth.lerp(f, prev.degrees(), next.degrees());
            }
        }
        return keys.get(keys.size() - 1).degrees();
    }

    private static Key k(float tick, float degrees) {
        return new Key(tick, degrees);
    }
}
