package com.praya.agarthalib.manager.task;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.handler.HandlerManager;
import com.praya.agarthalib.task.TaskBossBarPlayer;
import com.praya.agarthalib.utility.ServerUtil;
import core.praya.agarthalib.enums.main.VersionNMS;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.scheduler.BukkitTask;

public class TaskBossBarManager extends HandlerManager {
    private BukkitTask taskBossBarPlayer;

    protected TaskBossBarManager(final AgarthaLib plugin) {
        super(plugin);
        this.reloadTaskBossBarPlayer();
    }

    public final void reloadTaskBossBarPlayer() {
        if (this.taskBossBarPlayer != null) {
            this.taskBossBarPlayer.cancel();
            this.taskBossBarPlayer = null;
        }
        this.taskBossBarPlayer = this.createTaskBossBarPlayer();
    }

    private final BukkitTask createTaskBossBarPlayer() {
        if (!ServerUtil.isCompatible(VersionNMS.V1_21_R3)) {
            final BukkitScheduler scheduler = Bukkit.getScheduler();
            final Runnable runnable = new TaskBossBarPlayer(this.plugin);
            return scheduler.runTaskTimer((Plugin) this.plugin, runnable, 0L, 1L);
        }
        return null;
    }
}