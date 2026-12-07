package org.Omaresz.dungin;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;


public class AddModSpawnerCommand implements BasicCommand {

    @Override
    public void execute(CommandSourceStack commandSourceStack, String[] args) {
        Dungin.MOD_SPAWNER_LIST.add(new MobSpawner(new Location(commandSourceStack.getExecutor().getWorld(),
                Integer.parseInt(args[0]),
                Integer.parseInt(args[0]),
                Integer.parseInt(args[0])
        ), Dungin.BASIC_ZOMBIE, 20));
    }


}