package org.Omaresz.dungin.backend;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.Omaresz.dungin.DungeonMobs;
import org.Omaresz.dungin.Dungin;
import org.Omaresz.dungin.MobSpawner;
import org.Omaresz.dungin.Teleporter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class ImportiantMethods {
    public static final Map<String, Object> OBJECT_MAP = new HashMap<>();
    public static final List<String> NAMESPACE = new ArrayList<>();
    public static final List<OfflinePlayer> DEBUG_PLAYER_LIST = new ArrayList<>();
    public static final List<String> toBuildList = new ArrayList<>();


    //mobs spawner methods


    public static Location getHighestInRange(Location loc, int range) {
        Location start = loc.clone();
        start.subtract(0, (range / 2 + (range % 2)), 0);
        start.toBlockLocation();
        int step = 0;
        Location temp = null;
        for (int i = 0; i < range + 2; i++) {
            if (start.getBlock().isSolid()) {
                temp = start.clone();
                step = 0;
            }
            else step++;
            if (step == 2 && temp != null) {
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
            if (OBJECT_MAP.get(id) instanceof MobSpawner) {
                MobSpawner obj = (MobSpawner) OBJECT_MAP.get(id);
                return obj.isActive();

            } else if (OBJECT_MAP.get(id) instanceof Teleporter) {
                Teleporter obj = (Teleporter) OBJECT_MAP.get(id);
                return obj.isActive();
            }
        }
        else dunginDevBroadcast("object status call failed - <red>" + id);
        return false;
    }
    public static void removeObject(String id) {
        if (OBJECT_MAP.containsKey(id)) {
            if (OBJECT_MAP.get(id) instanceof MobSpawner) {
                ((MobSpawner) OBJECT_MAP.get(id)).remove();
                dunginDevBroadcast("object removed - <green>" + id);
            } else if (OBJECT_MAP.get(id) instanceof Teleporter) {
                ((Teleporter) OBJECT_MAP.get(id)).remove();
                dunginDevBroadcast("object removed - <green>" + id);
            }
        }
        else dunginDevBroadcast("object removal failed - <red>" + id);
    }
    public static void buildObject(String id) {
        if (!OBJECT_MAP.containsKey(id)) dunginDevBroadcast("object build failed - <red>" + id);

        if (OBJECT_MAP.get(id) instanceof MobSpawner) {
            MobSpawner obj = (MobSpawner) OBJECT_MAP.get(id);
            obj.build();
        } else if (OBJECT_MAP.get(id) instanceof Teleporter) {
            Teleporter obj = (Teleporter) OBJECT_MAP.get(id);
            obj.build();
        }


    }

    public static void editObject(String id, String value, String arg1, String arg2, Player p) {
        if (!NAMESPACE.contains(id)){
            dunginDevBroadcast("edit operation failed (no namespace entry) - <red>" + id);
            return;
        }


        // Mob Spawner Operations
        if (OBJECT_MAP.get(id) instanceof MobSpawner){
            MobSpawner obj = (MobSpawner) OBJECT_MAP.get(id);
            if (!MobSpawner.editList.contains(value)){
                dunginDevBroadcast("edit operation failed (invalid operation '<red>" + value + "<grey>' - <red>" + id);
                return;
            }
            if (value.equals("spawnCount")) {
                if (arg1.equals("")) {
                    dunginDevBroadcast("edit operation failed (invalid arguments) - <red>" + id);
                    return;
                }

                try {
                    obj.setSpawnCount(Integer.valueOf(arg1));
                    return;
                } catch (NumberFormatException e) {
                    dunginDevBroadcast("edit operation failed (invalid arguments) - <red>" + id);
                    return;
                }
            } else if (value.equals("location")) {
                obj.setLocation(p.getLocation());
            } else if (value.equals("entity")) {
                if (arg1.equals("") || !DungeonMobs.getMobList().contains(arg1)) {
                    dunginDevBroadcast("edit operation failed (invalid arguments) - <red>" + id);
                    return;
                }
                obj.setEntity(arg1);
            }
        }


        // Teleporter Operations
        else if (OBJECT_MAP.get(id) instanceof Teleporter) {
            //Arguments Check
            if (List.of("size1", "size2", "type", "effects").contains(value) && arg1.equals("")){
                ImportiantMethods.dunginDevBroadcast("edit operation failed (missing arguments) - <red>" + id);
                return;
            }


            Teleporter obj = (Teleporter) OBJECT_MAP.get(id);
            if (value.equals("location1")) {
                obj.setLocation1(p.getLocation());
            } else if (value.equals("location2")) {
                 obj.setLocation2(p.getLocation());
            }

            else if (value.equals("size1")) {
                obj.setLocSize1(Integer.parseInt(arg1));
            } else if (value.equals("size2")) {
                obj.setLocSize2(Integer.parseInt(arg1));
            }


            else if (value.equals("type")) {
                obj.setType(arg1);
            }
        }
    }

    public static List<String> getEditList(Object obj) {
        if (obj instanceof MobSpawner) return MobSpawner.editList;
        else if (obj instanceof Teleporter) return Teleporter.editList;
        return List.of("");
    }

    public static void dunginMessage(Player p, String message, String type) {
        switch (type) {
            case "normal" ->
                    p.sendMessage(MiniMessage.miniMessage().deserialize(Dungin.PREFIX + " - <gray>" + message));
            case "warn" ->
                    p.sendMessage(MiniMessage.miniMessage().deserialize(Dungin.PREFIX + " <red>" + message));
            case "success" ->
                    p.sendMessage(MiniMessage.miniMessage().deserialize(Dungin.PREFIX + " <green>" + message));
        }
    }

    public static void dunginDevBroadcast(String message) {
        for (OfflinePlayer p : DEBUG_PLAYER_LIST) {
            if (p.getPlayer() != null)  p.getPlayer().sendMessage(MiniMessage.miniMessage().deserialize(Dungin.PREFIX + " <dark_red><bold>Dev Broadcast: <!bold><grey>" + message));
        }
    }

    public static void removeDebugPlayer(Player player) {
        OfflinePlayer remove = null;
        for (OfflinePlayer p : DEBUG_PLAYER_LIST) {
            if (p.getPlayer().equals(player)) {
                remove = p;
            }
        }
        if (remove != null) DEBUG_PLAYER_LIST.remove(remove);
    }


}



