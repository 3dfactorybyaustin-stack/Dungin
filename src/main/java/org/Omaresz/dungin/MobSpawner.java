package org.Omaresz.dungin;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;

public class MobSpawner {
    private Location loc;
    private String entity;
    private int interval;
    private boolean active;
    private String type;
    private int spawnCount;
    private String id;


    public MobSpawner(String id, Location l, String e, int i, String t, int spawnCount) {
        this.id = id;
        loc = l.clone();
        entity = e;
        interval = i;
        active = true;
        type = t;
        this.spawnCount = spawnCount;
    }
    public void spawn() {
        if (type.equals("static")) {
            DungeonMobs.spawnDungeonMob(loc, entity);
        } else if (type.equals("normal")) {
            for (int i = 0; i < spawnCount; i++) {
                Location temp = loc.clone();
                ImportiantMethods.broadcast("<green>start " + temp.getY());
                temp.add((Math.random() * 6) - 3, 0, (Math.random() * 6) - 3);
                temp = ImportiantMethods.getHighestInRange(temp.clone(), 10);
                if (temp == null) Bukkit.broadcast(MiniMessage.miniMessage().deserialize("null"));
                else {
                    temp.add(0.5, 1, 0.5);
                    DungeonMobs.spawnDungeonMob(temp, "basicZombie");
                }
            }
        }
    }

    public int getInterval(){
        return interval;
    }
    public String getMob(){ return entity; }
    public Location getLocation(){ return loc; }
    public boolean isActive(){ return active; }
    public String getType(){ return type; }

}
