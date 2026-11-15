package com.xiaoyue.celestial_equipments.content.library.client.anim;

import com.xiaoyue.celestial_equipments.content.library.art.WeaponArtAnim;

import java.util.EnumMap;
import java.util.Map;

public class WeaponArtClips {

    private static final Map<WeaponArtAnim, WeaponArtClip> CLIPS = new EnumMap<>(WeaponArtAnim.class);

    static {
        CLIPS.put(WeaponArtAnim.LIONS_CLAW, new WeaponArtClip()
                .track(WeaponArtBone.RIGHT_ARM,
                        k(0, 0, 0, 0), k(3, -2.65f, 0, -0.25f), k(8, -2.8f, 0, -0.3f),
                        k(14, -2.85f, 0, -0.3f), k(15, -0.55f, 0, 0.15f),
                        k(19, -0.5f, 0, 0.15f), k(22, 0, 0, 0))
                .track(WeaponArtBone.LEFT_ARM,
                        k(0, 0, 0, 0), k(3, -1.3f, 0, 0.5f), k(8, -1.45f, 0, 0.6f),
                        k(14, -1.5f, 0, 0.6f), k(15, -0.3f, 0, 0.3f),
                        k(19, -0.25f, 0, 0.3f), k(22, 0, 0, 0))
                .track(WeaponArtBone.BODY,
                        k(0, 0, 0, 0), k(3, 0, -0.2f, 0), k(8, 0, -0.25f, 0),
                        k(14, 0, -0.25f, 0), k(15, 0, 0.1f, 0),
                        k(19, 0, 0.1f, 0), k(22, 0, 0, 0))
                .track(WeaponArtBone.HEAD,
                        k(0, 0, 0, 0), k(3, -0.2f, 0.15f, 0), k(8, -0.25f, 0.15f, 0),
                        k(14, -0.25f, 0.15f, 0), k(15, 0.3f, 0, 0),
                        k(19, 0.25f, 0, 0), k(22, 0, 0, 0))
                .track(WeaponArtBone.RIGHT_LEG,
                        k(0, 0, 0, 0), k(3, -0.45f, 0, 0), k(8, -0.5f, 0, 0),
                        k(14, -0.5f, 0, 0), k(15, 0.35f, 0, 0),
                        k(19, 0.3f, 0, 0), k(22, 0, 0, 0))
                .track(WeaponArtBone.LEFT_LEG,
                        k(0, 0, 0, 0), k(3, 0.35f, 0, 0), k(8, 0.4f, 0, 0),
                        k(14, 0.4f, 0, 0), k(15, -0.3f, 0, 0),
                        k(19, -0.25f, 0, 0), k(22, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.CHARGED_SLASH, new WeaponArtClip().noFadeIn()
                .track(WeaponArtBone.RIGHT_ARM,
                        k(0, -2.8862f, -0.5776f, -0.9922f), k(2, -2.2872f, -0.6152f, -1.3732f),
                        k(4, -1.7519f, -0.4590f, -1.7644f), k(6, -1.3126f, -0.0884f, -2.1216f),
                        k(8, -1.0541f, 0.4023f, -2.4478f), k(10, -1.0123f, 0.5808f, -2.5827f),
                        k(11, -1.0251f, 0.8436f, -2.8590f), k(12, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.CHARGE_WINDUP, new WeaponArtClip().noFadeOut()
                .track(WeaponArtBone.RIGHT_ARM,
                        k(0, 0, 0, 0), k(6, -1.4431f, -0.2888f, -0.4961f),
                        k(12, -2.8862f, -0.5776f, -0.9922f),
                        k(30, -2.8662f, -0.5776f, -0.9922f), k(60, -2.8862f, -0.5776f, -0.9922f),
                        k(90, -2.8662f, -0.5776f, -0.9922f), k(120, -2.8862f, -0.5776f, -0.9922f)));

        CLIPS.put(WeaponArtAnim.GROUND_SLAM, new WeaponArtClip()
                .track(WeaponArtBone.RIGHT_ARM,
                        k(0, 0, 0, 0), k(4, -2.6f, -0.8f, -0.2f), k(10, -2.66f, -0.8f, -0.17f),
                        k(13, -2.6f, -0.8f, -0.2f), k(14, 0.6f, -0.8f, 0.2f),
                        k(18, 0.55f, -0.8f, 0.2f), k(20, 0, 0, 0))
                .track(WeaponArtBone.LEFT_ARM,
                        k(0, 0, 0, 0), k(4, -2.6f, 0.8f, 0.2f), k(10, -2.66f, 0.8f, 0.17f),
                        k(13, -2.6f, 0.8f, 0.2f), k(14, 0.6f, 0.8f, -0.2f),
                        k(18, 0.55f, 0.8f, -0.2f), k(20, 0, 0, 0))
                .track(WeaponArtBone.HEAD,
                        k(0, 0, 0, 0), k(4, -0.35f, 0, 0), k(13, -0.38f, 0, 0),
                        k(14, 0.42f, 0, 0), k(20, 0, 0, 0))
                .track(WeaponArtBone.RIGHT_LEG,
                        k(0, 0, 0, 0), k(4, -0.45f, 0, 0), k(13, -0.5f, 0, 0),
                        k(14, 0.3f, 0, 0), k(18, 0.25f, 0, 0), k(20, 0, 0, 0))
                .track(WeaponArtBone.LEFT_LEG,
                        k(0, 0, 0, 0), k(4, 0.35f, 0, 0), k(13, 0.4f, 0, 0),
                        k(14, -0.25f, 0, 0), k(20, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.QUICKDRAW, new WeaponArtClip()
                .track(WeaponArtBone.RIGHT_ARM,
                        k(0, 0, 0, 0), k(3, -1.25f, -0.7f, 0.2f), k(4, -1.6f, 0.15f, 0),
                        k(6, -1.55f, 0.1f, 0), k(10, 0, 0, 0))
                .track(WeaponArtBone.LEFT_ARM,
                        k(0, 0, 0, 0), k(3, 0.35f, 0.3f, -0.2f), k(4, 0.5f, -0.3f, -0.4f),
                        k(10, 0, 0, 0))
                .track(WeaponArtBone.BODY,
                        k(0, 0, 0, 0), k(3, 0, -0.25f, 0), k(4, 0, 0.2f, 0),
                        k(7, 0, 0.2f, 0), k(10, 0, 0, 0))
                .track(WeaponArtBone.HEAD,
                        k(0, 0, 0, 0), k(3, 0, -0.2f, 0), k(4, 0, 0.15f, 0), k(10, 0, 0, 0))
                .track(WeaponArtBone.RIGHT_LEG,
                        k(0, 0, 0, 0), k(3, -0.35f, 0, 0), k(4, 0.3f, 0, 0), k(10, 0, 0, 0))
                .track(WeaponArtBone.LEFT_LEG,
                        k(0, 0, 0, 0), k(3, 0.3f, 0, 0), k(4, -0.25f, 0, 0), k(10, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.BLOODY_SLASH, new WeaponArtClip()
                .track(WeaponArtBone.RIGHT_ARM,
                        k(0, 0, 0, 0), k(3, -2.0f, 0, -0.75f), k(5, 0.45f, 0, 0.75f),
                        k(8, 0.75f, 0, 0.95f), k(12, 0, 0, 0))
                .track(WeaponArtBone.LEFT_ARM,
                        k(0, 0, 0, 0), k(3, -0.9f, 0, -0.4f), k(5, -0.2f, 0, 0.3f),
                        k(12, 0, 0, 0))
                .track(WeaponArtBone.BODY,
                        k(0, 0, 0, 0), k(3, 0, -0.3f, 0), k(5, 0, 0.3f, 0),
                        k(8, 0, 0.25f, 0), k(12, 0, 0, 0))
                .track(WeaponArtBone.HEAD,
                        k(0, 0, 0, 0), k(3, -0.15f, -0.15f, 0), k(5, 0.2f, 0.15f, 0),
                        k(12, 0, 0, 0))
                .track(WeaponArtBone.RIGHT_LEG,
                        k(0, 0, 0, 0), k(3, -0.3f, 0, 0), k(5, 0.25f, 0, 0), k(12, 0, 0, 0))
                .track(WeaponArtBone.LEFT_LEG,
                        k(0, 0, 0, 0), k(3, 0.25f, 0, 0), k(5, -0.2f, 0, 0), k(12, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.WAR_CRY, new WeaponArtClip()
                .track(WeaponArtBone.RIGHT_ARM,
                        k(0, 0, 0, 0), k(5, -2.7f, 0, 0.3f), k(10, -2.62f, 0, 0.34f),
                        k(14, -2.72f, 0, 0.28f), k(19, -2.6f, 0, 0.32f), k(23, -2.7f, 0, 0.3f),
                        k(28, 0, 0, 0))
                .track(WeaponArtBone.LEFT_ARM,
                        k(0, 0, 0, 0), k(5, -2.7f, 0, -0.3f), k(10, -2.62f, 0, -0.34f),
                        k(14, -2.72f, 0, -0.28f), k(19, -2.6f, 0, -0.32f), k(23, -2.7f, 0, -0.3f),
                        k(28, 0, 0, 0))
                .track(WeaponArtBone.HEAD,
                        k(0, 0, 0, 0), k(5, -0.35f, 0, 0), k(12, -0.3f, 0, 0),
                        k(23, -0.35f, 0, 0), k(28, 0, 0, 0)));

        CLIPS.put(WeaponArtAnim.RAPID_THRUST, new WeaponArtClip()
                .track(WeaponArtBone.RIGHT_ARM,
                        k(0, 0, 0, 0),
                        k(3, -0.16f, 0.45f, 0.10f), k(5, -0.16f, 0.45f, 0.10f),
                        k(6, -0.55f, 0.12f, 0f),
                        k(8, -0.93f, -0.16f, -0.10f), k(10, -0.93f, -0.16f, -0.10f),
                        k(12, -0.16f, 0.45f, 0.10f), k(13, -0.16f, 0.45f, 0.10f),
                        k(14, -0.55f, 0.12f, 0f),
                        k(16, -0.93f, -0.16f, -0.10f), k(18, -0.93f, -0.16f, -0.10f),
                        k(20, -0.16f, 0.45f, 0.10f), k(21, -0.16f, 0.45f, 0.10f),
                        k(22, -0.55f, 0.12f, 0f),
                        k(24, -0.93f, -0.16f, -0.10f), k(26, -0.93f, -0.16f, -0.10f),
                        k(27, -0.12f, 0.28f, 0.06f), k(29, -0.05f, 0.10f, 0.02f),
                        k(32, 0, 0, 0))
                .shift(WeaponArtBone.RIGHT_ARM,
                        s(0, 0, 0),
                        s(3, 0.5f, 1.6f), s(5, 0.5f, 1.6f),
                        s(6, 0.15f, 0.1f),
                        s(8, -0.2f, -1.8f), s(10, -0.2f, -1.8f),
                        s(12, 0.5f, 1.6f), s(13, 0.5f, 1.6f),
                        s(14, 0.15f, 0.1f),
                        s(16, -0.2f, -1.8f), s(18, -0.2f, -1.8f),
                        s(20, 0.5f, 1.6f), s(21, 0.5f, 1.6f),
                        s(22, 0.15f, 0.1f),
                        s(24, -0.2f, -1.8f), s(26, -0.2f, -1.8f),
                        s(27, 0.3f, 1.0f), s(29, 0.1f, 0.3f),
                        s(32, 0, 0))
                .track(WeaponArtBone.LEFT_ARM,
                        k(0, 0, 0, 0),
                        k(3, 0.10f, 0.06f, 0.08f), k(5, 0.10f, 0.06f, 0.08f),
                        k(6, 0.18f, 0f, 0.04f),
                        k(8, 0.32f, -0.12f, -0.04f), k(10, 0.32f, -0.12f, -0.04f),
                        k(12, 0.10f, 0.06f, 0.08f), k(13, 0.10f, 0.06f, 0.08f),
                        k(14, 0.18f, 0f, 0.04f),
                        k(16, 0.32f, -0.12f, -0.04f), k(18, 0.32f, -0.12f, -0.04f),
                        k(20, 0.10f, 0.06f, 0.08f), k(21, 0.10f, 0.06f, 0.08f),
                        k(22, 0.18f, 0f, 0.04f),
                        k(24, 0.32f, -0.12f, -0.04f), k(26, 0.32f, -0.12f, -0.04f),
                        k(27, 0.14f, 0.02f, 0.05f), k(29, 0.08f, 0.01f, 0.03f),
                        k(32, 0, 0, 0))
                .track(WeaponArtBone.BODY,
                        k(0, 0, 0, 0),
                        k(3, 0, 0.18f, 0), k(5, 0, 0.18f, 0),
                        k(6, 0, 0.05f, 0),
                        k(8, 0, -0.16f, 0), k(10, 0, -0.16f, 0),
                        k(12, 0, 0.18f, 0), k(13, 0, 0.18f, 0),
                        k(14, 0, 0.05f, 0),
                        k(16, 0, -0.16f, 0), k(18, 0, -0.16f, 0),
                        k(20, 0, 0.18f, 0), k(21, 0, 0.18f, 0),
                        k(22, 0, 0.05f, 0),
                        k(24, 0, -0.16f, 0), k(26, 0, -0.16f, 0),
                        k(27, 0, 0.10f, 0), k(29, 0, 0.04f, 0),
                        k(32, 0, 0, 0))
                .track(WeaponArtBone.HEAD,
                        k(0, 0, 0, 0),
                        k(3, 0, -0.10f, 0), k(5, 0, -0.10f, 0),
                        k(6, 0, -0.04f, 0),
                        k(8, 0.04f, 0.08f, 0), k(10, 0.04f, 0.08f, 0),
                        k(12, 0, -0.10f, 0), k(13, 0, -0.10f, 0),
                        k(14, 0, -0.04f, 0),
                        k(16, 0.04f, 0.08f, 0), k(18, 0.04f, 0.08f, 0),
                        k(20, 0, -0.10f, 0), k(21, 0, -0.10f, 0),
                        k(22, 0, -0.04f, 0),
                        k(24, 0.04f, 0.08f, 0), k(26, 0.04f, 0.08f, 0),
                        k(27, 0.02f, -0.05f, 0), k(29, 0, -0.02f, 0),
                        k(32, 0, 0, 0)));
    }

    public static WeaponArtClip get(WeaponArtAnim anim) {
        return CLIPS.get(anim);
    }

    private static WeaponArtClip.Key k(float tick, float xRot, float yRot, float zRot) {
        return new WeaponArtClip.Key(tick, xRot, yRot, zRot);
    }

    private static WeaponArtClip.ShiftKey s(float tick, float x, float z) {
        return new WeaponArtClip.ShiftKey(tick, x, z);
    }
}
