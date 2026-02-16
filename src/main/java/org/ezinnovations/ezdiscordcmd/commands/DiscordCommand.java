package org.ezinnovations.ezdiscordcmd.commands;

import java.util.Collections;
import java.util.List;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.ezinnovations.ezdiscordcmd.EZDiscordCmd;
import org.ezinnovations.ezdiscordcmd.util.MessageUtil;

public final class DiscordCommand implements CommandExecutor {

    private final EZDiscordCmd plugin;

    public DiscordCommand(EZDiscordCmd plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String link = plugin.getConfig().getString("message.link", "");
        List<String> lines = plugin.getConfig().getStringList("message.discord");

        if (lines.isEmpty()) {
            lines = Collections.singletonList("%link%");
        }

        for (String line : lines) {
            String replaced = line.replace("%link%", link);
            if (sender instanceof Player) {
                sender.sendMessage(MessageUtil.colorize(replaced));
            } else {
                sender.sendMessage(MessageUtil.stripColors(replaced));
            }
        }

        playPlingIfEnabled(sender);
        return true;
    }

    private void playPlingIfEnabled(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            return;
        }

        if (!plugin.getConfig().getBoolean("sounds.pling.enabled", true)) {
            return;
        }

        String soundName = plugin.getConfig().getString("sounds.pling.sound", "BLOCK_NOTE_BLOCK_PLING");
        float volume = (float) plugin.getConfig().getDouble("sounds.pling.volume", 0.5D);
        float pitch = (float) plugin.getConfig().getDouble("sounds.pling.pitch", 1.0D);

        try {
            Sound sound = Sound.valueOf(soundName);
            player.playSound(player.getLocation(), sound, volume, pitch);
        } catch (IllegalArgumentException ex) {
            plugin.getLogger().warning("Invalid sound configured at sounds.pling.sound: " + soundName);
        }
    }
}
