package com.retopia.rcolorfulnames;

import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class AnvilListener implements Listener {

    private final RColorfulNames plugin;

    public AnvilListener(RColorfulNames plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPrepareAnvil(PrepareAnvilEvent event) {
        AnvilInventory inventory = event.getInventory();
        ItemStack item = inventory.getItem(0);
        if (item == null)
            return;

        String rename = inventory.getRenameText();

        // Check if we're renaming or if the item already has a colored name
        boolean isRenaming = rename != null && !rename.isEmpty();
        boolean hasColoredName = false;
        String existingName = null;

        if (item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
            existingName = item.getItemMeta().getDisplayName();
            hasColoredName = existingName.contains("§");
        }

        // If not renaming and no colored name to preserve, let Minecraft handle it
        if (!isRenaming && !hasColoredName)
            return;

        // If renaming, check permission
        if (isRenaming && !event.getView().getPlayer().hasPermission("rcolorfulnames.use")) {
            event.getView().getPlayer().sendMessage(ChatColor.RED + "You don't have permission to use colored names.");
            return;
        }

        // Get the result item (may already have enchantments applied)
        ItemStack result = event.getResult();
        if (result == null) {
            result = item.clone();
        }

        ItemMeta meta = result.getItemMeta();
        if (meta != null) {
            if (isRenaming) {
                // Apply new colored name
                String coloredName = ChatColor.translateAlternateColorCodes('&', rename);
                meta.setDisplayName(coloredName);
            } else if (hasColoredName) {
                // Preserve existing colored name
                meta.setDisplayName(existingName);
            }
            result.setItemMeta(meta);
        }
        event.setResult(result);
    }
}
