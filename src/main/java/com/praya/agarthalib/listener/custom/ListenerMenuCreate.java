package com.praya.agarthalib.listener.custom;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.event.MenuCreateEvent;
import com.praya.agarthalib.handler.HandlerListener;
import com.praya.agarthalib.task.TaskMenuItem;
import com.praya.agarthalib.task.TaskMenuTitle;
import com.praya.agarthalib.utility.EquipmentUtil;
import core.praya.agarthalib.builder.item.Item;
import core.praya.agarthalib.builder.item.ItemList;
import core.praya.agarthalib.builder.item.ItemSingle;
import core.praya.agarthalib.builder.menu.Menu;
import core.praya.agarthalib.builder.menu.MenuGUI;
import core.praya.agarthalib.builder.menu.MenuProperties;
import core.praya.agarthalib.builder.menu.MenuSlot;
import core.praya.agarthalib.builder.text.Text;
import core.praya.agarthalib.builder.text.TextList;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Collection;

public class ListenerMenuCreate extends HandlerListener implements Listener {
    public ListenerMenuCreate(final AgarthaLib plugin) {
        super(plugin);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void menuCreateEvent(final MenuCreateEvent event) {
        final Menu menu = event.getMenu();
        if (!(menu instanceof MenuGUI)) {
            return;
        }

        final MenuGUI menuGUI = (MenuGUI) menu;
        final MenuProperties properties = menuGUI.getProperties();
        final Inventory inventory = menuGUI.getInventory();
        final Player owner = menuGUI.getOwner();

        // 1. Xử lý Title động (Animation)
        final Text title = properties.getTitle();
        if (title instanceof TextList) {
            final TaskMenuTitle taskMenuTitle = new TaskMenuTitle(menuGUI, (TextList) title);
            // 1.21.4: Khuyên dùng 2 ticks trở lên cho title để tránh flicker (nhấp nháy)
            taskMenuTitle.runTaskTimer(this.plugin, 0L, 2L);
        }

        // 2. Xử lý Items trong Menu
        final Collection<MenuSlot> menuSlots = new ArrayList<>(menuGUI.getMenuSlots());
        for (final MenuSlot menuSlot : menuSlots) {
            final Item item = menuSlot.getItem();
            if (item == null) continue;

            final int slot = menuSlot.getSlot();

            // Chỉ xử lý các slot nằm trong phạm vi inventory
            if (slot >= inventory.getSize()) continue;

            if (item instanceof ItemSingle) {
                // Clone item trước khi thay đổi Placeholder để tránh ảnh hưởng đến gốc
                final ItemStack itemStack = ((ItemSingle) item).getItemStack().clone();

                // 1.21.4: Đảm bảo EquipmentUtil sử dụng Paper/Leaf API nếu có thể
                EquipmentUtil.hookPlaceholderAPI(itemStack, owner);
                inventory.setItem(slot, itemStack);
            } else if (item instanceof ItemList) {
                final ItemList itemList = (ItemList) item;
                // Pre-process placeholders cho toàn bộ list để TaskMenuItem chỉ việc render
                for (final ItemStack itemStack2 : itemList.getItemList()) {
                    if (itemStack2 != null) {
                        EquipmentUtil.hookPlaceholderAPI(itemStack2, owner);
                    }
                }
            }
        }

        // 3. Khởi chạy Task cập nhật Item (nếu có animation trong item)
        final TaskMenuItem taskMenuItem = new TaskMenuItem(menuGUI);
        taskMenuItem.runTaskTimer(this.plugin, 0L, 2L);
    }
}