package com.kjh9211.starlightcore.listeners;

import com.kjh9211.starlightcore.Starlightcore;
import com.kjh9211.starlightcore.utils.ChatUtil;
import io.papermc.paper.advancement.AdvancementDisplay;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.advancement.Advancement;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerAdvancementDoneEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

import java.util.concurrent.ThreadLocalRandom;

public class PlayerListener implements Listener {

    // rank.sk: on join
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        if (player.hasPermission("rank.netherite") && !player.isOp()) {
            for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_1, SoundCategory.MASTER, 1.0f, 0.525f);
            }
        }
    }

    // menu.sk: on swap hand items
    @EventHandler
    public void onSwapHand(PlayerSwapHandItemsEvent event) {
        Player player = event.getPlayer();
        if (player.isSneaking()) {
            event.setCancelled(true);
            player.performCommand("menu");
        }
    }

    // =============================================================
    // == 추가된 기능 (-advancement.sk)
    // =============================================================
    @EventHandler
    public void onAdvancementDone(PlayerAdvancementDoneEvent event) {
        Player player = event.getPlayer();
        Advancement advancement = event.getAdvancement();

        // 레시피 잠금 해제와 같이 화면에 표시되지 않는 기술적인 도전과제는 무시
        AdvancementDisplay display = advancement.getDisplay();
        if (display == null) {
            return;
        }

        // 1 ~ 50000 사이의 랜덤 정수 생성
        int amount = ThreadLocalRandom.current().nextInt(1, 50001);

        // Vault API를 통해 돈 지급
        Economy econ = Starlightcore.getEconomy();
        if (econ != null) {
            econ.depositPlayer(player, amount);
        }

        // 도전과제 이름 가져오기 및 메시지 전송
        String advancementName = LegacyComponentSerializer.legacySection().serialize(display.title());
        player.sendMessage(ChatUtil.format("&f%s&r를 달성하여 &a%d&r원을 받았습니다.".formatted(advancementName, amount)));
    }
}