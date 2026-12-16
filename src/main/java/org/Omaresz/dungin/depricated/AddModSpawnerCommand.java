package org.Omaresz.dungin.depricated;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.Omaresz.dungin.DungeonMobs;
import org.Omaresz.dungin.Dungin;
import org.Omaresz.dungin.backend.ImportiantMethods;
import org.Omaresz.dungin.MobSpawner;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.List;


public class AddModSpawnerCommand implements BasicCommand {


    //DEPRICATED METHOD

    @Override
    public void execute(CommandSourceStack commandSourceStack, String[] args) {
        if (args.length > 2) {
            if (ImportiantMethods.NAMESPACE.contains(args[0])){
                ImportiantMethods.dunginMessage((Player) (commandSourceStack.getExecutor()), "object id already in namespace", "warn");
                return;
            } else if (!DungeonMobs.getMobList().contains(args[1])){
                ImportiantMethods.dunginMessage((Player) (commandSourceStack.getExecutor()), "Dungin mob does not exist", "warn");
                return;
            }
            Location loc = commandSourceStack.getLocation();
            Dungin.MOD_SPAWNER_LIST.add(new MobSpawner(args[0], new Location(DungeonMobs.baseWorld,
                    loc.getX(),
                    loc.getY(),
                    loc.getZ()
            ), args[1], args[2], Integer.parseInt(args[3]), true));
            //ImportiantMethods.buildSpawnerTicks(JavaPlugin.getPlugin(Dungin.class));
            ImportiantMethods.dunginMessage((Player) (commandSourceStack.getExecutor()), "created '<gray>" + args[0] + "<green>' spawner object", "success");
        }
        else commandSourceStack.getExecutor().sendMessage(MiniMessage.miniMessage().deserialize("<red><italic>Invalid Arguments"));
    }

    @Override
    public List<String> suggest(CommandSourceStack source, String[] args) {
        switch (args.length) {
            case 0, 1: return List.of("name");
            case 2: return DungeonMobs.getMobList();
            case 3: return MobSpawner.getTypeList();
            case 4: return List.of("spawnCount");
            default: return List.of("name");
        }
    }
}