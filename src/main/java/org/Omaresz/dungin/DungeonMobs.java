package org.Omaresz.dungin;

import com.sun.source.tree.ImportTree;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Zombie;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import javax.naming.Name;
import java.util.List;

public class DungeonMobs {
    public static Location dummyLocation;
    public static World baseWorld;


    public static NamespacedKey DUNGEON_MOB;
    public static NamespacedKey DUNGEON_MOB_SPAWNER;

    public static List<String> MOB_LIST;


    public static void oneTimeSetup(Plugin plugin){
        baseWorld = Bukkit.getWorlds().getFirst();
        dummyLocation = new Location(baseWorld, 0, 0, 0);

        DUNGEON_MOB_SPAWNER = new NamespacedKey(plugin, "dungin_dungeonMobSpawner");
        DUNGEON_MOB = new NamespacedKey(plugin, "dungin_dungeonMob");
        MOB_LIST = List.of("basicZombie", "armoredZombie");

    }


    public static void spawnDungeonMob(Location loc, String s, MobSpawner spawner) {
        if (s.equals("basicZombie")) {
            baseWorld.spawn(loc, Zombie.class, mob -> {
                mob.getEquipment().clear();
                mob.getAttribute(Attribute.MAX_HEALTH).setBaseValue(30);
                mob.customName(MiniMessage.miniMessage().deserialize("<red><!italic>Zombie"));
                mob.getPersistentDataContainer().set(DUNGEON_MOB, PersistentDataType.STRING, "basicZombie");
                ImportiantMethods.broadcast(spawner.getId());
                ImportiantMethods.broadcast(spawner.getMob().toString());
                mob.getPersistentDataContainer().set(DUNGEON_MOB_SPAWNER, PersistentDataType.STRING, spawner.getId());
                spawner.addMob(mob);

            });
        } else if (s.equals("armoredZombie")) {
            baseWorld.spawn(loc, Zombie.class, mob -> {
                mob.getAttribute(Attribute.ATTACK_DAMAGE).setBaseValue(1);
                mob.setShouldBurnInDay(false);
                mob.setRiptiding(true);
                mob.getEquipment().clear();
                mob.getEquipment().setHelmet(new ItemStack(Material.ACACIA_BOAT));
                spawner.addMob(mob);

            });
        }
    }


    public static List<String> getMobList() {
        return MOB_LIST;
    }
}
