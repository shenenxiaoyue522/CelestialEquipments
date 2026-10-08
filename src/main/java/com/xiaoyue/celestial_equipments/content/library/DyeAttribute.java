package com.xiaoyue.celestial_equipments.content.library;

import com.xiaoyue.celestial_core.register.CCAttributes;
import com.xiaoyue.celestial_invoker.invoker.config.ConfigHolderEntry;
import com.xiaoyue.celestial_invoker.invoker.config.value.DoubleConfigEntry;
import dev.xkmc.l2damagetracker.init.L2DamageTracker;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ForgeMod;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public enum DyeAttribute {
    WHITE(DyeColor.WHITE, "armor", () -> Attributes.ARMOR, Operation.MULTIPLY_TOTAL),
    LIGHT_GRAY(DyeColor.LIGHT_GRAY, "armor_toughness", () -> Attributes.ARMOR_TOUGHNESS, Operation.MULTIPLY_TOTAL),
    GRAY(DyeColor.GRAY, "movement_speed", () -> Attributes.MOVEMENT_SPEED, Operation.MULTIPLY_TOTAL),
    BLACK(DyeColor.BLACK, "entity_reach", ForgeMod.ENTITY_REACH, Operation.MULTIPLY_TOTAL),
    PINK(DyeColor.PINK, "max_health", () -> Attributes.MAX_HEALTH, Operation.MULTIPLY_TOTAL),
    RED(DyeColor.RED, "attack_damage", () -> Attributes.ATTACK_DAMAGE, Operation.MULTIPLY_TOTAL),
    ORANGE(DyeColor.ORANGE, "block_reach", ForgeMod.BLOCK_REACH, Operation.MULTIPLY_TOTAL),
    YELLOW(DyeColor.YELLOW, "crit_rate", L2DamageTracker.CRIT_RATE::get, Operation.ADDITION),
    LIME(DyeColor.LIME, "crit_damage", L2DamageTracker.CRIT_DMG::get, Operation.ADDITION),
    GREEN(DyeColor.GREEN, "luck", () -> Attributes.LUCK, Operation.ADDITION),
    LIGHT_BLUE(DyeColor.LIGHT_BLUE, "armor_penetration", CCAttributes.ARMOR_PENETRATION::get, Operation.ADDITION),
    CYAN(DyeColor.CYAN, "mining_speed", null, Operation.MULTIPLY_TOTAL),
    BLUE(DyeColor.BLUE, "attack_speed", () -> Attributes.ATTACK_SPEED, Operation.MULTIPLY_TOTAL),
    MAGENTA(DyeColor.MAGENTA, "regen_rate", CCAttributes.REPLY_POWER::get, Operation.ADDITION),
    BROWN(DyeColor.BROWN, "knockback_resistance", () -> Attributes.KNOCKBACK_RESISTANCE, Operation.ADDITION);

    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry whiteConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge White Dye Bonus", 0.02, 1,
            "Iridescent Badge: Armor bonus granted by each white dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry lightGrayConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Light Gray Dye Bonus", 0.02, 1,
            "Iridescent Badge: Armor toughness bonus granted by each light gray dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry grayConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Gray Dye Bonus", 0.02, 1,
            "Iridescent Badge: Movement speed bonus granted by each gray dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry blackConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Black Dye Bonus", 0.02, 1,
            "Iridescent Badge: Entity reach bonus granted by each black dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry pinkConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Pink Dye Bonus", 0.02, 1,
            "Iridescent Badge: Max health bonus granted by each pink dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry redConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Red Dye Bonus", 0.02, 1,
            "Iridescent Badge: Attack damage bonus granted by each red dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry orangeConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Orange Dye Bonus", 0.02, 1,
            "Iridescent Badge: Block reach bonus granted by each orange dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry yellowConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Yellow Dye Bonus", 0.02, 1,
            "Iridescent Badge: Crit rate bonus granted by each yellow dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry limeConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Lime Dye Bonus", 0.03, 1,
            "Iridescent Badge: Crit damage bonus granted by each lime dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry greenConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Green Dye Bonus", 0.5, 1,
            "Iridescent Badge: Luck bonus granted by each green dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry lightBlueConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Light Blue Dye Bonus", 0.02, 1,
            "Iridescent Badge: Armor penetration bonus granted by each light blue dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry cyanConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Cyan Dye Bonus", 0.02, 1,
            "Iridescent Badge: Mining speed bonus granted by each cyan dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry blueConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Blue Dye Bonus", 0.02, 1,
            "Iridescent Badge: Attack speed bonus granted by each blue dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry magentaConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Magenta Dye Bonus", 0.02, 1,
            "Iridescent Badge: Regen rate bonus granted by each magenta dye");
    @ConfigHolderEntry(category = "iridescentBadge")
    public static final DoubleConfigEntry brownConfig = DoubleConfigEntry.defineFromZero("Iridescent Badge Brown Dye Bonus", 0.02, 1,
            "Iridescent Badge: Knockback resistance bonus granted by each brown dye");

    private final DyeColor color;
    private final String key;
    @Nullable
    private final Supplier<Attribute> attribute;
    private final Operation operation;

    DyeAttribute(DyeColor color, String key, @Nullable Supplier<Attribute> attribute, Operation operation) {
        this.color = color;
        this.key = key;
        this.attribute = attribute;
        this.operation = operation;
    }

    public DyeColor getColor() {
        return color;
    }

    public String getKey() {
        return key;
    }

    @Nullable
    public Attribute getAttribute() {
        return attribute == null ? null : attribute.get();
    }

    public Operation getOperation() {
        return operation;
    }

    public DoubleConfigEntry getConfig() {
        return switch (this) {
            case WHITE -> whiteConfig;
            case LIGHT_GRAY -> lightGrayConfig;
            case GRAY -> grayConfig;
            case BLACK -> blackConfig;
            case PINK -> pinkConfig;
            case RED -> redConfig;
            case ORANGE -> orangeConfig;
            case YELLOW -> yellowConfig;
            case LIME -> limeConfig;
            case GREEN -> greenConfig;
            case LIGHT_BLUE -> lightBlueConfig;
            case CYAN -> cyanConfig;
            case BLUE -> blueConfig;
            case MAGENTA -> magentaConfig;
            case BROWN -> brownConfig;
        };
    }

    public double getValue() {
        return getConfig().get();
    }

    public double value(int count) {
        return getValue() * count;
    }

    public double multiplier(int count) {
        return 1 + value(count);
    }

    public static DyeAttribute byColor(DyeColor color) {
        for (DyeAttribute entry : values()) {
            if (entry.color == color) return entry;
        }
        return null;
    }

    @Nullable
    public static DyeAttribute byStack(ItemStack stack) {
        if (stack.getItem() instanceof DyeItem dye) {
            return byColor(dye.getDyeColor());
        }
        return null;
    }
}
