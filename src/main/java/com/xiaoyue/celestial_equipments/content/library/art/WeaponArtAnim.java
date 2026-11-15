package com.xiaoyue.celestial_equipments.content.library.art;

public enum WeaponArtAnim {
    LIONS_CLAW(22),
    CHARGED_SLASH(12),
    GROUND_SLAM(20),
    QUICKDRAW(10),
    BLOODY_SLASH(12),
    WAR_CRY(28),
    CHARGE_WINDUP(120, true),
    RAPID_THRUST(32);

    private final int duration;
    private final boolean holdWhileUsing;

    WeaponArtAnim(int duration) {
        this(duration, false);
    }

    WeaponArtAnim(int duration, boolean holdWhileUsing) {
        this.duration = duration;
        this.holdWhileUsing = holdWhileUsing;
    }

    public int duration() {
        return duration;
    }

    public boolean holdWhileUsing() {
        return holdWhileUsing;
    }

    public static WeaponArtAnim byId(int id) {
        WeaponArtAnim[] values = values();
        return id >= 0 && id < values.length ? values[id] : null;
    }
}
