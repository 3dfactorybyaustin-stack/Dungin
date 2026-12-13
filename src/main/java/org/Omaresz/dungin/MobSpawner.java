package org.Omaresz.dungin;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MobSpawner {
    private Location loc;
    private String entity;
    private int interval;
    private boolean active;
    private String type;
    private int spawnCount;
    private String id;
    private List<Mob> mobList = new ArrayList<>();

    private static List<String> TYPE_LIST = List.of("static", "normal");

    public static Map<String, MobSpawner> SPAWNER_MAP = new HashMap<>();


    public MobSpawner(String id, Location l, String e, String t, int spawnCount) {
        this.id = id;
        loc = l.clone();
        entity = e;
        interval = 0;
        active = true;
        type = t;
        this.spawnCount = spawnCount;
        ImportiantMethods.NAMESPACE.add(id);
        ImportiantMethods.OBJECT_MAP.put(id, this);
        SPAWNER_MAP.put(id, this);
        this.spawn();
    }

    public void spawn() {
        if (type.equals("static")) {
            DungeonMobs.spawnDungeonMob(loc, entity, this);
        } else if (type.equals("normal")) {
            for (int i = 0; i < spawnCount; i++) {
                Location temp = loc.clone();
                temp.add((Math.random() * 6) - 3, 0, (Math.random() * 6) - 3);
                temp = ImportiantMethods.getHighestInRange(temp.clone(), 10);
                if (!(temp == null)) {
                    temp.add(0.5, 1, 0.5);
                    DungeonMobs.spawnDungeonMob(temp, "basicZombie", this);
                }
            }
        }
    }

    public boolean checkMobListReady() {
        if (mobList.size() < spawnCount * 0.2) {
            return true;
        }
        return false;
    }

    public int getInterval() {
        return interval;
    }

    public String getMob() {
        return entity;
    }

    public Location getLocation() {
        return loc;
    }

    public boolean isActive() {
        return active;
    }

    public String getType() {
        return type;
    }

    public String getId() {
        return id;
    }
    public List<Mob> getMobList() {
        return mobList;
    }

    public void addMob(Mob mob) {
        mobList.add(mob);
        ImportiantMethods.broadcast("added " + mob.toString());
    }

    public void activate() {
        active = true;
        if (mobList.size() < 2) spawn();
        ImportiantMethods.dunginDevBroadcast("Object Activated - <green>" + id);
    }

    public void deactivate() {
        active = false;
        ImportiantMethods.dunginDevBroadcast("Object Deactivated - <green>" + id);
    }

    public static List<String> getTypeList() {
        return TYPE_LIST;
    }


}
