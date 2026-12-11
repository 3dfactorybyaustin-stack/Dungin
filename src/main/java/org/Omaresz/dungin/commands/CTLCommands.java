package org.Omaresz.dungin.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.Omaresz.dungin.DungeonMobs;
import org.Omaresz.dungin.Dungin;
import org.Omaresz.dungin.ImportiantMethods;
import org.Omaresz.dungin.MobSpawner;
import org.bukkit.entity.Player;

import java.util.List;

public class CTLCommands implements BasicCommand {
    @Override
    public void execute(CommandSourceStack commandSourceStack, String[] args) {
        if (args[0].equals("deactivate")) {
            if (ImportiantMethods.NAMESPACE.contains(args[1])) {
                ImportiantMethods.deactivateObject(args[1]);
                ImportiantMethods.dunginMessage((Player) (commandSourceStack.getExecutor()), "object deactivated", "success");
            } else {
                ImportiantMethods.dunginMessage((Player) (commandSourceStack.getExecutor()), "unknown object", "warn");
            }
        } else if (args[0].equals("debug")) {
            ImportiantMethods.broadcast(MobSpawner.SPAWNER_MAP.get("test").getMobList().toString());
        }
    }
    @Override
    public List<String> suggest(CommandSourceStack source, String[] args) {
            if (args.length == 0) {
                ImportiantMethods.broadcast("pass0");
                return List.of("activate", "deactivate", "toggle", "save", "debug");
            } else if (args.length == 2){
                if (args[0].equals("deactivate")) {
                    return ImportiantMethods.NAMESPACE;
                }
            }
        return List.of("");
    }

}
