package com.storyteam.stfallingheads;

import org.bukkit.Material;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.ThreadLocalRandom;

public class PlayerDeathEventListener implements Listener {

    @EventHandler
    @SuppressWarnings("UnstableApiUsage")
    public void onPlayerDeath(PlayerDeathEvent e) {
        Player victim = e.getPlayer();
        if (victim.hasPermission("fallingheads.invincible")) return;

        Entity killer = e.getDamageSource().getCausingEntity();
        if (killer == null) return;

        ConfigData config = STFallingHeads.getConfigData();

        Float chanceToDrop = config.getDropInitiators().get(killer.getType().name().toLowerCase());
        if (killer.equals(victim)) chanceToDrop = config.getDropInitiators().get("self");

        if (chanceToDrop == null || ThreadLocalRandom.current().nextFloat() >= chanceToDrop) return;
        if (config.isRequiredChargedCreeper() && killer instanceof Creeper creeper && !creeper.isPowered()) return;

        ItemStack skull = new ItemStack(Material.PLAYER_HEAD);
        if (STFallingHeads.setSkullMeta(skull, victim, killer)) e.getDrops().add(skull);
    }
}
