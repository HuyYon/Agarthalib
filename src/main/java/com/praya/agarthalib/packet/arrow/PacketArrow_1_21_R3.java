package com.praya.agarthalib.packet.arrow;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.handler.HandlerPacket;
import com.praya.agarthalib.utility.EquipmentUtil;
import com.praya.agarthalib.utility.ItemFlagUtil;
import com.praya.agarthalib.utility.MathUtil;
import com.praya.agarthalib.utility.PotionUtil;
import core.praya.agarthalib.enums.branch.MaterialEnum;
import org.bukkit.Color;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionType;

public class PacketArrow_1_21_R3 extends HandlerPacket implements PacketArrowNormal, PacketArrowModification {

    public PacketArrow_1_21_R3(final AgarthaLib plugin) {
        super(plugin);
    }

    @Override
    public ItemStack createNormalArrow() {
        return EquipmentUtil.createItem(MaterialEnum.ARROW);
    }

    @Override
    public ItemStack createTippedArrow(final Color color) {
        final ItemStack arrow = EquipmentUtil.createItem(MaterialEnum.TIPPED_ARROW);
        if (color != null) {
            final PotionMeta meta = (PotionMeta) arrow.getItemMeta();
            if (meta != null) {
                // 1.21: Lấy PotionType từ màu sắc (logic từ PotionUtil của bạn)
                final PotionType potionType = PotionUtil.getPotionTypeByColor(color);

                // THAY ĐỔI QUAN TRỌNG: 
                // Không dùng new PotionData nữa, dùng setBasePotionType trực tiếp
                meta.setBasePotionType(potionType);

                // Đặt màu sắc trực tiếp cho mũi tên
                meta.setColor(color);

                meta.clearCustomEffects();

                // ItemFlag HIDE_ADDITIONAL_TOOLTIP đã được bạn cập nhật từ lỗi trước
                meta.addItemFlags(ItemFlag.HIDE_ADDITIONAL_TOOLTIP);

                arrow.setItemMeta(meta);
            }
        }
        return arrow;
    }

    @Override
    public ItemStack createTippedArrow(int red, int green, int blue) {
        // Giới hạn giá trị màu sắc
        red = MathUtil.limitInteger(red, 0, 255);
        green = MathUtil.limitInteger(green, 0, 255);
        blue = MathUtil.limitInteger(blue, 0, 255);

        final Color color = Color.fromRGB(red, green, blue);
        return this.createTippedArrow(color);
    }

    @Override
    public ItemStack createSpectralArrow() {
        return EquipmentUtil.createItem(MaterialEnum.SPECTRAL_ARROW);
    }
}