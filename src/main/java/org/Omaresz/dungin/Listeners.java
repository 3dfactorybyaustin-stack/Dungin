package org.Omaresz.dungin;


import net.kyori.adventure.text.minimessage.MiniMessage;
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
            if (spawner.checkMobListReady() && spawner.isActive()) {
                Bukkit.getScheduler().runTaskLater(Dungin.plugin, task -> {
                    spawner.spawn();
                }, 60);
            }
        }
    }
}
