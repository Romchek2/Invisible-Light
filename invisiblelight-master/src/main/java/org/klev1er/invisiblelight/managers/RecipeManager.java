package org.klev1er.invisiblelight.managers;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.klev1er.invisiblelight.InvisibleLightPlugin;

public class RecipeManager {
    private final InvisibleLightPlugin plugin;

    public RecipeManager() {
        this.plugin = InvisibleLightPlugin.getInstance();
    }

    public void registerRecipes() {
        registerInvisibleLightRecipe();
    }

    private void registerInvisibleLightRecipe() {
        ItemStack lightBlock = new ItemStack(Material.LIGHT);

        NamespacedKey lightKey = new NamespacedKey(plugin, "invisible_light_block");
        ShapedRecipe lightRecipe = new ShapedRecipe(lightKey, lightBlock);

        // Скрытый рецепт невидимого света
        lightRecipe.shape(
                "GGG",
                "GLG",
                "GGG"
        );

        lightRecipe.setIngredient('G', Material.GLASS);
        lightRecipe.setIngredient('L', Material.LANTERN);

        plugin.getServer().addRecipe(lightRecipe);
    }

    // Альтернативный рецепт (более сложный)
    public void registerAlternativeRecipe() {
        ItemStack lightBlock = new ItemStack(Material.LIGHT, 4);

        NamespacedKey lightKey2 = new NamespacedKey(plugin, "invisible_light_alternative");
        ShapedRecipe lightRecipe2 = new ShapedRecipe(lightKey2, lightBlock);

        lightRecipe2.shape(
                "SGS",
                "GLG",
                "SGS"
        );

        lightRecipe2.setIngredient('G', Material.GLOWSTONE_DUST);
        lightRecipe2.setIngredient('L', Material.LANTERN);
        lightRecipe2.setIngredient('S', Material.GLASS_PANE);

        plugin.getServer().addRecipe(lightRecipe2);
    }
}