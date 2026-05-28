package com.praya.agarthalib.packet.livingentity;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.handler.HandlerPacket;
import core.praya.agarthalib.builder.bridge.LivingEntityTools;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;

public class PacketLivingEntity_1_21_R3 extends HandlerPacket implements LivingEntityTools {

    public PacketLivingEntity_1_21_R3(final AgarthaLib plugin) {
        super(plugin);
    }

    @Override
    public boolean isLivingEntity(final Entity entity) {
        return entity instanceof LivingEntity;
    }

    @Override
    public boolean isLivingEntity(final EntityType type) {
        if (type == null || type == EntityType.UNKNOWN) {
            return false;
        }
        if (type == EntityType.ARMOR_STAND || type == EntityType.AREA_EFFECT_CLOUD) {
            return false;
        }

        return type.isAlive();
    }
}