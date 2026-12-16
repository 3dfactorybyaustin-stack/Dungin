package org.Omaresz.dungin;

import org.Omaresz.dungin.backend.DunginFiles;
import org.Omaresz.dungin.backend.Listeners;
import org.Omaresz.dungin.commands.AddMobSpawnerBukkitCommand;
import org.Omaresz.dungin.commands.AddTeleporterBukkitCommand;
import org.Omaresz.dungin.commands.CTLBukkitCommand;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



public final class Dungin extends JavaPlugin {








    public static final List<MobSpawner> MOD_SPAWNER_LIST = new ArrayList<>();
    public static final List<Teleporter> TELEPORTER_LIST = new ArrayList<>();

    public static Plugin plugin = null;


    public static final String PREFIX = "<!italic><grey>[<#E02D2D>D<#CA2525>U<#B31D1D>N<#9D1616>G<#860E0E>I<#700606>N<grey>]<white> -";





    @Override
    public void onEnable() {
        // Plugin startup logic
        plugin = this;
        DunginFiles.initFile();
        DunginFiles.loadFile();
        getLogger().info("Dungin onEnable ran");
        //ImportiantMethods.buildSpawnerTicks(this);
        DungeonMobs.oneTimeSetup(this);
        this.getServer().getPluginManager().registerEvents(new Listeners(), this);
        getCommand("dunginctl").setExecutor(new CTLBukkitCommand());
        getCommand("addmobspawner").setExecutor(new AddMobSpawnerBukkitCommand());
        getCommand("addteleporter").setExecutor(new AddTeleporterBukkitCommand());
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
