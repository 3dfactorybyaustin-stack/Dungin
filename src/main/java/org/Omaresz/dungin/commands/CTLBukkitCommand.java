package org.Omaresz.dungin.commands;

import org.Omaresz.dungin.MobSpawner;
import org.Omaresz.dungin.Teleporter;
import org.Omaresz.dungin.backend.DunginFiles;
import org.Omaresz.dungin.backend.ImportiantMethods;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.util.List;

public class CTLBukkitCommand implements TabCompleter, TabExecutor {


    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) return false;
        if (args[0].equals("deactivate")) {
            if (ImportiantMethods.NAMESPACE.contains(args[1])) {
                ImportiantMethods.deactivateObject(args[1]);
                ImportiantMethods.dunginMessage((Player) (sender), "object deactivated", "success");
            } else {
                ImportiantMethods.dunginMessage((Player) (sender), "unknown object", "warn");
            }
        }


        else if (args[0].equals("activate")) {
            if (ImportiantMethods.NAMESPACE.contains(args[1])) {
                ImportiantMethods.activateObject(args[1]);
                ImportiantMethods.dunginMessage((Player) (sender), "object activated", "success");
            } else {
                ImportiantMethods.dunginMessage((Player) (sender), "unknown object", "warn");
            }
        }




        else if (args[0].equals("debug")) {
            ImportiantMethods.broadcast(ImportiantMethods.DEBUG_PLAYER_LIST.get(0).getName().toString());
        }



        else if (args[0].equals("toggledebug")) {
            if (!ImportiantMethods.DEBUG_PLAYER_LIST.contains((Player) sender)) {
                ImportiantMethods.DEBUG_PLAYER_LIST.add(Bukkit.getOfflinePlayer(((Player) sender).getUniqueId()));
                ImportiantMethods.dunginMessage((Player)sender, "You are now on the Debug Broadcast List", "success");
            }
            else {
                ImportiantMethods.removeDebugPlayer((Player) sender);
                ImportiantMethods.dunginMessage((Player)sender, "You are no longer on the Debug Broadcast List", "success");

            }
        }


        else if (args[0].equals("status")) {
            if (args.length == 2) {
                ImportiantMethods.dunginMessage((Player) sender, "Object Active Status: " + ImportiantMethods.getStatus(args[1]), "success");
            } else ImportiantMethods.dunginMessage((Player) sender, "Unknown Object", "warn");
        }
        else if (args[0].equals("load")) {
            if (!(args.length > 1)) {
                ImportiantMethods.dunginMessage((Player) sender, "Dont do this unless you know what you are doing! THIS WILL CLEAR ANY UNSAVED CHANGES! - <grey> Run with -f to bypass this message", "warn");
            }
            if (args[1].equals("-f")) {
                DunginFiles.loadFile();
                ImportiantMethods.dunginMessage((Player) sender, "All Files loaded from memory", "success");
            }
            else ImportiantMethods.dunginMessage((Player) sender, "Dont do this unless you know what you are doing! THIS WILL CLEAR ANY UNSAVED CHANGES! - <grey> Run with -f to bypass this message", "warn");

        } else if (args[0].equals("save")) {
            try {
                DunginFiles.saveFile();
                ImportiantMethods.dunginMessage((Player) sender, "All Files saved to memory", "success");
            } catch (IOException e) {
                ImportiantMethods.dunginDevBroadcast("Save attempt failed");
                throw new RuntimeException(e);
            }
        } else if (args[0].equals("spawners")) {
            if (args.length > 0) {
                if (args[1].equals("purge")) {
                    MobSpawner.purgeAll();
                    MobSpawner.spawnAll();
                } else ImportiantMethods.dunginMessage((Player) sender, "Unknown operation", "warn");
            } else ImportiantMethods.dunginMessage((Player) sender, "No operation specified", "warn");
        }



        else if (args[0].equals("remove")) {
            if (args.length > 0) {
                if (ImportiantMethods.NAMESPACE.contains(args[1])) {
                    ImportiantMethods.removeObject(args[1]);
                    ImportiantMethods.dunginMessage((Player) sender, "Object removed and namespace entry opened", "success");
                } else ImportiantMethods.dunginMessage((Player) sender, "Unknown object", "warn");
            } else ImportiantMethods.dunginMessage((Player) sender, "Object not specified", "warn");
        }

        // attempting to write more readable code
        else if (args[0].equals("edit")){
            if (!(args.length > 1)) {
                ImportiantMethods.dunginMessage((Player) sender, "Object not specified", "warn");
                return false;
            }
            if (!ImportiantMethods.NAMESPACE.contains(args[1])) {
                ImportiantMethods.dunginMessage((Player) sender, "Unknown object", "warn");
                return false;
            }
            if (!(args.length > 2)) {
                ImportiantMethods.dunginMessage((Player) sender, "No operation specified", "warn");
                return false;
            }
            String arg1;
            String arg2;
            if (args.length > 4) {
                arg1 = args[3];
                arg2 = args[4];
            } else if (args.length > 3){
                arg1 = args[3];
                arg2 = "";
            } else {
                arg1 = "";
                arg2 = "";
            }
            ImportiantMethods.editObject(args[1], args[2], arg1, arg2, (Player) sender);

        } else if (args[0].equals("build")) {
            if (args.length == 1) {
                ImportiantMethods.dunginMessage((Player) sender, "object not specified", "warn");
                return false;
            }
            if (!ImportiantMethods.NAMESPACE.contains(args[1])) {
                ImportiantMethods.dunginMessage((Player) sender, "unknown object", "warn");
                return false;
            }
            ImportiantMethods.buildObject(args[1]);
            ImportiantMethods.dunginMessage((Player) sender, "object build attempted", "success");
        }
        return true;
    }




    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        //if (args[0].equals("kill")) ((Player) sender).kill(); //yes this does work


        if (args.length == 0 || args.length == 1) {
            return List.of("activate", "deactivate", "save", "toggledebug", "status", "load", "spawners", "remove", "edit", "build");
        }
        else if (args[0].equals("edit")) {
            if (args.length == 2) return ImportiantMethods.NAMESPACE;
            else if (args.length == 3) return ImportiantMethods.getEditList(ImportiantMethods.OBJECT_MAP.get(args[1]));
            else if (args.length == 4) {
                if (args[3].equals("type")) return Teleporter.typeList;
                else if (args[3].equals("effects")) ;
            }
//dctl edit name type
        }
        else if (args[0].equals("build")) return ImportiantMethods.toBuildList;


        // namespace refreneces
        else if (args.length == 2){

            if (args[0].equals("deactivate") || args[0].equals("activate") || args[0].equals("remove") || args[0].equals("status")) {
                    return ImportiantMethods.NAMESPACE;
                }


                else if (args[0].equals("spawners")) {
                    return MobSpawner.OPERATIONLIST;
                }


            }

        return List.of("");
        }
    }

