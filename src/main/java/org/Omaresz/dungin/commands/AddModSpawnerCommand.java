package org.Omaresz.dungin.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.Omaresz.dungin.DungeonMobs;
import org.Omaresz.dungin.Dungin;
import org.Omaresz.dungin.ImportiantMethods;
import org.Omaresz.dungin.MobSpawner;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;


public class AddModSpawnerCommand implements BasicCommand {


    @Override
    public void execute(CommandSourceStack commandSourceStack, String[] args) {
        if (args.length > 4) {
            Location loc = commandSourceStack.getLocation();
            Dungin.MOD_SPAWNER_LIST.add(new MobSpawner(args[0], new Location(DungeonMobs.baseWorld,
                    loc.getX(),
                    loc.getY(),
                    loc.getZ()
            ), args[1], Integer.parseInt(args[2]), args[3], Integer.parseInt(args[4])));
            ImportiantMethods.buildSpawnerTicks(JavaPlugin.getPlugin(Dungin.class));
        }
        else commandSourceStack.getExecutor().sendMessage(MiniMessage.miniMessage().deserialize("<red><italic>Invalid Arguments"));
    }

    @Override
    public List<String> suggest(CommandSourceStack source, String[] args) {
        switch (args.length) {
            case 0: return List.of("name");
            case 2: return DungeonMobs.getMobList();
            case 3: return List.of("delay(Ticks");
            case 4: return MobSpawner.getTypeList();
            case 5: return List.of("spawnCount");
        }
        return null;
    }
}