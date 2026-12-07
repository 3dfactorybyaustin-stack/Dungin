package org.Omaresz.dungin;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.List;

public class ImportiantMethods {
    private static List<MobSpawner> activeList = new ArrayList<>();



    public static void buildSpawnerTicks(Plugin plugin) {
        for (MobSpawner obj : Dungin.MOD_SPAWNER_LIST) {
            Bukkit.getScheduler().runTaskTimer(plugin, task -> {
                obj.spawn();
            }, 0, obj.getInterval());
        }
    }
}
