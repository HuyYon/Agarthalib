package com.praya.agarthalib.utility;

import core.praya.agarthalib.bridge.unity.Bridge;
import core.praya.agarthalib.enums.main.ServerType;
import core.praya.agarthalib.enums.main.VersionNMS;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class ServerUtil {
    private static final VersionNMS VERSION_NMS;
    private static final ServerType SERVER_TYPE;

    static {
        VERSION_NMS = initVersionNMS();
        SERVER_TYPE = ServerType.getServerType();
    }

    private static VersionNMS initVersionNMS() {
        String textVersion = getTextVersionNMS();
        VersionNMS version = VersionNMS.getVersionNMS(textVersion);
        if (version == null) {
            String bukkitVersion = Bukkit.getServer().getBukkitVersion();
            if (bukkitVersion.contains("1.21.4") || bukkitVersion.contains("1.21.3")) {
                return VersionNMS.V1_21_R3;
            }
            return VersionNMS.V1_21_R3;
        }
        return version;
    }

    public static final VersionNMS getVersionNMS() {
        return ServerUtil.VERSION_NMS;
    }

    public static final ServerType getServerType() {
        return ServerUtil.SERVER_TYPE;
    }

    public static final String getTextVersionNMS() {
        try {
            return Bukkit.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean isLegacy() {
        if (getVersionNMS() == null) return false;
        return getVersionNMS().ordinal() < VersionNMS.V1_21_R3.ordinal();
    }

    public static final boolean isCompatible(final VersionNMS minReq) {
        // Mặc định max là phiên bản cao nhất hiện tại (1.21.4)
        return isCompatible(minReq, VersionNMS.V1_21_R3);
    }

    public static final boolean isCompatible(final VersionNMS minReq, final VersionNMS maxReq) {
        if (getVersionNMS() == null) return true;

        final int ordinalMin = (minReq != null) ? minReq.ordinal() : 0;
        final int ordinalMax = (maxReq != null) ? maxReq.ordinal() : VersionNMS.V1_21_R3.ordinal();
        final int ordinalValue = getVersionNMS().ordinal();

        return ordinalValue >= ordinalMin && ordinalValue <= ordinalMax;
    }

    public static final String getName() { return Bukkit.getName(); }
    public static final String getVersion() { return Bukkit.getVersion(); }
    public static final long getFreeRam() { return Runtime.getRuntime().freeMemory() / 1048576L; }
    public static final long getMaxRam() { return Runtime.getRuntime().maxMemory() / 1048576L; }
    public static final long getUsedRam() { return getMaxRam() - getFreeRam(); }

    public static final String getIP() {
        try { return InetAddress.getLocalHost().getHostAddress(); }
        catch (UnknownHostException e) { return "Local"; }
    }

    public static final double getTPS() {
        if (Bridge.getBridgeServer() == null) return 20.0;
        return Bridge.getBridgeServer().getTPS();
    }

    public static final boolean isEnable(final Plugin plugin) { return Bukkit.getPluginManager().isPluginEnabled(plugin); }
}