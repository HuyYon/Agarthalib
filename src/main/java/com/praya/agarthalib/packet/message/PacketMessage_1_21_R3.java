package com.praya.agarthalib.packet.message;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.handler.HandlerPacket;
import com.praya.agarthalib.utility.JsonUtil;
import core.praya.agarthalib.builder.bridge.MessageActionbar;
import core.praya.agarthalib.builder.bridge.MessageJson;
import core.praya.agarthalib.builder.bridge.MessageTitle;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.*;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_21_R3.CraftServer;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_21_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;

public class PacketMessage_1_21_R3 extends HandlerPacket implements MessageActionbar, MessageJson, MessageTitle {

    public PacketMessage_1_21_R3(final AgarthaLib plugin) {
        super(plugin);
    }

    // Hàm tiện ích để lấy Registry Provider từ Server
    private HolderLookup.Provider getRegistryProvider() {
        return ((CraftServer) Bukkit.getServer()).getServer().registryAccess();
    }

    @Override
    public void packetSendActionbar(final Collection<Player> players, final String message) {
        if (players != null && message != null) {
            // Sửa null thành getRegistryProvider()
            final Component component = Component.Serializer.fromJson("{\"text\": \"" + message + "\"}", getRegistryProvider());
            final ClientboundSetActionBarTextPacket packet = new ClientboundSetActionBarTextPacket(component);

            for (final Player player : players) {
                if (player.isOnline()) ((CraftPlayer) player).getHandle().connection.send(packet);
            }
        }
    }

    @Override
    public void packetSendJson(final Collection<Player> players, final String message) {
        if (players != null && message != null) {
            final String fullChatJson = JsonUtil.getJsonText(message);
            // Sửa null thành getRegistryProvider()
            final Component component = Component.Serializer.fromJson(fullChatJson, getRegistryProvider());
            final ClientboundSystemChatPacket packet = new ClientboundSystemChatPacket(component, false);

            for (final Player player : players) {
                if (player.isOnline()) ((CraftPlayer) player).getHandle().connection.send(packet);
            }
        }
    }

    @Override
    public String packetGetJsonItem(final ItemStack item) {
        if (item != null) {
            final net.minecraft.world.item.ItemStack nmsItemStack = CraftItemStack.asNMSCopy(item);
            // 1.21.4: Item Components cần được serialize sang Tag để làm Hover Event
            // Cách này trả về chuỗi JSON chính xác cho HoverEvent
            return nmsItemStack.getComponents().toString();
        }
        return null;
    }

    @Override
    public final void packetSendTitle(final Collection<Player> players, final String message, final int fadeIn, final int stay, final int fadeOut) {
        if (players != null && message != null) {
            final Component component = Component.Serializer.fromJson("{\"text\": \"" + message + "\"}", getRegistryProvider());

            final ClientboundSetTitlesAnimationPacket timePacket = new ClientboundSetTitlesAnimationPacket(fadeIn, stay, fadeOut);
            final ClientboundSetTitleTextPacket textPacket = new ClientboundSetTitleTextPacket(component);

            for (final Player player : players) {
                if (player.isOnline()) {
                    ((CraftPlayer) player).getHandle().connection.send(timePacket);
                    ((CraftPlayer) player).getHandle().connection.send(textPacket);
                }
            }
        }
    }

    @Override
    public final void packetSendSubtitle(final Collection<Player> players, final String message, final int fadeIn, final int stay, final int fadeOut) {
        if (players != null && message != null) {
            final Component component = Component.Serializer.fromJson("{\"text\": \"" + message + "\"}", getRegistryProvider());

            final ClientboundSetTitlesAnimationPacket timePacket = new ClientboundSetTitlesAnimationPacket(fadeIn, stay, fadeOut);
            final ClientboundSetSubtitleTextPacket textPacket = new ClientboundSetSubtitleTextPacket(component);

            for (final Player player : players) {
                if (player.isOnline()) {
                    ((CraftPlayer) player).getHandle().connection.send(timePacket);
                    ((CraftPlayer) player).getHandle().connection.send(textPacket);
                }
            }
        }
    }
}