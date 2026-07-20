package cs.crownedcomedian.gardentools;

import org.bukkit.plugin.Plugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;


public class GreenThumb implements CommandExecutor, Listener {
    private static final int DURATION = 300;
    private static final Set<Player> gardeners = new HashSet<>();

    //MARK: greenThumb
    public static void greenThumb(Player gardener, Plugin plugin) {
        gardeners.add(gardener);
        gardener.sendMessage("you now have a green thumb!");

        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            gardeners.remove(gardener);
            gardener.sendMessage("no more");
        }, DURATION);
    }

    //MARK: onCommand
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(command.getName().equalsIgnoreCase("greenthumb")) {
            if(args.length == 0) {
                if(sender instanceof Player) {
                    greenThumb((Player) sender, Bukkit.getPluginManager().getPlugin("GardenTools"));

                    return true;
                }

                return false;
            }

            for(String arg : args) {
                greenThumb(Bukkit.getPlayer(arg), Bukkit.getPluginManager().getPlugin("GardenTools"));
            }
        }

        return true;
    }

    //MARK: onInteract
    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        if(gardeners.contains(e.getPlayer())) {
            e.getClickedBlock().applyBoneMeal(e.getBlockFace());
        }
    }
}
