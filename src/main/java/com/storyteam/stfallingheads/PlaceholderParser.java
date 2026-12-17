package com.storyteam.stfallingheads;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;

public class PlaceholderParser {
    public static String parse(Player player, String text) {
        return PlaceholderAPI.setPlaceholders(player, text);
    }
}
