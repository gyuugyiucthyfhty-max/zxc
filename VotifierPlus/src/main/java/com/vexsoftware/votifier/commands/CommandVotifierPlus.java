package com.vexsoftware.votifier.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import com.bencodez.simpleapi.command.CommandHandler;
import com.vexsoftware.votifier.VotifierPlus;

public class CommandVotifierPlus implements CommandExecutor {
	private VotifierPlus plugin;

	public CommandVotifierPlus(VotifierPlus plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

		for (CommandHandler commandHandler : plugin.getCommands()) {
			if (commandHandler.runCommand(sender, args)) {
				return true;
			}
		}

		sender.sendMessage(ChatColor.RED + "No valid arguments, see /votifierplus help!");
		return true;
	}

}
