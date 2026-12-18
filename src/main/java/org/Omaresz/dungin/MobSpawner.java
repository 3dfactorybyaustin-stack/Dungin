package org.Omaresz.dungin;

import org.Omaresz.dungin.backend.ImportiantMethods;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Mob;

import java.util.*;

public class MobSpawner {
    private Location loc;
    private String entity;
    private boolean active;
    private String type;
    private int spawnCount;
    private String id;
    private List<UUID> mobList = new ArrayList<>();
    private boolean spawning = false;

    public static final List<String> TYPE_LIST = List.of("static", "normal");
    public static final List<String> OPERATIONLIST = List.of("purge");

    public static Map<String, MobSpawner> SPAWNER_MAP = new HashMap<>();
    public static final List<String> editList = List.of("location", "spawnCount", "entity");


    private static final List<MobSpawner> delayList = new ArrayList<>();


    public MobSpawner(String id, Location l, String e, String t, int spawnCount, boolean onCreate) {
        this.id = id;
        loc = l.clone();
        entity = e;
        active = true;
        type = t;
        this.spawnCount = spawnCount;
        ImportiantMethods.NAMESPACE.add(id);
        ImportiantMethods.OBJECT_MAP.put(id, this);
        Dungin.MOD_SPAWNER_LIST.add(this);
        SPAWNER_MAP.put(id, this);
        if (onCreate) this.spawn();
        else delayList.add(this);
        ImportiantMethods.dunginDevBroadcast("spawner object created - <green>" + this.id);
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
                    DungeonMobs.spawnDungeonMob(temp, entity, this);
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

    public int getSpawnCount() {
        return spawnCount;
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

    public List<UUID> getMobList() {
        return mobList;
    }

    public void addMob(Mob mob) {
        mobList.add(mob.getUniqueId());
    }

    public void setEntity(String s) {
        ImportiantMethods.dunginDevBroadcast("object edited - <green>" + id + "<grey> entity (" + entity + " -> " + s + ")");
        entity = s;
    }

    public void setLocation(Location l) {
        ImportiantMethods.dunginDevBroadcast("object edited - <green>" + id + "<grey> location");
        loc = l;
    }

    public void setSpawnCount(int i) {
        ImportiantMethods.dunginDevBroadcast("object edited - <green>" + id + "<grey> spawnCount (" + this.getSpawnCount() + " -> " + i + ")");
        spawnCount = i;
    }

    public void activate() {
        if (active) return;
        active = true;
        spawn();
        ImportiantMethods.dunginDevBroadcast("Object Activated - <green>" + id);
    }

    public void deactivate() {
        active = false;
        purge();
        ImportiantMethods.dunginDevBroadcast("Object Deactivated - <green>" + id);
    }

    public void spawningTrue() {
        spawning = true;
    }

    public void spawningFalse() {
        spawning = false;
    }

    public boolean getSpawning() {
        return spawning;
    }

    public void build() {
        if (!Dungin.MOD_SPAWNER_LIST.contains(this)) Dungin.MOD_SPAWNER_LIST.add(this);
        ImportiantMethods.dunginDevBroadcast("object built - <green>" + id);
    }

    public void purge() {
        for (UUID mob : mobList) {
            if (Bukkit.getEntity(mob) != null) Bukkit.getEntity(mob).remove();
        }
    }

    public void remove() {
        Dungin.MOD_SPAWNER_LIST.remove(this);
        SPAWNER_MAP.remove(this);
        ImportiantMethods.NAMESPACE.remove(id);
        deactivate();
    }

    public static List<String> getTypeList() {
        return TYPE_LIST;
    }

    public static void MobSpawnerDelay() {
        for (MobSpawner spawner : delayList) {
            spawner.spawn();
        }
    }

    public static void purgeAll() {
        for (Mob mob : DungeonMobs.baseWorld.getEntitiesByClass(Mob.class)) {
            if (mob.getPersistentDataContainer().has(DungeonMobs.DUNGEON_MOB_SPAWNER)) mob.remove();
        }
    }


    public static void spawnAll(){
        for (MobSpawner spawner : Dungin.MOD_SPAWNER_LIST) {
            if (spawner.isActive()) spawner.spawn();
        }
    }

/*
    public static void spawnDelayed(MobSpawner spawner) {
        if (spawner.checkMobListReady() && spawner.isActive()) {
            spawner.spawn();
        }
    }
*/
}
