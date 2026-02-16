package com.retopia.rcolorfulnames;

import org.bukkit.plugin.java.JavaPlugin;

public class RColorfulNames extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new AnvilListener(this), this);
        getLogger().info("RColorfulNames has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("RColorfulNames has been disabled.");
    }
}
