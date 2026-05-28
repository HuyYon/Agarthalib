package com.praya.agarthalib.utility;

import org.bukkit.entity.EntityType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffectType;
import core.praya.agarthalib.enums.branch.PotionTypeEnum;
import org.bukkit.Color;
import org.bukkit.potion.PotionType;

public class PotionUtil {

    public static PotionType getPotionTypeByOriginalName(final String potion) {
        if (potion != null) {
            for (PotionType key : PotionType.values()) {
                if (key.name().equalsIgnoreCase(potion)) {
                    return key;
                }
            }
        }
        return null;
    }

    public static PotionType getPotionTypeByColor(final Color color) {
        if (color != null) {
            int red = color.getRed();
            int green = color.getGreen();
            int blue = color.getBlue();
            PotionType potionType = PotionType.WATER;
            double lastDif = -1.0;
            for (PotionTypeEnum key : PotionTypeEnum.values()) {
                PotionType potion = key.getPotionType();
                if (potion != null) {
                    Color keyColor = key.getColor();
                    double difRed = Math.abs(red - keyColor.getRed());
                    double difGreen = Math.abs(green - keyColor.getGreen());
                    double difBlue = Math.abs(blue - keyColor.getBlue());
                    double dif = difRed + difGreen + difBlue;
                    if (lastDif == -1.0 || dif < lastDif) {
                        potionType = potion;
                        lastDif = dif;
                    }
                }
            }
            return potionType;
        }
        return null;
    }

    public static PotionEffectType getPotionEffectType(final String key) {
        if (key == null) {
            return null;
        }
        // getById đã bị xoá, chỉ dùng getByName
        return PotionEffectType.getByName(key.toUpperCase());
    }

    public static PotionEffectType getPoisonType(final LivingEntity victims) {
        if (victims == null) {
            return null;
        }
        EntityType type = victims.getType();
        switch (type) {
            case ZOMBIE:
            case ZOMBIFIED_PIGLIN:
            case WITHER:
            case SKELETON:
            case SPIDER:
            case CAVE_SPIDER:
                return PotionEffectType.WITHER;
            default:
                return PotionEffectType.POISON;
        }
    }

    public static PotionEffect createPotion(final PotionEffectType potion, final int duration) {
        return createPotion(potion, duration, 1, false, false);
    }

    public static PotionEffect createPotion(final PotionEffectType potion, final int duration, final int grade) {
        return createPotion(potion, duration, grade, false, false);
    }

    public static PotionEffect createPotion(final PotionEffectType potion, final int duration,
                                            final int grade, final boolean ambient, final boolean particles) {
        return (potion != null)
                ? new PotionEffect(potion, duration, grade - 1, ambient, particles)
                : null;
    }
}
