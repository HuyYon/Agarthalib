package core.praya.agarthalib.bridge.unity;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.handler.HandlerBridge;
import com.praya.agarthalib.handler.HandlerPacket;
import com.praya.agarthalib.packet.livingentity.*;
import com.praya.agarthalib.utility.ServerUtil;
import core.praya.agarthalib.builder.bridge.LivingEntityTools;
import core.praya.agarthalib.enums.main.VersionNMS;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.plugin.java.JavaPlugin;

public class BridgeLivingEntity extends HandlerBridge {
    final HandlerPacket handler;

    protected BridgeLivingEntity(final AgarthaLib plugin, final HandlerPacket handler) {
        super(plugin);
        this.handler = handler;
    }

    protected static final BridgeLivingEntity getInstance() {
        return BridgeLivingEntityHelper.instance;
    }

    public final HandlerPacket getHandler() {
        return this.handler;
    }

    public final boolean isSet() {
        return this.getHandler() != null;
    }

    public final LivingEntityTools getLivingEntityTools() {
        return (this.isSet() && this.getHandler() instanceof LivingEntityTools) ? ((LivingEntityTools) this.getHandler()) : null;
    }

    public final boolean isImplementLivingEntityTools() {
        return this.getLivingEntityTools() != null;
    }

    public final boolean isLivingEntity(final Entity entity) {
        return this.isImplementLivingEntityTools() && this.getLivingEntityTools().isLivingEntity(entity);
    }

    public final boolean isLivingEntity(final EntityType type) {
        return this.isImplementLivingEntityTools() && this.getLivingEntityTools().isLivingEntity(type);
    }

    private static class BridgeLivingEntityHelper {
        private static final BridgeLivingEntity instance;

        static {
            final AgarthaLib plugin = (AgarthaLib) JavaPlugin.getPlugin(AgarthaLib.class);
            final VersionNMS version = ServerUtil.getVersionNMS();
            HandlerPacket handler = null;

            if (version != null) {
                switch (version) {
                    case V1_21_R3:
                    default: {
                        handler = new PacketLivingEntity_1_21_R3(plugin);
                        break;
                    }
                }
            }
            instance = new BridgeLivingEntity(plugin, handler);
        }
    }
}