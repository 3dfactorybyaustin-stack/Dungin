package org.Omaresz.dungin;

import org.Omaresz.dungin.backend.ImportiantMethods;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;


public class Teleporter {
    private Location loc1;
    private Location loc2;
    private double locSize1;
    private double locSize2;
    private String locType1;
    private String locType2;
    private boolean saveVelocity;
    private boolean active;
    private List<Player> cooldownList = new ArrayList<>();
    private String effects;

    public Teleporter(Location loc1, Location loc2) {
        this.loc1 = loc1;
        this.loc2 = loc2;
        locSize1 = 1;
        locSize2 = 1;
        locType1 = "normal";
        locType2 = "normal";
        saveVelocity = false;
        effects = "basic";
        Dungin.TELEPORTER_LIST.add(this);
    }


    //get methods
    public Location getLoc1(){ return loc1; }
    public Location getLoc2() { return loc2; }

    public double getLocSize1(){ return locSize1; }
    public double getLocSize2(){ return locSize2; }






    //function methods
    public void found1(Player p) {
        ImportiantMethods.broadcast("found1");
        p.getLocation().set(loc2.getX(), loc2.getY(), loc2.getZ());
    }

    public void found2(Player p) {
        ImportiantMethods.broadcast("found2");

    }




}
