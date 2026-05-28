package com.praya.agarthalib.packet.player;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.AgarthaLibConfig;
import com.praya.agarthalib.handler.HandlerPacket;
import com.praya.agarthalib.utility.PlayerUtil;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.server.level.ServerPlayer;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.Collection;

public class PacketPlayer_1_21_R3 extends HandlerPacket implements PacketPlayerProperties, PacketPlayerVisibility, PacketPlayerCombatPresent, PacketPlayerAbsorption {

    public PacketPlayer_1_21_R3(final AgarthaLib plugin) {
        super(plugin);
    }

    @Override
    public final String getLocale(final Player player) {
        if (player != null) {
            return ((CraftPlayer) player).getHandle().clientInformation().language();
        }
        return this.plugin.getMainConfig().getGeneralLocale();
    }

    @Override
    public final void hideEntity(final Player player, final Entity entity) {
        if (player != null && entity != null) {
            final ClientboundRemoveEntitiesPacket packet = new ClientboundRemoveEntitiesPacket(entity.getEntityId());
            ((CraftPlayer) player).getHandle().connection.send(packet);
        }
    }

    @Override
    public final void hideEntity(final Collection<Player> players, final Entity entity) {
        if (players != null && entity != null) {
            final ClientboundRemoveEntitiesPacket packet = new ClientboundRemoveEntitiesPacket(entity.getEntityId());
            for (final Player player : players) {
                ((CraftPlayer) player).getHandle().connection.send(packet);
            }
        }
    }

    @Override
    public final float getAbsorptionHearts(final Player player) {
        if (player != null) {
            return ((CraftPlayer) player).getHandle().getAbsorptionAmount();
        }
        return 0.0f;
    }

    @Override
    public final void setAbsorptionHearts(final Player player, final float absorptionHearts) {
        if (player != null) {
            ((CraftPlayer) player).getHandle().setAbsorptionAmount(absorptionHearts);
        }
    }

    @Override
    public final float getSwingDuration(final Player player) {
        if (player != null) {
            ServerPlayer entityPlayer = ((CraftPlayer) player).getHandle();
            int haste = entityPlayer.hasEffect(net.minecraft.world.effect.MobEffects.DIG_SPEED) ?
                    entityPlayer.getEffect(net.minecraft.world.effect.MobEffects.DIG_SPEED).getAmplifier() + 1 : 0;
            int fatigue = entityPlayer.hasEffect(net.minecraft.world.effect.MobEffects.DIG_SLOWDOWN) ?
                    entityPlayer.getEffect(net.minecraft.world.effect.MobEffects.DIG_SLOWDOWN).getAmplifier() + 1 : 0;

            int duration = 6;
            if (haste > 0) duration -= haste;
            if (fatigue > 0) duration += fatigue * 2;

            return (float) Math.max(duration, 1);
        }
        return 0.0f;
    }

    @Override
    public final float getSwingProgress(final Player player) {
        if (player != null) {
            return ((CraftPlayer) player).getHandle().getAttackAnim(0.0f);
        }
        return 1.0f;
    }

    @Override
    public final void playSwingOffHand(final Player player) {
        sendAnimationPacket(player, 3);
    }

    @Override
    public final void playSwingMainHand(final Player player) {
        sendAnimationPacket(player, 0);
    }

    private void sendAnimationPacket(Player player, int animationId) {
        final AgarthaLibConfig mainConfig = this.plugin.getMainConfig();
        if (player != null) {
            final Location location = player.getLocation();
            final ServerPlayer entityPlayer = ((CraftPlayer) player).getHandle();
            final ClientboundAnimatePacket packet = new ClientboundAnimatePacket(entityPlayer, animationId);
            final double effectRange = mainConfig.getEffectRange();
            for (final Player viewer : PlayerUtil.getNearbyPlayers(location, effectRange)) {
                ((CraftPlayer) viewer).getHandle().connection.send(packet);
            }
        }
    }
}