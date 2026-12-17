package org.Omaresz.dungin.commands;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.Omaresz.dungin.Teleporter;
import org.Omaresz.dungin.backend.ImportiantMethods;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class AddTeleporterBukkitCommand implements TabExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        Player p = ((Player) sender);
        if (args.length == 0) {
          ImportiantMethods.dunginMessage(p, "ID not specified", "warn");
          return false;
        }
        if (args.length == 1) {
            new Teleporter(args[0], p.getLocation());
            ImportiantMethods.dunginMessage(p, "created '<gray>" + args[0] + "<green>' teleporter object", "success");

        }


        return false;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length > 0){
            if (ImportiantMethods.NAMESPACE.contains(args[0])) ((Player) sender).sendActionBar(MiniMessage.miniMessage().deserialize("<red>ID Already In NameSpace"));
            else ((Player) sender).sendActionBar(MiniMessage.miniMessage().deserialize("<green>ID Available"));
        }
        return List.of("name");
    }
}
