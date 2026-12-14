package org.Omaresz.dungin;

import org.Omaresz.dungin.backend.DunginFiles;
import org.Omaresz.dungin.commands.AddModSpawnerCommand;
import org.Omaresz.dungin.commands.CTLCommands;
import org.Omaresz.dungin.backend.Listeners;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



public final class Dungin extends JavaPlugin {








    public static final List<MobSpawner> MOD_SPAWNER_LIST = new ArrayList<>();

    public static Plugin plugin = null;






    @Override
    public void onEnable() {
        // Plugin startup logic
        plugin = this;
        DunginFiles.initFile();
        DunginFiles.loadFile();

        //ImportiantMethods.buildSpawnerTicks(this);
        DungeonMobs.oneTimeSetup(this);
        this.getServer().getPluginManager().registerEvents(new Listeners(), this);
        this.registerCommand("createSpawner", new AddModSpawnerCommand());
        this.registerCommand("dunginctl", new CTLCommands());
        this.registerCommand("dctl", new CTLCommands());
        MobSpawner.MobSpawnerDelay();

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        try {
            DunginFiles.saveFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        MobSpawner.purgeMobs();
    }
}
