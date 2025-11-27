package org.klev1er.invisiblelight;

import org.klev1er.invisiblelight.listeners.BlockBreakListener;
import org.klev1er.invisiblelight.listeners.PlayerInteractListener;
import org.klev1er.invisiblelight.managers.LightManager;
import org.klev1er.invisiblelight.managers.RecipeManager;
import org.bukkit.plugin.java.JavaPlugin;

public class InvisibleLightPlugin extends JavaPlugin {
    private static InvisibleLightPlugin instance;
    private LightManager lightManager;
    private RecipeManager recipeManager;

    @Override
    public void onEnable() {
        instance = this;

        this.lightManager = new LightManager();
        this.recipeManager = new RecipeManager();

        recipeManager.registerRecipes();

        // Регистрируем оба листенера
        getServer().getPluginManager().registerEvents(
                new PlayerInteractListener(lightManager), this);
        getServer().getPluginManager().registerEvents(
                new BlockBreakListener(lightManager), this);

        getLogger().info("LightBlockPlugin успешно запущен!");
    }

    @Override
    public void onDisable() {
        getLogger().info("LightBlockPlugin отключен!");
    }

    public static InvisibleLightPlugin getInstance() {
        return instance;
    }
}