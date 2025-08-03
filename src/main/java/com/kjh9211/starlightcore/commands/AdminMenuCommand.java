// AdminMenuCommand.java
package com.kjh9211.starlightcore.commands;

import com.kjh9211.starlightcore.managers.GUIManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class AdminMenuCommand implements CommandExecutor {
    private final GUIManager guiManager;
    public AdminMenuCommand(GUIManager guiManager) { this.guiManager = guiManager; }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (sender instanceof Player player) {
            guiManager.openAdminMenuGUI(player);
        }
        return true;
    }
}