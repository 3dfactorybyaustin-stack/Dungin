package org.Omaresz.dungin;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Zombie;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;



public final class Dungin extends JavaPlugin {








    public static final List<MobSpawner> MOD_SPAWNER_LIST = new ArrayList<>();






    @Override
    public void onEnable() {
        // Plugin startup logic


        ImportiantMethods.buildSpawnerTicks(this);
        DungeonMobs.oneTimeSetup(this);

        this.getServer().getPluginManager().registerEvents(new Listeners(), this);
        this.registerCommand("createSpawner", new AddModSpawnerCommand());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
