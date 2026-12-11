package org.Omaresz.dungin.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.Omaresz.dungin.DungeonMobs;
import org.Omaresz.dungin.Dungin;
import org.Omaresz.dungin.ImportiantMethods;
import org.Omaresz.dungin.MobSpawner;

import java.util.List;

public class CTLCommands implements BasicCommand {
    @Override
    public void execute(CommandSourceStack commandSourceStack, String[] args) {
        if (args[0].equals("activate")) {

        }
    }
    @Override
    public List<String> suggest(CommandSourceStack source, String[] args) {
            if (args.length == 0) {
                ImportiantMethods.broadcast("pass0");
                return List.of("activate", "deactivate", "toggle", "save", "die");
            } else if (args[1].equals("deactivate")) {
                if (args.length == 1) {
                    return ;
                }
            }
        return null;
    }

}
