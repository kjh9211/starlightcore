package com.kjh9211.starlightcore;

import com.kjh9211.starlightcore.commands.*;
import com.kjh9211.starlightcore.listeners.GUIListener;
import com.kjh9211.starlightcore.listeners.PlayerListener;
import com.kjh9211.starlightcore.managers.GUIManager;
import com.kjh9211.starlightcore.tasks.RewardTask;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;
import java.util.logging.Logger;

public final class Starlightcore extends JavaPlugin {

    private static Starlightcore instance;
    private static final Logger log = Logger.getLogger("Minecraft");
    private static Economy econ = null;
    private GUIManager guiManager;

    @Override
    public void onEnable() {
        instance = this;

        // Vault 연동
        if (!setupEconomy()) {
            log.severe(String.format("[%s] - Disabled due to no Vault dependency found!", getDescription().getName()));
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        this.guiManager = new GUIManager();

        // 명령어 등록
        Objects.requireNonNull(getCommand("menu")).setExecutor(new MenuCommand(guiManager));
        Objects.requireNonNull(getCommand("adminmenu")).setExecutor(new AdminMenuCommand(guiManager));
        Objects.requireNonNull(getCommand("rank")).setExecutor(new RankCommand(guiManager));
        Objects.requireNonNull(getCommand("keepcmd")).setExecutor(new KeepCommand());
        Objects.requireNonNull(getCommand("testtitle")).setExecutor(new TestTitleCommand());
        Objects.requireNonNull(getCommand("rankall")).setExecutor(new RankAllCommand());

        // 이벤트 리스너 등록
        getServer().getPluginManager().registerEvents(new GUIListener(guiManager), this);
        getServer().getPluginManager().registerEvents(new PlayerListener(), this);

        // 주기적 보상 작업 시작 (600초 = 10분 = 12000틱)
        new RewardTask().runTaskTimer(this, 0L, 12000L);

        log.info(String.format("[%s] Starlightcore Plugin has been enabled!", getDescription().getName()));
    }

    @Override
    public void onDisable() {
        log.info(String.format("[%s] Starlightcore Plugin has been disabled!", getDescription().getName()));
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        econ = rsp.getProvider();
        return econ != null;
    }

    public static Starlightcore getInstance() {
        return instance;
    }

    public static Economy getEconomy() {
        return econ;
    }

    public GUIManager getGuiManager() {
        return guiManager;
    }
}