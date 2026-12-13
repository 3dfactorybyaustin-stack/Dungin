package org.Omaresz.dungin.backend;


import org.Omaresz.dungin.DungeonMobs;
import org.Omaresz.dungin.Dungin;
import org.Omaresz.dungin.MobSpawner;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.persistence.PersistentDataType;

public class Listeners implements Listener {

    @EventHandler
    public void onMobDeath(EntityDeathEvent event) {
        if (event.getEntity().getPersistentDataContainer().has(DungeonMobs.DUNGEON_MOB_SPAWNER)) {
            String s = event.getEntity().getPersistentDataContainer().get(DungeonMobs.DUNGEON_MOB_SPAWNER, PersistentDataType.STRING);
            MobSpawner spawner = MobSpawner.SPAWNER_MAP.get(s);
            spawner.getMobList().remove(event.getEntity());
            ImportiantMethods.broadcast("detected - " + spawner.getId());
            ImportiantMethods.broadcast(spawner.getMobList().toString());
            ImportiantMethods.broadcast("check - " + spawner.checkMobListReady());
            if (spawner.checkMobListReady() && spawner.isActive()) {
                if (!spawner.getSpawning()) {
                    spawner.spawningTrue();
                    Bukkit.getScheduler().runTaskLater(Dungin.plugin, task -> {
                        ImportiantMethods.broadcast("sentSpawn");
                        spawner.spawn();
                        spawner.spawningFalse();

                    }, 60);
                }
            }
        }
    }
}
