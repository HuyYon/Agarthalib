package com.praya.agarthalib.packet.server;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.handler.HandlerPacket;
import com.praya.agarthalib.utility.MathUtil;
import core.praya.agarthalib.builder.bridge.ServerTools;
import net.minecraft.server.MinecraftServer;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_21_R3.CraftServer;

public class PacketServer_1_21_R3 extends HandlerPacket implements ServerTools {

    public PacketServer_1_21_R3(final AgarthaLib plugin) {
        super(plugin);
    }

    @Override
    public double getTPS() {
        final MinecraftServer server = ((CraftServer) Bukkit.getServer()).getServer();
        final double tps = MathUtil.roundNumber(server.recentTps[0], 2);
        return MathUtil.limitDouble(tps, 0.0, 20.0);
    }
}