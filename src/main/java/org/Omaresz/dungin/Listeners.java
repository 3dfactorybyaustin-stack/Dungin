package org.Omaresz.dungin;


import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

public class Listeners implements Listener {

    @EventHandler
    public void onMobDeath(EntityDeathEvent event) {
        if (event.getEntity().getPersistentDataContainer().has(DungeonMobs.DUNGEON_MOB)) {
            Bukkit.broadcast(MiniMessage.miniMessage().deserialize("yes"));
        }
    }
}
