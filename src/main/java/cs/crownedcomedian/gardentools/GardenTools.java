package cs.crownedcomedian.gardentools;

import org.bukkit.plugin.java.JavaPlugin;


public class GardenTools extends JavaPlugin {
    
    //MARK: onEnable
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new GreenThumb(), GardenTools.this);
        getServer().getPluginManager().registerEvents(new TreeChopper(), GardenTools.this);
        GardenTools.this.getCommand("greenthumb").setExecutor(new GreenThumb());
        GardenTools.this.getCommand("chop").setExecutor(new TreeChopper());
        TreeChopper.enable(this);
        
        getLogger().info(getDescription().getName() + " has been enabled!");
    }

    @Override
    public void onDisable() {
        TreeChopper.disable();
        
        getLogger().info(getDescription().getName() + " has been disabled!");
    }
    
}
