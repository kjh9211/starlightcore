package com.kjh9211.starlightcore.commands;

import com.kjh9211.starlightcore.Starlightcore;
import com.kjh9211.starlightcore.utils.ChatUtil;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class KeepCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("플레이어만 사용할 수 있는 명령어입니다.");
            return true;
        }

        if (args.length == 0) {
            player.sendMessage(ChatUtil.format("&c사용법: /keepcmd <inv | xp>"));
            return true;
        }

        Economy econ = Starlightcore.getEconomy();
        if (econ.getBalance(player) < 50000) {
            player.sendMessage(ChatUtil.format("&c돈이 부족합니다."));
            return true;
        }

        String type = args[0].toLowerCase();
        if ("inv".equals(type)) {
            econ.withdrawPlayer(player, 50000);
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission settemp essentials.keepinv true 50m");
            player.sendMessage(ChatUtil.format("&a50분간 인벤토리가 보호됩니다."));
        } else if ("xp".equals(type)) {
            econ.withdrawPlayer(player, 50000);
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission settemp essentials.keepxp true 50m");
            player.sendMessage(ChatUtil.format("&a50분간 경험치가 보호됩니다."));
        } else {
            player.sendMessage(ChatUtil.format("&c알 수 없는 인수입니다. 'inv' 또는 'xp'를 사용해주세요."));
        }
        return true;
    }
}