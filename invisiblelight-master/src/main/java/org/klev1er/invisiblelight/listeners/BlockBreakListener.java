package org.klev1er.invisiblelight.listeners;

import org.klev1er.invisiblelight.managers.LightManager;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Random;

public class BlockBreakListener implements Listener {
    private final LightManager lightManager;
    private final Random random;

    public BlockBreakListener(LightManager lightManager) {
        this.lightManager = lightManager;
        this.random = new Random();
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        Player player = event.getPlayer();

        if (block.getType() != Material.LIGHT) {
            return;
        }

        // Проверяем, есть ли у игрока кирка с Silk Touch
        ItemStack tool = player.getInventory().getItemInMainHand();

        if (isSilkTouchPickaxe(tool)) {
            event.setCancelled(true);

            // Сохраняем уровень света в выпадаемый предмет
            int lightLevel = lightManager.getCurrentLightLevel(block);
            ItemStack lightItem = createLightBlockWithLevel(lightLevel);

            // Удаляем оригинальный блок
            block.setType(Material.AIR);

            // Выдаем блок света с сохраненным уровнем
            block.getWorld().dropItemNaturally(block.getLocation(), lightItem);

            player.sendMessage("§aБлок света сохранен! Уровень: §e" + lightLevel);

        } else {
            // Обычная добыча без Silk Touch - ничего не выпадает
            event.setCancelled(true);
            block.setType(Material.AIR);
            player.sendMessage("§cБлок света разрушен! Используйте кирку с §6Silk Touch§c для сохранения.");
        }
    }

    private boolean isSilkTouchPickaxe(ItemStack item) {
        if (item == null) return false;

        Material type = item.getType();
        boolean isPickaxe = type.name().endsWith("_PICKAXE") ||
                type == Material.DIAMOND_PICKAXE ||
                type == Material.IRON_PICKAXE ||
                type == Material.GOLDEN_PICKAXE ||
                type == Material.NETHERITE_PICKAXE;

        return isPickaxe && item.containsEnchantment(Enchantment.SILK_TOUCH);
    }

    private ItemStack createLightBlockWithLevel(int level) {
        ItemStack lightBlock = new ItemStack(Material.LIGHT);
        ItemMeta meta = lightBlock.getItemMeta();

        if (meta != null) {
            // Сохраняем уровень света в lore
            meta.setDisplayName("§fБлок Света");
            meta.setLore(java.util.Arrays.asList(
                    "§7Уровень: §e" + level,
                    "§8Установите и используйте ПКМ",
                    "§8для изменения уровня света"
            ));
            lightBlock.setItemMeta(meta);
        }

        return lightBlock;
    }
}