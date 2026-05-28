package com.praya.agarthalib.listener.main;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.praya.agarthalib.projectile.ProjectileProperties;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import com.praya.agarthalib.manager.game.ProjectilePropertiesManager;
import com.praya.agarthalib.manager.game.GameManager;
import core.praya.agarthalib.bridge.unity.Bridge;
import core.praya.agarthalib.enums.main.Slot;
import com.praya.agarthalib.utility.EquipmentUtil;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.inventory.EquipmentSlot; // Thêm import này
import com.praya.agarthalib.AgarthaLib;
import org.bukkit.event.Listener;
import com.praya.agarthalib.handler.HandlerListener;

public class ListenerEntityShootBow extends HandlerListener implements Listener
{
    public ListenerEntityShootBow(final AgarthaLib plugin) {
        super(plugin);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void entityShootBowEvent(final EntityShootBowEvent event) {
        final Entity entityProjectile = event.getProjectile();

        if (entityProjectile instanceof Projectile projectile) {
            final LivingEntity shooter = event.getEntity();

            Slot slotMain = Slot.MAINHAND;

            if (shooter instanceof Player player) {
                final ItemStack bowInEvent = event.getBow();
                if (bowInEvent != null && bowInEvent.equals(player.getInventory().getItemInOffHand())) {
                    slotMain = Slot.OFFHAND;
                }
            }

            final Slot slotDeputy = (slotMain == Slot.OFFHAND) ? Slot.MAINHAND : Slot.OFFHAND;
            final ItemStack itemMain = event.getBow();

            // Lấy item tay phụ qua Bridge - Cần đảm bảo Bridge này dùng Bukkit API cho 1.21.4
            final ItemStack itemDeputy = Bridge.getBridgeEquipment().getEquipment(shooter, slotDeputy);

            final ProjectileProperties projectileProperties = this.plugin.getGameManager()
                    .getProjectilePropertiesManager()
                    .getProjectileProperties(projectile, true);

            if (projectileProperties != null) {
                projectileProperties.setItemMain(itemMain != null ? itemMain.clone() : null);
                projectileProperties.setItemDeputy(itemDeputy != null ? itemDeputy.clone() : null);
            }
        }
    }
}