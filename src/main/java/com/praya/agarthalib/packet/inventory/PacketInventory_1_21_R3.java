package com.praya.agarthalib.packet.inventory;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.handler.HandlerPacket;
import core.praya.agarthalib.builder.bridge.WindowTools;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftPlayer;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;

public class PacketInventory_1_21_R3 extends HandlerPacket implements WindowTools {
    public PacketInventory_1_21_R3(final AgarthaLib plugin) {
        super(plugin);
    }

    @Override
    public void setTitleWindow(final Player player, final String title) {
        if (player != null && title != null) {
            InventoryView view = player.getOpenInventory();
            Inventory topInventory = view.getTopInventory();

            ServerPlayer serverPlayer = ((CraftPlayer) player).getHandle();
            AbstractContainerMenu container = serverPlayer.containerMenu;

            int id = container.containerId;
            int size = topInventory.getSize();

            Component chatMessage = Component.literal(title);
            ServerGamePacketListenerImpl connection = serverPlayer.connection;

            // Example: using GENERIC_9x6, adjust depending on inventory size
            ClientboundOpenScreenPacket packet =
                    new ClientboundOpenScreenPacket(id, MenuType.GENERIC_9x6, chatMessage);

            connection.send(packet);
            serverPlayer.initMenu(container);
        }
    }

    @Override
    public void setTitleWindow(final Inventory inventory, final String title) {
        if (inventory != null && title != null) {
            for (HumanEntity human : inventory.getViewers()) {
                if (human instanceof Player) {
                    Player player = (Player) human;
                    this.setTitleWindow(player, title);
                }
            }
        }
    }
}
