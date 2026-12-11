package org.Omaresz.dungin;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.plugin.java.JavaPlugin;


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


}