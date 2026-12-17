package com.storyteam.stfallingheads;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import lombok.Getter;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bstats.bukkit.Metrics;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;
import java.util.stream.Collectors;

@SuppressWarnings("UnstableApiUsage")
public final class STFallingHeads extends JavaPlugin {
    @Getter
    private static STFallingHeads instance;
    @Getter
    private static ConfigData configData;
    private static boolean placeholderApiEnabled;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        reloadConfig();
        new Metrics(this, 36118);

        this.getServer().getPluginManager().registerEvents(new PlayerDeathEventListener(), this);
        getLifecycleManager()
                .registerEventHandler(LifecycleEvents.COMMANDS, commands ->
                        commands.registrar().register(FallingHeadsCommands.root)
                );

        placeholderApiEnabled = Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
        if (!placeholderApiEnabled) getLogger().info("Could not find PlaceholderAPI! Only the default placeholders will work in the config.");
    }

    @Override
    public void onDisable() {
        instance = null;
    }

    @Override
    public void reloadConfig() {
        super.reloadConfig();
        loadConfigData();
    }

    public void loadConfigData() {
        FileConfiguration config = this.getConfig();

        configData = ConfigData.builder()
                .dropInitiators(config.getStringList("drop_initiators")
                        .stream()
                        .map(s -> s.split(":"))
                        .collect(Collectors.toMap(
                                arr -> arr[0].toLowerCase(),
                                arr -> Integer.parseInt(arr[1]) / 100f
                        ))
                )
                .requiredChargedCreeper(config.getBoolean("required_charged_creeper"))

                .customSkullName(config.getBoolean("custom_skull_name"))
                .skullName(config.getString("skull_name", "%player% head."))

                .customSkullLore(config.getBoolean("custom_skull_lore"))
                .skullLore(config.getStringList("skull_lore"))
                .build();
    }

    public static boolean setSkullMeta(ItemStack skull, Player player, Entity killer) {
        return skull.editMeta(SkullMeta.class, skullMeta -> {
            skullMeta.setOwningPlayer(player);
            skullMeta.setPlayerProfile(player.getPlayerProfile());
            if (configData.isCustomSkullName()) skullMeta.itemName(parseItemName(player, killer));
            if (configData.isCustomSkullLore()) skullMeta.lore(parseItemLore(player, killer));
        });
    }

    private static Component parsePlaceholders(String text, Player player, Entity killer) {
        String result = text;
        if (placeholderApiEnabled) result = PlaceholderParser.parse(player, result);

        return MiniMessage.miniMessage().deserialize(
                result,
                Placeholder.unparsed("player_name", player.getName()),
                Placeholder.unparsed("killer_name", killer.getName())
        );
    }

    private static List<Component> parseItemLore(Player player, Entity killer) {
        return configData.getSkullLore().stream().map(s -> parsePlaceholders(s, player, killer)).collect(Collectors.toList());
    }

    private static Component parseItemName(Player player, Entity killer) {
        return parsePlaceholders(configData.getSkullName(), player, killer);
    }
}
