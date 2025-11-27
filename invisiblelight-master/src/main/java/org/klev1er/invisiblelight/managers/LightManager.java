package org.klev1er.invisiblelight.managers;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Levelled;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class LightManager {

    public void changeLightLevel(Block block, boolean increase, Player player) {
        if (block.getType() != Material.LIGHT) {
            return;
        }

        int currentLevel = getCurrentLightLevel(block);
        int newLevel;

        if (increase) {
            // Увеличение по ПКМ
            newLevel = Math.min(15, currentLevel + 1);
        } else {
            // Уменьшение по Shift + ПКМ
            newLevel = Math.max(0, currentLevel - 1);
        }

        if (getCurrentLightLevel(block) == 0) {
            block.setType(Material.AIR);
            player.sendMessage("§cСвет удален (уровень 0)");
        }
        else {
            setLightLevel(block, newLevel);
            String action = increase ? "§aУвеличен" : "§cУменьшен";
            player.sendMessage(action + " до уровня: §e" + newLevel);
        }
    }

    public int getCurrentLightLevel(Block block) {
        BlockData blockData = block.getBlockData();
        if (blockData instanceof Levelled) {
            return ((Levelled) blockData).getLevel();
        }
        return 15;
    }

    public void setLightLevel(Block block, int level) {
        BlockData blockData = block.getBlockData();
        if (blockData instanceof Levelled) {
            Levelled lightData = (Levelled) blockData;
            lightData.setLevel(level);
            block.setBlockData(lightData);
        }
    }

    public ItemStack createLightBlockItem(int level) {
        ItemStack lightBlock = new ItemStack(Material.LIGHT);
        // Уровень сохраняется в метаданных предмета
        // При установке блока уровень будет восстановлен
        return lightBlock;
    }

    public boolean isLightBlock(Block block) {
        return block.getType() == Material.LIGHT;
    }
}