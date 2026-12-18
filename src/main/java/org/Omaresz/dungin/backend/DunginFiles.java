package org.Omaresz.dungin.backend;

import com.sun.source.tree.ImportTree;
import org.Omaresz.dungin.Dungin;
import org.Omaresz.dungin.MobSpawner;
import org.Omaresz.dungin.Teleporter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DunginFiles {
    private static File objectList;
    private static File debugPlayerListFile;
    public static List<String> playerUUIDList = new ArrayList<>();

    private static YamlConfiguration objectListYML;
    private static YamlConfiguration debugPlayerListYML;


    public static void initFile() {
        objectList = new File(Dungin.plugin.getDataFolder(), "objectList.yml");
        debugPlayerListFile = new File(Dungin.plugin.getDataFolder(), "debugPlayerList.yml");

        objectListYML = YamlConfiguration.loadConfiguration(objectList);
        debugPlayerListYML = YamlConfiguration.loadConfiguration(debugPlayerListFile);

        Dungin.plugin.getDataFolder().mkdirs();
        if (!objectList.exists()) {
            try {
                objectList.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        if (!debugPlayerListFile.exists()) {
            try {
                debugPlayerListFile.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }


    public static void saveFile() throws IOException {



        //Mob Spawners
        List<String> idList = new ArrayList<>();
        List<Location> locationList = new ArrayList<>();
        List<String> entityList = new ArrayList<>();
        List<String> typeList = new ArrayList<>();
        List<Integer> spawnCountList = new ArrayList<>();

        for (MobSpawner spawner : Dungin.MOD_SPAWNER_LIST) {
            idList.add(spawner.getId());
            locationList.add(spawner.getLocation());
            entityList.add(spawner.getMob());
            typeList.add(spawner.getType());
            spawnCountList.add(spawner.getSpawnCount());
        }

        objectListYML.set("spawnerIdList", idList);
        objectListYML.set("spawnerLocationList", locationList);
        objectListYML.set("spawnerEntityList", entityList);
        objectListYML.set("spawnerTypeList", typeList);
        objectListYML.set("spawnerSpawnCountList", spawnCountList);

        //Teleporters
        idList.clear();
        locationList.clear();
        List<Location> location2List = new ArrayList<>();
        typeList.clear();
        List<String> effectList = new ArrayList<>();
        List<Double> sizeList = new ArrayList<>();
        List<Double> size2List = new ArrayList<>();

        for (Teleporter obj : Dungin.TELEPORTER_LIST){
            idList.add(obj.getId());
            locationList.add(obj.getLoc1());
            location2List.add(obj.getLoc2());
            typeList.add(obj.getType());
            effectList.add(obj.getEffects());
            sizeList.add(obj.getLocSize1());
            size2List.add(obj.getLocSize2());
        }

        objectListYML.set("teleporterIdList", idList);
        objectListYML.set("teleporterLocation1List", locationList);
        objectListYML.set("teleporterLocation2List", location2List);
        objectListYML.set("teleporterTypeList", typeList);
        objectListYML.set("teleporterEffectList", effectList);
        objectListYML.set("teleporterSize1List", sizeList);
        objectListYML.set("teleporterSize2List", size2List);







        //Debug Players

        List<String> playerList = new ArrayList<>();
        for (OfflinePlayer p : ImportiantMethods.DEBUG_PLAYER_LIST) {
            playerList.add(p.getUniqueId().toString());
        }

        debugPlayerListYML.set("debugPlayerList", playerList);


        objectListYML.save(objectList);
        debugPlayerListYML.save(debugPlayerListFile);

    }

    public static void loadFile() {

        //Mob Spawners
        List<String> idList = objectListYML.getStringList("spawnerIdList");
        List<Location> locationList = new ArrayList<>();
        for (Object obj : objectListYML.getList("spawnerLocationList", List.of())) {
            locationList.add((Location) obj);
        }
        List<String> entityList = objectListYML.getStringList("spawnerEntityList");
        List<String> typeList = objectListYML.getStringList("spawnerTypeList");
        List<Integer> spawnCountList = objectListYML.getIntegerList("spawnerSpawnCountList");

        Dungin.MOD_SPAWNER_LIST.clear();
        for (int i = 0; i < idList.size(); i++) {
            new MobSpawner(idList.get(i), locationList.get(i), entityList.get(i), typeList.get(i), spawnCountList.get(i), false);
        }

        //Teleporters
        idList = objectListYML.getStringList("teleporterIdList");
        locationList.clear();
        for (Object obj : objectListYML.getList("teleporterLocation1List", List.of())) {
            locationList.add((Location) obj);
        }
        List<Location> location2List = new ArrayList<>();
        for (Object obj : objectListYML.getList("teleporterLocation2List", List.of())) {
            location2List.add((Location) obj);
        }
        typeList = objectListYML.getStringList("teleporterTypeList");
        List<String> effectList = new ArrayList<>();



        //Debug Players


        for (String s : debugPlayerListYML.getStringList("debugPlayerList")) {
            ImportiantMethods.DEBUG_PLAYER_LIST.add(Bukkit.getOfflinePlayer(UUID.fromString(s)));
        }
    }


}
