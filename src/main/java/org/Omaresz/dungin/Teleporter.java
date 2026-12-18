package org.Omaresz.dungin;

import io.papermc.paper.entity.TeleportFlag;
import org.Omaresz.dungin.backend.ImportiantMethods;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerVelocityEvent;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.List;


public class Teleporter {
    private Location loc1;
    private Location loc2;
    private double locSize1;
    private double locSize2;
    private String type;
    private boolean active;
    private String effects;
    private int effectsID;
    private String id;


    private static List<Integer> effectsIdList = new ArrayList<>();

    public static List<String> editList = List.of("location1", "location2", "size1", "size2", "type", "savevelocity", "effects");

    public static List<String> typeList = List.of("normal", "oneway");

    public Teleporter(String id, Location loc1, Location loc2, double locSize1, double locSize2, String type, String effects) {
        this.loc1 = loc1;
        this.loc2 = loc2;
        this.locSize1 = locSize1;
        this.locSize2 = locSize2;
        this.type = type;
        this.effects = effects;
        Dungin.TELEPORTER_LIST.add(this);
        active = true;
        buildTeleporterParticles();
        this.id = id;
        ImportiantMethods.NAMESPACE.add(id);
        ImportiantMethods.OBJECT_MAP.put(id, this);
    }

    public Teleporter(String id, Location loc1) {
        this.loc1 = loc1;
        this.loc2 = null;
        locSize1 = 1;
        locSize2 = 1;
        type = "normal";
        effects = "basic";
        active = false;
        this.id = id;
        ImportiantMethods.NAMESPACE.add(id);
        ImportiantMethods.OBJECT_MAP.put(id, this);
        ImportiantMethods.toBuildList.add(this.id);
        ImportiantMethods.broadcast(ImportiantMethods.toBuildList.toString());
    }


    //get methods
    public Location getLoc1(){ return loc1; }
    public Location getLoc2() { return loc2; }

    public double getLocSize1(){ return locSize1; }
    public double getLocSize2(){ return locSize2; }

    public String getEffects() { return effects; }
    public int getEffectsID() { return effectsID; }

    public boolean isActive() { return active; }

    public String getType() { return type; }

    public String getId() { return id; }



    //set methods

    public void setEffectsID(int id) { effectsID = id; }

    public void activate() { active = true; }
    public void deactivate() { active = false; }


    public void setLocation1(Location loc) {
        loc1 = loc;
        ImportiantMethods.dunginDevBroadcast("object location1 edited - <green>" + id + "<grey> (" + loc.getX() + ", " + loc.getY() + ", " + loc.getZ() + ")");
    }

    public void setLocation2(Location loc) {
        loc2 = loc;
        ImportiantMethods.dunginDevBroadcast("object location2 edited - <green>" + id + "<grey> (" + loc.getX() + ", " + loc.getY() + ", " + loc.getZ() + ")");
    }

    public void setLocSize1(double size) {
        ImportiantMethods.dunginDevBroadcast("object locationSize2 edited - <green>" + id + "<grey> (" + locSize1 + " -> " + size + ")");
        locSize1 = size;
    }

    public void setLocSize2(double size) {
        ImportiantMethods.dunginDevBroadcast("object locationSize2 edited - <green>" + id + "<grey> (" + locSize1 + " -> " + size + ")");
        locSize2 = size;
    }

    public void setType(String type) {
        if (!typeList.contains(type)){
            ImportiantMethods.dunginDevBroadcast("edit operation failed (invalid arguments) - <red>" + id);
            return;
        }
        ImportiantMethods.dunginDevBroadcast("object type edited - <green>" + id + "<grey> (" + this.type + " -> " + type + ")");
        this.type = type;

    }

    //function methods

    public void build() {
        ImportiantMethods.broadcast("build called");
        if (!ImportiantMethods.toBuildList.contains(this.id)) return;
        if (loc1 == null || loc2 == null || !(typeList.contains(type))){
            ImportiantMethods.dunginDevBroadcast("object build failed (invalid attributes) - <red>" + id);
            return;
        }


        Dungin.TELEPORTER_LIST.add(this);
        ImportiantMethods.dunginDevBroadcast("object built - <green>" + id);
        active = true;
        ImportiantMethods.toBuildList.remove(id);
        buildTeleporterParticles();
    }
    public void found1(Player p, Vector velocity) {
        ImportiantMethods.broadcast("found1");
            ImportiantMethods.broadcast("true");
            Bukkit.getScheduler().runTask(Dungin.plugin, task -> {p.teleport(loc2.setDirection(p.getLocation().getDirection()), TeleportFlag.Relative.VELOCITY_X, TeleportFlag.Relative.VELOCITY_Y, TeleportFlag.Relative.VELOCITY_Z);});
    }

    public void found2(Player p) {
        if (type.equals("oneway")) return;
        ImportiantMethods.broadcast("found2");
            ImportiantMethods.broadcast("true");
            Bukkit.getScheduler().runTask(Dungin.plugin, task -> {p.teleport(loc1.setDirection(p.getLocation().getDirection()), TeleportFlag.Relative.VELOCITY_X, TeleportFlag.Relative.VELOCITY_Y, TeleportFlag.Relative.VELOCITY_Z);});
    }

    public void remove() {
        Dungin.TELEPORTER_LIST.remove(this);
        ImportiantMethods.OBJECT_MAP.remove(this);
        ImportiantMethods.NAMESPACE.remove(id);
        active = false;
        effectsID = -1;
    }










    // class methods
    public static void buildTeleporterParticles() {
        for (Teleporter obj : Dungin.TELEPORTER_LIST) {
            obj.setEffectsID(getNewId());
            final int taskID = obj.getEffectsID();
            if (obj.getEffects().equals("basic")) {
                Bukkit.getScheduler().runTaskTimer(Dungin.plugin, task -> {

                    Particle.END_ROD.builder().location(obj.getLoc1().clone().add(0, 1, 0)).extra(0.1).spawn();
                    if (!obj.getType().equals("oneway")) Particle.END_ROD.builder().location(obj.getLoc2().clone().add(0, 1, 0)).extra(0.1).spawn();


                    if (obj.getEffectsID() != taskID) {
                        effectsIdList.remove(taskID);
                        task.cancel();
                    }
                }, 0, 2);
            }
        }
    }

    public static int getNewId() {
        int temp = 0;
        while (effectsIdList.contains(temp)) {
            temp++;
        }
        ImportiantMethods.broadcast(temp + "");
        effectsIdList.add(temp);
        return temp;
    }




}
