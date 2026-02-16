package org.ezinnovations.ezdiscordcmd.commands;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.ezinnovations.ezdiscordcmd.EZDiscordCmd;
import org.ezinnovations.ezdiscordcmd.util.MessageUtil;

public final class EZDiscordCommand implements CommandExecutor, TabCompleter {

    private static final String ADMIN_PERMISSION = "ezdiscord.admin";
    private final EZDiscordCmd plugin;

    public EZDiscordCommand(EZDiscordCmd plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            if (sender instanceof Player && !sender.hasPermission(ADMIN_PERMISSION)) {
                sender.sendMessage(MessageUtil.colorize("&cYou do not have permission to run this command."));
                return true;
            }

            plugin.reloadConfig();
            List<String> lines = plugin.getConfig().getStringList("message.reload");
            for (String line : lines) {
                if (sender instanceof Player) {
                    sender.sendMessage(MessageUtil.colorize(line));
                } else {
                    sender.sendMessage(MessageUtil.stripColors(line));
                }
            }
            return true;
        }

        sender.sendMessage(MessageUtil.colorize("&cUsage: /" + label + " reload"));
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            String current = args[0].toLowerCase(Locale.ROOT);
            if ("reload".startsWith(current)) {
                return Collections.singletonList("reload");
            }
        }
        return Collections.emptyList();
    }
}
