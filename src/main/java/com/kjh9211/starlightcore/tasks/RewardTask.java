package com.kjh9211.starlightcore.tasks;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class RewardTask extends BukkitRunnable {

    @Override
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            // Skript에서는 if를 여러 번 썼지만, or 조건으로 합치는 것이 더 효율적입니다.
            if (player.hasPermission("rank.netherite") ||
                    player.hasPermission("rank.diamond") ||
                    player.hasPermission("rank.gold")) {

                // execute console command "economy give %loop-player% 20000"
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "economy give " + player.getName() + " 20000");
            }
        }
    }
}