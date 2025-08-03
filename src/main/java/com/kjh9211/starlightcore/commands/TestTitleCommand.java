// TestTitleCommand.java
package com.kjh9211.starlightcore.commands;

import com.kjh9211.starlightcore.utils.ChatUtil;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class TestTitleCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        Component actionBar = ChatUtil.format("&e&ld&fa&1n&9b&4i&91&b0&e1&54&r님이 입장하셨습니다");
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendActionBar(actionBar);
        }
        return true;
    }
}