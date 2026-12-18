package org.Omaresz.dungin.commands;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.Omaresz.dungin.DungeonMobs;
import org.Omaresz.dungin.Dungin;
import org.Omaresz.dungin.MobSpawner;
import org.Omaresz.dungin.backend.ImportiantMethods;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class AddMobSpawnerBukkitCommand implements TabCompleter, TabExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (args.length > 2) {
            if (ImportiantMethods.NAMESPACE.contains(args[0])){
                ImportiantMethods.dunginMessage((Player) (sender), "object id already in namespace", "warn");
                return false;
            } else if (!DungeonMobs.getMobList().contains(args[1])){
                ImportiantMethods.dunginMessage((Player) (sender), "Dungin mob does not exist", "warn");
                return false;
            }
            Location loc = ((Player) sender).getLocation();
            new MobSpawner(args[0], new Location(DungeonMobs.baseWorld,
                    loc.getX(),
                    loc.getY(),
                    loc.getZ()
            ), args[1], args[2], Integer.parseInt(args[3]), true);
            //ImportiantMethods.buildSpawnerTicks(JavaPlugin.getPlugin(Dungin.class));
            ImportiantMethods.dunginMessage((Player) sender, "created '<gray>" + args[0] + "<green>' spawner object", "success");
        }
        else sender.sendMessage(MiniMessage.miniMessage().deserialize("<red><italic>Invalid Arguments"));
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length > 0){
            if (ImportiantMethods.NAMESPACE.contains(args[0])) ((Player) sender).sendActionBar(MiniMessage.miniMessage().deserialize("<red>ID Already In NameSpace"));
            else ((Player) sender).sendActionBar(MiniMessage.miniMessage().deserialize("<green>ID Available"));
        }
        switch (args.length) {
            case 0, 1: return List.of("name");
            case 2: return DungeonMobs.getMobList();
            case 3: return MobSpawner.getTypeList();
            case 4: return List.of("spawnCount");
        }
        return List.of("");
    }
}
