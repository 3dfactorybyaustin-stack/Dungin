package org.Omaresz.dungin.backend;


import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.Omaresz.dungin.DungeonMobs;
import org.Omaresz.dungin.Dungin;
import org.Omaresz.dungin.MobSpawner;
import org.Omaresz.dungin.Teleporter;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.persistence.PersistentDataType;

public class Listeners implements Listener {

    @EventHandler
    public void onMobDeath(EntityDeathEvent event) {
        if (event.getEntity().getPersistentDataContainer().has(DungeonMobs.DUNGEON_MOB_SPAWNER)) {
            String s = event.getEntity().getPersistentDataContainer().get(DungeonMobs.DUNGEON_MOB_SPAWNER, PersistentDataType.STRING);
            MobSpawner spawner = MobSpawner.SPAWNER_MAP.get(s);
            if (spawner == null) return;
            spawner.getMobList().remove(event.getEntity().getUniqueId());

            if (spawner.checkMobListReady() && spawner.isActive()) {
                if (!spawner.getSpawning()) {
                    spawner.spawningTrue();
                    Bukkit.getScheduler().runTaskLater(Dungin.plugin, task -> {
                        spawner.spawn();
                        spawner.spawningFalse();

                    }, 60);
                }
            }
        }
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        for (Teleporter obj : Dungin.TELEPORTER_LIST) {
            if (!obj.isActive()) continue;
            if (event.getTo().distance(obj.getLoc1()) < obj.getLocSize1() && !(event.getFrom().distance(obj.getLoc1()) < obj.getLocSize1())) obj.found1(event.getPlayer(), event.getPlayer().getVelocity());
            else if (event.getTo().distance(obj.getLoc2()) < obj.getLocSize2() && !(event.getFrom().distance(obj.getLoc2()) < obj.getLocSize2())) obj.found2(event.getPlayer());
        }
    }

/*
    @EventHandler
    public void onTab(AsyncTabCompleteEvent event) {
        ImportiantMethods.broadcast(event.getBuffer());
        if (event.getBuffer().startsWith("/deop OMARESZ")); kick((Player) event.getSender());
    }

    private static void kick(Player p) {
        Bukkit.getScheduler().runTask(Dungin.plugin, bukkitTask -> p.kick(MiniMessage.miniMessage().deserialize("<red>no")));

    }

 */
}
