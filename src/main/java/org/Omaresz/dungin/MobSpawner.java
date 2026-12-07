package org.Omaresz.dungin;

import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;

public class MobSpawner {
    private Location loc;
    private LivingEntity entity;
    private int interval;
    private boolean active;


    public MobSpawner(Location l, LivingEntity e, int i) {
        loc = l.clone();
        entity = e;
        interval = i;
        active = true;
    }

    public void spawn() {
        entity.spawnAt(loc);
    }

    public int getInterval(){
        return interval;
    }

}
