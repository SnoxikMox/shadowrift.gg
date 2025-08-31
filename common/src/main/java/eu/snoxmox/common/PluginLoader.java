package eu.snoxmox.common;

import eu.snoxmox.common.injector.AutoInjectBootstrap;
import eu.snoxmox.common.menu.handler.MenuHandler;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public abstract class PluginLoader extends JavaPlugin {


    @Override
    public void onLoad() {
        AutoInjectBootstrap.init();
        load();
    }

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(new MenuHandler(), this);
        registerListeners().forEach(listener -> Bukkit.getPluginManager().registerEvents(listener, this));
        startup();
    }

    @Override
    public void onDisable() {
        shutdown();
    }


    public abstract void load();

    public abstract void startup();

    public abstract void shutdown();

    public abstract List<Listener> registerListeners();
}
