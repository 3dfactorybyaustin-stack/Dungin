package org.Omaresz.dungin.backend;

import com.sun.source.tree.ImportTree;
import org.Omaresz.dungin.Dungin;
import org.Omaresz.dungin.MobSpawner;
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

        objectListYML.set("idList", idList);
        objectListYML.set("locationList", locationList);
        objectListYML.set("entityList", entityList);
        objectListYML.set("typeList", typeList);
        objectListYML.set("spawnCountList", spawnCountList);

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
        List<String> idList = objectListYML.getStringList("idList");
        List<Location> locationList = new ArrayList<>();
        for (Object obj : objectListYML.getList("locationList", List.of())) {
            locationList.add((Location) obj);
        }
        List<String> entityList = objectListYML.getStringList("entityList");
        List<String> typeList = objectListYML.getStringList("typeList");
        List<Integer> spawnCountList = objectListYML.getIntegerList("spawnCountList");

        Dungin.MOD_SPAWNER_LIST.clear();
        for (int i = 0; i < idList.size(); i++) {
            Dungin.MOD_SPAWNER_LIST.add(new MobSpawner(idList.get(i), locationList.get(i), entityList.get(i), typeList.get(i), spawnCountList.get(i), false));
        }

        //Debug Players


        for (String s : debugPlayerListYML.getStringList("debugPlayerList")) {
            ImportiantMethods.DEBUG_PLAYER_LIST.add(Bukkit.getOfflinePlayer(UUID.fromString(s)));
        }
    }


}
