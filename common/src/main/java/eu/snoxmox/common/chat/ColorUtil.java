package eu.snoxmox.common.chat;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.standard.StandardTags;
import net.md_5.bungee.api.ChatColor;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class ColorUtil {

    public static MiniMessage MINI_MESSAGE = MiniMessage.builder()
            .tags(StandardTags.defaults())
            .build();

    private static final Pattern HEX_PATTERN = Pattern.compile("&#([A-Fa-f0-9]{6})");

    private static final Map<String, String> LEGACY_COLOR_MAP = new HashMap<>();
    private static final Map<String, String> LEGACY_EXTRA_MAP = new HashMap<>();

    static {
        LEGACY_COLOR_MAP.put("&0", "<black>");
        LEGACY_COLOR_MAP.put("&1", "<dark_blue>");
        LEGACY_COLOR_MAP.put("&2", "<dark_green>");
        LEGACY_COLOR_MAP.put("&3", "<dark_aqua>");
        LEGACY_COLOR_MAP.put("&4", "<dark_red>");
        LEGACY_COLOR_MAP.put("&5", "<dark_purple>");
        LEGACY_COLOR_MAP.put("&6", "<gold>");
        LEGACY_COLOR_MAP.put("&7", "<gray>");
        LEGACY_COLOR_MAP.put("&8", "<dark_gray>");
        LEGACY_COLOR_MAP.put("&9", "<blue>");
        LEGACY_COLOR_MAP.put("&a", "<green>");
        LEGACY_COLOR_MAP.put("&b", "<aqua>");
        LEGACY_COLOR_MAP.put("&c", "&c");
        LEGACY_COLOR_MAP.put("&d", "<light_purple>");
        LEGACY_COLOR_MAP.put("&e", "<yellow>");
        LEGACY_COLOR_MAP.put("&f", "<white>");

        LEGACY_EXTRA_MAP.put("&r", "<reset>");
        LEGACY_EXTRA_MAP.put("&l", "<bold>");
        LEGACY_EXTRA_MAP.put("&n", "<underline>");
        LEGACY_EXTRA_MAP.put("&o", "<italic>");
        LEGACY_EXTRA_MAP.put("&m", "<strikethrough>");
        LEGACY_EXTRA_MAP.put("\n", "<br>");
    }

    public static String fixColor(String string) {
        Pattern pattern = Pattern.compile("&(#[a-fA-F0-9]{6})");
        for (Matcher matcher = pattern.matcher(string); matcher.find(); matcher = pattern.matcher(string)) {
            String color = string.substring(matcher.start() + 1, matcher.end());
            string = string.replace("&" + color, ChatColor.of(color) + "");
        }
        return ChatColor.translateAlternateColorCodes('&', string)
                .replace(">>", "»")
                .replace("<<", "«")
                .replace("->", "→")
                .replace("<-", "←")
                .replace("**", "•");
    }

    public static Component color(String string) {
        String hexConverted = convertHexColors(string);
        String legacyConverted = convertLegacyColors(hexConverted);

        return MINI_MESSAGE.deserialize(legacyConverted);
    }

    public static Component color(List<String> strings) {
        StringBuilder concatenated = new StringBuilder();
        for (String string : strings) {
            concatenated.append(string).append("\n");
        }
        return color(concatenated.toString().trim());
    }



    public static Component color(String... strings) {
        return color(List.of(strings));
    }

    public static String convertHexColors(String content) {
        Matcher matcher = HEX_PATTERN.matcher(content);
        StringBuilder sb = new StringBuilder();

        while (matcher.find()) {
            String hexColor = matcher.group(1);
            String replacement = "<reset><#" + hexColor + ">";
            matcher.appendReplacement(sb, replacement);
        }

        matcher.appendTail(sb);
        return sb.toString();
    }

    public static String convertLegacyColors(String content) {
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<String, String> entry : LEGACY_COLOR_MAP.entrySet())
            content = content.replace(entry.getKey(), "<reset>" + entry.getValue());

        for (Map.Entry<String, String> entry : LEGACY_EXTRA_MAP.entrySet())
            content = content.replace(entry.getKey(), entry.getValue());

        sb.append(content);
        return sb.toString();
    }

    public static List<String> fixColor(String... strings) {
        return Stream.of(strings).map(ColorUtil::fixColor).toList();
    }

    public static List<String> fixColor(List<String> list) {
        return list.stream()
                .map(ColorUtil::fixColor)
                .toList();
    }
}
