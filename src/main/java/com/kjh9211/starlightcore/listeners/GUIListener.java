package com.kjh9211.starlightcore.listeners;

import com.kjh9211.starlightcore.Starlightcore;
import com.kjh9211.starlightcore.managers.GUIManager;
import com.kjh9211.starlightcore.utils.ChatUtil;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GUIListener implements Listener {

    private final GUIManager guiManager;
    private final Map<UUID, String> rankAction = new HashMap<>();
    private final Map<UUID, String> selectedPlayer = new HashMap<>();

    public GUIListener(GUIManager guiManager) {
        this.guiManager = guiManager;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();
        String title = LegacyComponentSerializer.legacyAmpersand().serialize(event.getView().title());

        if (event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR) {
            return;
        }

        // GUI 제목을 비교하여 어떤 메뉴인지 확인하고 로직 처리
        String menuTitle = LegacyComponentSerializer.legacyAmpersand().serialize(ChatUtil.format(GUIManager.MENU_TITLE));
        String adminMenuTitle = LegacyComponentSerializer.legacyAmpersand().serialize(ChatUtil.format(GUIManager.ADMIN_MENU_TITLE));
        String rankMainTitle = LegacyComponentSerializer.legacyAmpersand().serialize(ChatUtil.format(GUIManager.RANK_MAIN_TITLE));
        String rankPlayerSelectTitle = LegacyComponentSerializer.legacyAmpersand().serialize(ChatUtil.format(GUIManager.RANK_PLAYER_SELECT_TITLE));
        String rankSelectTitle = LegacyComponentSerializer.legacyAmpersand().serialize(ChatUtil.format(GUIManager.RANK_SELECT_TITLE));


        if (title.equals(menuTitle)) {
            handleMainMenuClick(event);
        } else if (title.equals(adminMenuTitle)) {
            handleAdminMenuClick(event);
        } else if (title.equals(rankMainTitle)) {
            handleRankMainClick(event);
        } else if (title.equals(rankPlayerSelectTitle)) {
            handleRankPlayerSelectClick(event);
        } else if (title.equals(rankSelectTitle)) {
            handleRankSelectClick(event);
        }
    }

    private void handleMainMenuClick(InventoryClickEvent event) {
        event.setCancelled(true);
        Player player = (Player) event.getWhoClicked();
        int slot = event.getSlot();

        player.closeInventory();
        switch (slot) {
            case 12 -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "iapack " + player.getName());
            case 13 -> {
                String location = "X: %d Y: %d Z: %d".formatted(
                        player.getLocation().getBlockX(),
                        player.getLocation().getBlockY(),
                        player.getLocation().getBlockZ()
                );
                Bukkit.broadcast(ChatUtil.format("&a%s님이 좌표를 공유했습니다.".formatted(player.getName())));
                Bukkit.broadcast(ChatUtil.format(location));
            }
            case 14 -> player.performCommand("uar time");
            case 21 -> player.performCommand("hs upgrade");
            case 22 -> player.performCommand("warp spawn");
            case 23 -> player.performCommand("shop");
            case 30 -> player.performCommand("enderchest");
            case 31 -> {
                Bukkit.broadcast(ChatUtil.format("&a%s님이 추천 링크를 호출했습니다.".formatted(player.getName())));
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "broadcast https://minelist.kr/servers/16387-betelgeuse.mcv.kr/votes/new");
            }
            case 32 -> player.performCommand("bp");
            case 39 -> player.performCommand("pshop");
            case 43 -> {
                if(player.hasPermission("starlight.admin")) {
                    Bukkit.getScheduler().runTaskLater(Starlightcore.getInstance(), () -> player.performCommand("adminmenu"), 1L);
                }
            }
            case 48 -> player.performCommand("keepcmd inv");
            case 49 -> player.performCommand("keepcmd xp");
            case 50 -> {
                player.performCommand("keepcmd inv");
                player.performCommand("keepcmd xp");
            }
        }
    }

    private void handleAdminMenuClick(InventoryClickEvent event) {
        event.setCancelled(true);
        Player player = (Player) event.getWhoClicked();
        int slot = event.getSlot();

        player.closeInventory();
        switch (slot) {
            case 12 -> player.sendMessage(ChatUtil.format("&e<click:suggest_command:/uar now>여기</click>&r를 눌러 서버 리부트 시간을 설정하세요"));
            case 21 -> player.performCommand("antixray");
            case 22 -> player.performCommand("ia");
            case 23 -> player.performCommand("iazip");
            case 30 -> player.performCommand("rank");
        }
    }

    private void handleRankMainClick(InventoryClickEvent event) {
        event.setCancelled(true);
        Player player = (Player) event.getWhoClicked();
        int slot = event.getSlot();

        String action = null;
        switch (slot) {
            case 11 -> action = "give";
            case 13 -> action = "remove";
            case 15 -> action = "check";
        }

        if (action != null) {
            rankAction.put(player.getUniqueId(), action);
            guiManager.openRankPlayerSelectGUI(player);
        }
    }

    private void handleRankPlayerSelectClick(InventoryClickEvent event) {
        event.setCancelled(true);
        Player player = (Player) event.getWhoClicked();
        ItemStack clickedItem = event.getCurrentItem();

        if (clickedItem.getType() == Material.PLAYER_HEAD && clickedItem.hasItemMeta()) {
            SkullMeta meta = (SkullMeta) clickedItem.getItemMeta();
            if (meta.hasOwner()) {
                String targetName = meta.getOwningPlayer().getName();
                selectedPlayer.put(player.getUniqueId(), targetName);
                String action = rankAction.get(player.getUniqueId());

                if ("give".equals(action) || "remove".equals(action)) {
                    guiManager.openRankSelectGUI(player);
                } else if ("check".equals(action)) {
                    player.closeInventory();
                    player.sendMessage(ChatUtil.format("&b%s님의 랭크 정보를 콘솔에 출력했습니다.".formatted(targetName)));
                    player.performCommand("lp user " + targetName + " parent info");
                    rankAction.remove(player.getUniqueId());
                    selectedPlayer.remove(player.getUniqueId());
                }
            }
        }
    }

    private void handleRankSelectClick(InventoryClickEvent event) {
        event.setCancelled(true);
        Player player = (Player) event.getWhoClicked();
        ItemStack clickedItem = event.getCurrentItem();
        String clickedRank = ChatColor.stripColor(LegacyComponentSerializer.legacyAmpersand().serialize(clickedItem.getItemMeta().displayName()));

        String targetName = selectedPlayer.get(player.getUniqueId());
        String action = rankAction.get(player.getUniqueId());

        if (targetName == null || action == null) {
            player.closeInventory();
            player.sendMessage(ChatUtil.format("&c오류: 플레이어가 선택되지 않았습니다. 다시 시도해주세요."));
            return;
        }

        player.closeInventory();
        switch (action) {
            case "give" -> {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + targetName + " parent addtemp " + clickedRank + " 1mo");
                player.sendMessage(ChatUtil.format("&a%s님에게 &e%s&a 랭크를 30일간 지급했습니다.".formatted(targetName, clickedRank)));
            }
            case "remove" -> {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + targetName + " parent removetemp " + clickedRank);
                player.sendMessage(ChatUtil.format("&c%s님의 &e%s&c 랭크를 제거했습니다.".formatted(targetName, clickedRank)));
            }
        }

        // 작업 완료 후 맵에서 제거
        rankAction.remove(player.getUniqueId());
        selectedPlayer.remove(player.getUniqueId());
    }
}