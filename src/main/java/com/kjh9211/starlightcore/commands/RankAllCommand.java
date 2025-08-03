// RankAllCommand.java
package com.kjh9211.starlightcore.commands;

import com.kjh9211.starlightcore.utils.ChatUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class RankAllCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        sender.sendMessage(ChatUtil.format("&a모든 온라인 플레이어에게 랭크를 지급합니다..."));
        for (Player player : Bukkit.getOnlinePlayers()) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent addtemp netherite 1mo");
        }
        sender.sendMessage(ChatUtil.format("&a작업이 완료되었습니다."));
        return true;
    }
}