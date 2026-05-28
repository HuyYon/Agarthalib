package com.praya.agarthalib.packet.block;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.handler.HandlerPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;

import java.util.Collection;

public class PacketBlock_1_21_R3 extends HandlerPacket implements PacketBlockAnimation {
    public PacketBlock_1_21_R3(final AgarthaLib plugin) {
        super(plugin);
    }

    @Override
    public void blockBreakAnimation(final int id, final Collection<Player> players,
                                    final int x, final int y, final int z, final int stage) {
        if (players != null) {
            BlockPos blockPos = new BlockPos(x, y, z);
            ClientboundBlockDestructionPacket packet =
                    new ClientboundBlockDestructionPacket(id, blockPos, stage);

            for (Player player : players) {
                ServerPlayer serverPlayer = ((CraftPlayer) player).getHandle();
                ServerGamePacketListenerImpl connection = serverPlayer.connection;
                connection.send(packet);
            }
        }
    }
}
