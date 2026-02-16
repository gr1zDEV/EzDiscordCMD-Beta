package org.ezinnovations.ezdiscordcmd;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import org.ezinnovations.ezdiscordcmd.commands.DiscordCommand;
import org.ezinnovations.ezdiscordcmd.commands.EZDiscordCommand;

public final class EZDiscordCmd extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        registerCommands();
        getLogger().info("EZDiscordCmd enabled.");
    }

    private void registerCommands() {
        DiscordCommand discordCommand = new DiscordCommand(this);
        EZDiscordCommand ezDiscordCommand = new EZDiscordCommand(this);

        PluginCommand discord = requireCommand("discord");
        PluginCommand ezdiscord = requireCommand("ezdiscord");

        discord.setExecutor(discordCommand);
        ezdiscord.setExecutor(ezDiscordCommand);
        ezdiscord.setTabCompleter(ezDiscordCommand);
    }

    private PluginCommand requireCommand(String name) {
        PluginCommand command = getCommand(name);
        if (command == null) {
            throw new IllegalStateException("Command '" + name + "' is not defined in plugin.yml");
        }
        return command;
    }
}
