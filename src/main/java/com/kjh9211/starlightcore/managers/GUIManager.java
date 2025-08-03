package com.kjh9211.starlightcore.managers;

import com.kjh9211.starlightcore.utils.ChatUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.Arrays;
import java.util.stream.Collectors;

public class GUIManager {

    // GUI 제목들을 상수로 관리하여 오타 방지 및 일관성 유지
    public static final String MENU_TITLE = "&x&3&4&9&4&E&6[&x&4&B&8&F&D&F별&x&6&2&8&B&D&8 &x&7&9&8&6&D&1빛&x&9&0&8&1&C&A &x&A&7&7&C&C&2야&x&B&E&7&8&B&B &x&D&5&7&3&B&4생&x&E&C&6&E&A&D]&r";
    public static final String ADMIN_MENU_TITLE = "&x&A&3&E&4&5&DA&x&A&1&D&F&6&8D&x&9&F&D&A&7&3M&x&9&D&D&5&7&EI&x&9&B&D&0&8&AN &x&9&6&C&6&A&0G&x&9&4&C&1&A&BU&x&9&2&B&C&B&6I&r";
    public static final String RANK_MAIN_TITLE = "&e랭크 관리";
    public static final String RANK_PLAYER_SELECT_TITLE = "&e플레이어 선택";
    public static final String RANK_SELECT_TITLE = "&e랭크 선택";

    // 아이템 생성 유틸리티 메소드
    private ItemStack createItem(Material material, String name, String... lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(ChatUtil.format(name));
        meta.lore(Arrays.stream(lore).map(ChatUtil::format).collect(Collectors.toList()));
        item.setItemMeta(meta);
        return item;
    }

    // 메인 메뉴 GUI 생성
    public void openMenuGUI(Player player) {
        Inventory gui = Bukkit.createInventory(player, 54, ChatUtil.format(MENU_TITLE));

        gui.setItem(12, createItem(Material.DIRT, "&e리소스팩 적용", "&6클릭해 리소스팩 적용!", "&c경고! 이는 리소스팩이 적용되지 않은 경우에만 사용하세요!"));
        gui.setItem(13, createItem(Material.COMPASS, "&e좌표공유", "&6클릭해 모두에게 좌표공유!"));
        gui.setItem(14, createItem(Material.FIREWORK_STAR, "&e리부트 시간 확인", "&6클릭해 리부트 예정 시간 확인!"));
        gui.setItem(21, createItem(Material.MACE, "&e강화", "&6클릭해 강화메뉴 오픈!"));
        gui.setItem(22, createItem(Material.GRASS_BLOCK, "&e스폰", "&6클릭해 스폰으로 이동!"));
        gui.setItem(23, createItem(Material.EMERALD, "&e상점", "&6클릭해 상점메뉴 오픈!"));
        gui.setItem(30, createItem(Material.ENDER_CHEST, "&e엔더상자", "&6클릭해 엔더상자 오픈!", "&f후원자만 사용가능"));
        gui.setItem(31, createItem(Material.EMERALD_BLOCK, "&e추천", "&6클릭해 추천 링크 호출!"));
        gui.setItem(32, createItem(Material.BUNDLE, "&e백팩", "&6클릭해 백팩 오픈!"));
        gui.setItem(39, createItem(Material.PLAYER_HEAD, "&e플레이어 상점", "&6클릭해 열기!"));
        gui.setItem(48, createItem(Material.CHEST, "&e인벤보호", "&6클릭해 보호하기!", "&f50분 지속, 50000원 지불"));
        gui.setItem(49, createItem(Material.EXPERIENCE_BOTTLE, "&e경험치보호", "&6클릭해 보호하기!", "&f50분 지속, 50000원 지불"));
        gui.setItem(50, createItem(Material.BARREL, "&e인벤,경험치 보호", "&6클릭해 보호하기!", "&f50분 지속, 100000원 지불"));

        if (player.hasPermission("starlight.admin")) {
            gui.setItem(43, createItem(Material.COMMAND_BLOCK, "&e관리자 메뉴", "&6클릭해 관리자 메뉴 열기!"));
        }

        player.openInventory(gui);
    }

    // 관리자 메뉴 GUI 생성
    public void openAdminMenuGUI(Player player) {
        Inventory gui = Bukkit.createInventory(player, 54, ChatUtil.format(ADMIN_MENU_TITLE));

        gui.setItem(12, createItem(Material.BOOK, "&e리부트", "&6/uar now"));
        gui.setItem(21, createItem(Material.DIAMOND_ORE, "&eAntiXray", "&6/antixray"));
        gui.setItem(22, createItem(Material.KNOWLEDGE_BOOK, "&eItemsAdder", "&6/ia"));
        gui.setItem(23, createItem(Material.ENDER_EYE, "&e리소스팩 리로드", "&6/iazip"));
        gui.setItem(30, createItem(Material.GOLDEN_HELMET, "&e랭크 관리", "&6/rank"));

        int entityCount = Bukkit.getWorlds().stream().mapToInt(w -> w.getEntities().size()).sum();
        gui.setItem(31, createItem(Material.CREEPER_SPAWN_EGG, "&e서버 엔티티 수", "&6" + entityCount + " 개"));
        gui.setItem(32, createItem(Material.EMERALD_BLOCK, "&e서버 TPS", "&6" + String.format("%.2f", Bukkit.getTPS()[0])));

        player.openInventory(gui);
    }

    // 랭크 관리 메인 GUI
    public void openRankMainGUI(Player player) {
        Inventory gui = Bukkit.createInventory(player, 27, ChatUtil.format(RANK_MAIN_TITLE));
        gui.setItem(11, createItem(Material.EMERALD, "&a&l랭크 지급", "&7클릭하여 플레이어에게 랭크를 지급합니다."));
        gui.setItem(13, createItem(Material.REDSTONE, "&c&l랭크 제거", "&7클릭하여 플레이어의 랭크를 제거합니다."));
        gui.setItem(15, createItem(Material.PAPER, "&b&l랭크 확인", "&7클릭하여 플레이어의 랭크를 확인합니다."));
        player.openInventory(gui);
    }

    // 랭크 - 플레이어 선택 GUI
    public void openRankPlayerSelectGUI(Player player) {
        Inventory gui = Bukkit.createInventory(player, 54, ChatUtil.format(RANK_PLAYER_SELECT_TITLE));
        int slot = 0;
        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            if (slot >= 54) break;
            ItemStack playerHead = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta meta = (SkullMeta) playerHead.getItemMeta();
            meta.setOwningPlayer(onlinePlayer);
            meta.displayName(ChatUtil.format("&b" + onlinePlayer.getName()));
            meta.lore(Arrays.asList(ChatUtil.format("&7클릭하여 %s님을 선택합니다.".formatted(onlinePlayer.getName()))));
            playerHead.setItemMeta(meta);
            gui.setItem(slot++, playerHead);
        }
        player.openInventory(gui);
    }

    // 랭크 - 랭크 선택 GUI
    public void openRankSelectGUI(Player player) {
        Inventory gui = Bukkit.createInventory(player, 9, ChatUtil.format(RANK_SELECT_TITLE));
        String[] ranks = {"player", "copper", "iron", "gold", "diamond", "netherite"};
        int slot = 0;
        for (String rank : ranks) {
            if (slot >= 9) break;
            gui.setItem(slot++, createItem(Material.PAPER, "&e&l" + rank, "&7클릭하여 이 랭크를 적용합니다."));
        }
        player.openInventory(gui);
    }
}