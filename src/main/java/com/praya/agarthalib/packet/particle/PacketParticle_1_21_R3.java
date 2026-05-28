package com.praya.agarthalib.packet.particle;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.handler.HandlerPacket;
import core.praya.agarthalib.builder.bridge.ParticleTools;
import core.praya.agarthalib.enums.branch.MaterialEnum;
import core.praya.agarthalib.enums.branch.ParticleEnum;
import net.minecraft.core.particles.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.bukkit.craftbukkit.v1_21_R3.block.data.CraftBlockData;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_21_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;
import java.util.Optional;

public class PacketParticle_1_21_R3 extends HandlerPacket implements ParticleTools {

    public PacketParticle_1_21_R3(final AgarthaLib plugin) {
        super(plugin);
    }

    @Override
    public void packetPlayParticle(final Collection<Player> players, final ParticleEnum particleEnum,
                                   final Location location, final int count,
                                   final float offsetX, final float offsetY, final float offsetZ,
                                   final float extra, final Object data) {
        if (players != null && particleEnum != null && location != null) {
            org.bukkit.Particle bukkitParticle;
            try {
                bukkitParticle = org.bukkit.Particle.valueOf(particleEnum.name());
            } catch (IllegalArgumentException e) {
                bukkitParticle = org.bukkit.Particle.valueOf(particleEnum.getMinecraftKey().toUpperCase().replace("MINECRAFT:", ""));
            }
            for (final Player player : players) {
                if (player != null && player.isOnline()) {
                    player.spawnParticle(bukkitParticle, location, count, offsetX, offsetY, offsetZ, extra, data);
                }
            }
        }
    }

    @Override
    public void packetPlayParticle(final Collection<Player> players, final ParticleEnum particleEnum,
                                   final Location location, final int count,
                                   final double offsetX, final double offsetY, final double offsetZ,
                                   final int id, final float extra) {
        this.packetPlayParticle(players, particleEnum, location, count,
                (float) offsetX, (float) offsetY, (float) offsetZ, extra, null);
    }

    @SuppressWarnings("unchecked")
    private ParticleOptions getParticleParam(final ParticleEnum particleEnum, final Object data) {
        if (particleEnum == null) return null;
        ResourceLocation resourceLocation = ResourceLocation.parse(particleEnum.getMinecraftKey());
        Optional<ParticleType<?>> particleTypeOpt = (Optional<ParticleType<?>>) BuiltInRegistries.PARTICLE_TYPE.getOptional(resourceLocation);
        if (!particleTypeOpt.isPresent()) return null;
        ParticleType<?> particleType = particleTypeOpt.get();
        if (data != null) {
            Class<?> dataType = particleEnum.getDataType();
            if (dataType.equals(ItemStack.class) && data instanceof ItemStack) {
                return new ItemParticleOption((ParticleType<ItemParticleOption>) particleType,
                        CraftItemStack.asNMSCopy((ItemStack) data));
            }
            if (dataType.equals(MaterialEnum.class) && data instanceof MaterialEnum) {
                Material material = ((MaterialEnum) data).getMaterial();
                if (material.isBlock()) {
                    BlockData blockData = Bukkit.createBlockData(material);
                    return new BlockParticleOption((ParticleType<BlockParticleOption>) particleType,
                            ((CraftBlockData) blockData).getState());
                }
            }
            if (dataType.equals(ParticleEnum.DustOptions.class) && data instanceof ParticleEnum.DustOptions) {
                ParticleEnum.DustOptions dustOptions = (ParticleEnum.DustOptions) data;
                Color color = dustOptions.getColor();

                int packedRGB = (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();

                return new DustParticleOptions(packedRGB, dustOptions.getSize());
            }
        }

        if (particleType instanceof SimpleParticleType) {
            return (SimpleParticleType) particleType;
        }

        return null;
    }
}