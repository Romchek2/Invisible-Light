package org.klev1er.invisiblelight.listeners;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.klev1er.invisiblelight.managers.LightManager;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;

public class PlayerInteractListener implements Listener {
    private final LightManager lightManager;

    public PlayerInteractListener(LightManager lightManager) {
        this.lightManager = lightManager;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        // Игнорируем взаимодействие левой рукой
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }

        Player player = event.getPlayer();
        Block block = event.getClickedBlock();
        Action action = event.getAction();

        // Взаимодействие с блоком света
        if (block != null && block.getType() == Material.LIGHT) {
            handleLightBlockInteraction(event, player, block);
        }

        // Установка блока света из инвентаря
        if (action == Action.RIGHT_CLICK_BLOCK &&
                player.getInventory().getItemInMainHand().getType() == Material.LIGHT) {
            handleLightBlockPlacement(event, player, block);
        }
    }

    private void handleLightBlockInteraction(PlayerInteractEvent event, Player player, Block block) {
        Action action = event.getAction();

        if (action == Action.RIGHT_CLICK_BLOCK) {
            event.setCancelled(true);

            boolean shift = player.isSneaking();

            if (shift) {
                // Shift + ПКМ - уменьшить свет
                lightManager.changeLightLevel(block, false, player);
            } else {
                // ПКМ - увеличить свет
                lightManager.changeLightLevel(block, true, player);
            }
        }

        // Левый клик показывает информацию
        else if (action == Action.LEFT_CLICK_BLOCK && !player.isSneaking()) {
            event.setCancelled(true);
            int level = lightManager.getCurrentLightLevel(block);
            showLightInfo(player, level);
        }
    }

    private void handleLightBlockPlacement(PlayerInteractEvent event, Player player, Block targetBlock) {
        // Разрешаем установку блока света на другие блоки
        if (targetBlock.getType().isSolid()) {
            Block placeBlock = targetBlock.getRelative(event.getBlockFace());

            if (placeBlock.getType().isAir()) {
                // Устанавливаем блок света с уровнем 15 по умолчанию
                placeBlock.setType(Material.LIGHT);
                lightManager.setLightLevel(placeBlock, 15);

                // Убираем предмет из руки
                player.getInventory().getItemInMainHand().setAmount(
                        player.getInventory().getItemInMainHand().getAmount() - 1
                );

                player.sendMessage("§aБлок света установлен! Уровень: §e15");
            }
        }
    }

    private void showLightInfo(Player player, int level) {
        player.sendMessage("§b=== Блок Света ===");
        player.sendMessage("§7Уровень света: §e" + level);
        player.sendMessage("§7ПКМ: §aУвеличить уровень (+1)");
        player.sendMessage("§7Shift+ПКМ: §cУменьшить уровень (-1)");
        player.sendMessage("§7Уровень 0: §6Автоматическое удаление");
    }
}