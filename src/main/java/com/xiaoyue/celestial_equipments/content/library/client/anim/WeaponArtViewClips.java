package com.xiaoyue.celestial_equipments.content.library.client.anim;

import com.xiaoyue.celestial_equipments.content.library.art.WeaponArtAnim;

import java.util.EnumMap;
import java.util.Map;

public class WeaponArtViewClips {

    private static final Map<WeaponArtAnim, WeaponArtViewClip> CLIPS = new EnumMap<>(WeaponArtAnim.class);

    static {
        CLIPS.put(WeaponArtAnim.LIONS_CLAW, new WeaponArtViewClip(
                k(0, 0, 0, 0, 0, 0, 0),
                k(3, 0.02f, 0.28f, 0.10f, 70, -15, -15),
                k(14, 0.03f, 0.34f, 0.14f, 85, -20, -20),
                k(15, -0.05f, -0.30f, -0.40f, -25, 10, 10),
                k(19, -0.04f, -0.26f, -0.36f, -20, 8, 8),
                k(22, 0, 0, 0, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.CHARGED_SLASH, new WeaponArtViewClip(
                k(0, 0.05f, 0.52f, 0.04f, 75, 55, -50),
                k(0.7f, 0.00f, 0.50f, 0.04f, 75, 71, -51),
                k(1.4f, -0.10f, 0.45f, 0.03f, 75, 96, -53),
                k(2.1f, -0.25f, 0.37f, 0.03f, 75, 127, -55),
                k(2.8f, -0.42f, 0.29f, 0.03f, 75, 158, -57),
                k(3.5f, -0.53f, 0.24f, 0.02f, 75, 185, -59),
                k(4.2f, -0.59f, 0.21f, 0.02f, 75, 205, -61),
                k(4.9f, -0.62f, 0.20f, 0.02f, 75, 215, -62),
                k(6.5f, -0.30f, 0.14f, 0.02f, 30, 140, -40),
                k(9, 0, 0, 0, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.CHARGE_WINDUP, new WeaponArtViewClip(
                k(0, 0, 0, 0, 0, 0, 0),
                k(6, 0.03f, 0.26f, 0.02f, 40, 28, -26),
                k(12, 0.05f, 0.52f, 0.04f, 75, 55, -50),
                k(30, 0.06f, 0.53f, 0.04f, 76, 57, -52),
                k(60, 0.05f, 0.52f, 0.04f, 74, 53, -48),
                k(90, 0.06f, 0.53f, 0.04f, 76, 57, -52),
                k(120, 0.05f, 0.52f, 0.04f, 75, 55, -50)));

        CLIPS.put(WeaponArtAnim.GROUND_SLAM, new WeaponArtViewClip(
                k(0, 0, 0, 0, 0, 0, 0),
                k(4, 0, 0.32f, 0.10f, 75, 0, -10),
                k(13, 0, 0.40f, 0.14f, 90, 0, -15),
                k(14, 0, -0.35f, -0.45f, -35, 0, 10),
                k(18, 0, -0.30f, -0.40f, -30, 0, 8),
                k(20, 0, 0, 0, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.QUICKDRAW, new WeaponArtViewClip(
                k(0, 0, 0, 0, 0, 0, 0),
                k(3, 0.12f, 0.05f, 0.18f, 0, -35, 10),
                k(4, -0.06f, 0.02f, -0.35f, 0, 25, -10),
                k(6, -0.05f, 0.02f, -0.30f, 0, 20, -8),
                k(10, 0, 0, 0, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.BLOODY_SLASH, new WeaponArtViewClip(
                k(0, 0, 0, 0, 0, 0, 0),
                k(3, 0.05f, 0.30f, 0.08f, 70, 25, 35),
                k(5, -0.15f, -0.20f, -0.30f, -20, -20, -35),
                k(8, -0.18f, -0.26f, -0.36f, -30, -25, -45),
                k(12, 0, 0, 0, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.WAR_CRY, new WeaponArtViewClip(
                k(0, 0, 0, 0, 0, 0, 0),
                k(5, 0, 0.35f, 0.10f, 80, 0, -15),
                k(10, 0, 0.38f, 0.12f, 84, 0, -17),
                k(14, 0, 0.36f, 0.11f, 80, 0, -15),
                k(19, 0, 0.38f, 0.12f, 83, 0, -17),
                k(23, 0, 0.36f, 0.11f, 81, 0, -15),
                k(28, 0, 0, 0, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.RAPID_THRUST, new WeaponArtViewClip(
                k(0, 0, 0, 0, 0, 0, 0),
                k(3, 0.10f, -0.04f, 0.16f, -58, -16, 8),
                k(5, 0.10f, -0.04f, 0.16f, -58, -16, 8),
                k(6, 0.02f, 0.00f, 0.02f, -60, -6, 4),
                k(8, -0.22f, 0.02f, -0.42f, -62, 6, -4),
                k(10, -0.22f, 0.02f, -0.42f, -62, 6, -4),
                k(12, 0.10f, -0.04f, 0.16f, -58, -16, 8),
                k(13, 0.10f, -0.04f, 0.16f, -58, -16, 8),
                k(14, 0.02f, 0.00f, 0.02f, -60, -6, 4),
                k(16, -0.22f, 0.02f, -0.42f, -62, 6, -4),
                k(18, -0.22f, 0.02f, -0.42f, -62, 6, -4),
                k(20, 0.10f, -0.04f, 0.16f, -58, -16, 8),
                k(21, 0.10f, -0.04f, 0.16f, -58, -16, 8),
                k(22, 0.02f, 0.00f, 0.02f, -60, -6, 4),
                k(24, -0.22f, 0.02f, -0.42f, -62, 6, -4),
                k(26, -0.22f, 0.02f, -0.42f, -62, 6, -4),
                k(27, 0.04f, 0.00f, 0.04f, -40, -6, 3),
                k(29, 0.02f, 0.00f, 0.00f, -16, -2, 1),
                k(32, 0, 0, 0, 0, 0, 0)));
    }

    public static WeaponArtViewClip get(WeaponArtAnim anim) {
        return CLIPS.get(anim);
    }

    private static WeaponArtViewClip.Key k(float tick, float x, float y, float z, float xRot, float yRot, float zRot) {
        return new WeaponArtViewClip.Key(tick, x, y, z, xRot, yRot, zRot);
    }
}
