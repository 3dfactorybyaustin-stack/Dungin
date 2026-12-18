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
        List<String> spawnerIdList = new ArrayList<>();
        List<Location> spawnerLocationList = new ArrayList<>();
        List<String> spawnerEntityList = new ArrayList<>();
        List<String> spawnerTypeList = new ArrayList<>();
        List<Integer> spawnerSpawnCountList = new ArrayList<>();

        for (MobSpawner spawner : Dungin.MOD_SPAWNER_LIST) {
            spawnerIdList.add(spawner.getId());
            spawnerLocationList.add(spawner.getLocation());
            spawnerEntityList.add(spawner.getMob());
            spawnerTypeList.add(spawner.getType());
            spawnerSpawnCountList.add(spawner.getSpawnCount());
        }

        objectListYML.set("spawnerIdList", spawnerIdList);
        objectListYML.set("spawnerLocationList", spawnerLocationList);
        objectListYML.set("spawnerEntityList", spawnerEntityList);
        objectListYML.set("spawnerTypeList", spawnerTypeList);
        objectListYML.set("spawnerSpawnCountList", spawnerSpawnCountList);

        //Teleporters
        List<String> teleporterIdList = new ArrayList<>();
        List<Location> teleporterLocationList = new ArrayList<>();
        List<Location> location2List = new ArrayList<>();
        List<String> teleporterTypeList = new ArrayList<>();
        List<String> teleporterEffectList = new ArrayList<>();
        List<Double> teleporerSizeList = new ArrayList<>();
        List<Double> teleporterSize2List = new ArrayList<>();

        for (Teleporter obj : Dungin.TELEPORTER_LIST){
            teleporterIdList.add(obj.getId());
            teleporterLocationList.add(obj.getLoc1());
            location2List.add(obj.getLoc2());
            teleporterTypeList.add(obj.getType());
            teleporterEffectList.add(obj.getEffects());
            teleporerSizeList.add(obj.getLocSize1());
            teleporterSize2List.add(obj.getLocSize2());
        }

        objectListYML.set("teleporterIdList", teleporterIdList);
        objectListYML.set("teleporterLocation1List", teleporterLocationList);
        objectListYML.set("teleporterLocation2List", location2List);
        objectListYML.set("teleporterTypeList", teleporterTypeList);
        objectListYML.set("teleporterEffectList", teleporterEffectList);
        objectListYML.set("teleporterSize1List", teleporerSizeList);
        objectListYML.set("teleporterSize2List", teleporterSize2List);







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
        List<String> spawnerIdList = objectListYML.getStringList("spawnerIdList");
        List<Location> spawnerLocationList = new ArrayList<>();
        for (Object obj : objectListYML.getList("spawnerLocationList", List.of())) {
            spawnerLocationList.add((Location) obj);
        }
        List<String> spawnerEntityList = objectListYML.getStringList("spawnerEntityList");
        List<String> spawnerTypeList = objectListYML.getStringList("spawnerTypeList");
        List<Integer> spawnCountList = objectListYML.getIntegerList("spawnerSpawnCountList");

        Dungin.MOD_SPAWNER_LIST.clear();
        for (int i = 0; i < spawnerIdList.size(); i++) {
            new MobSpawner(spawnerIdList.get(i), spawnerLocationList.get(i), spawnerEntityList.get(i), spawnerTypeList.get(i), spawnCountList.get(i), false);
        }

        //Teleporters
        List<String> teleporterIdList = objectListYML.getStringList("teleporterIdList");
        List<Location> teleporterLocationList = new ArrayList<>();
        for (Object obj : objectListYML.getList("teleporterLocation1List", List.of())) {
            teleporterLocationList.add((Location) obj);
        }
        List<Location> teleporterLocation2List = new ArrayList<>();
        for (Object obj : objectListYML.getList("teleporterLocation2List", List.of())) {
            teleporterLocation2List.add((Location) obj);
        }

        List<String> teleporterTypeList = objectListYML.getStringList("teleporterTypeList");
        List<String> teleporterEffectList = objectListYML.getStringList("teleporterEffectList");
        List<Double> teleporterSize1List = objectListYML.getDoubleList("teleporterSize1List");
        List<Double> teleporterSize2List = objectListYML.getDoubleList("teleporterSize2List");
        for (int i = 0;i < teleporterIdList.size(); i++) {
            new Teleporter(teleporterIdList.get(i), teleporterLocationList.get(i), teleporterLocation2List.get(i), teleporterSize1List.get(i), teleporterSize2List.get(i), teleporterTypeList.get(i), teleporterEffectList.get(i));
        }



        //Debug Players


        for (String s : debugPlayerListYML.getStringList("debugPlayerList")) {
            ImportiantMethods.DEBUG_PLAYER_LIST.add(Bukkit.getOfflinePlayer(UUID.fromString(s)));
        }
    }


}
