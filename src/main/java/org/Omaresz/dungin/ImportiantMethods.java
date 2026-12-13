package org.Omaresz.dungin;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ImportiantMethods {
    public static Map<String, Object> OBJECT_MAP = new HashMap<>();
    public static List<String> NAMESPACE = new ArrayList<>();
    public static final List<Player> DEBUG_PLAYER_LIST = new ArrayList<>();

    //mobs spawner methods

    public static void buildSpawnerTicks(Plugin plugin) {
        for (MobSpawner obj : Dungin.MOD_SPAWNER_LIST) {
            Bukkit.getScheduler().runTaskTimer(plugin, task -> {
                if (obj.isActive()) obj.spawn();
            }, obj.getInterval(), obj.getInterval());
        }

    }


    public static Location getHighestInRange(Location loc, int range) {
        Location start = loc.clone();
        start.subtract(0, (range / 2 + (range % 2)), 0);
        start.toBlockLocation();
        int step = 0;
        Location temp = null;
        for (int i = 0; i < range + 2; i++) {
            if (start.getBlock().isSolid()) {
                broadcast("found solid at " + start.getY());
                temp = start.clone();
                step = 0;
            }
            else step++;
            if (step == 2 && temp != null) {
                broadcast("found " + temp.getY());
                return temp.toBlockLocation();

            }
            start.add(0, 1, 0);
        }


        return null;
    }


    // general methods
    public static void broadcast(String s) {
        Bukkit.broadcast(MiniMessage.miniMessage().deserialize("Broadcast: " + s));
    }


    public static void updateObjectMap() {
        for (MobSpawner obj : Dungin.MOD_SPAWNER_LIST) {
            OBJECT_MAP.put(obj.getId(), obj);
            NAMESPACE.add(obj.getId());
        }
    }

    public static void activateObject(String id) {
        if (OBJECT_MAP.containsKey(id)) {
            MobSpawner obj = (MobSpawner) OBJECT_MAP.get(id);
            obj.activate();
        }
    }

    public static void deactivateObject(String id) {
        if (OBJECT_MAP.containsKey(id)) {
            MobSpawner obj = (MobSpawner) OBJECT_MAP.get(id);
            obj.deactivate();
        }
        else dunginDevBroadcast("object deactivation attempt failed - <red>" + id);
    }

    public static boolean getStatus(String id) {
        if (OBJECT_MAP.containsKey(id)) {
            MobSpawner obj = (MobSpawner) OBJECT_MAP.get(id);
            return obj.isActive();
        }
        else dunginDevBroadcast("object status call failed - <red>" + id);
        return false;
    }

    public static void dunginMessage(Player p, String message, String type) {
        switch (type) {
            case "normal" ->
                    p.sendMessage(MiniMessage.miniMessage().deserialize("<!italic><white><bold>[<!bold><#E02D2D>D<#CA2525>U<#B31D1D>N<#9D1616>G<#860E0E>I<#700606>N<white><bold>]<!bold> - <gray>" + message));
            case "warn" ->
                    p.sendMessage(MiniMessage.miniMessage().deserialize("<!italic><white><bold>[<!bold><#E02D2D>D<#CA2525>U<#B31D1D>N<#9D1616>G<#860E0E>I<#700606>N<white><bold>]<!bold> - <red>" + message));
            case "success" ->
                    p.sendMessage(MiniMessage.miniMessage().deserialize("<!italic><white><bold>[<!bold><#E02D2D>D<#CA2525>U<#B31D1D>N<#9D1616>G<#860E0E>I<#700606>N<white><bold>]<!bold> - <green>" + message));
        }
    }

    public static void dunginDevBroadcast(String message) {
        for (Player p : DEBUG_PLAYER_LIST) {
            p.sendMessage(MiniMessage.miniMessage().deserialize("<!italic><white><bold>[<!bold><#E02D2D>D<#CA2525>U<#B31D1D>N<#9D1616>G<#860E0E>I<#700606>N<white><bold>]<!bold> - <dark_red><bold>Dev Boradcast: <!bold><grey>" + message));
        }
    }


    // save/load methods
    public static void initFile() {
        Dungin.plugin.getDataFolder().mkdirs();
        File file = new File(Dungin.plugin.getDataFolder(), "mobSpawnerList.yml");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        file = new File(Dungin.plugin.getDataFolder(), "debugPlayerList");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void saveFile() {

    }

}



