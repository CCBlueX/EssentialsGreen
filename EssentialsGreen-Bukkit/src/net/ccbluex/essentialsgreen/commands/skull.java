package net.ccbluex.essentialsgreen.commands;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import net.ccbluex.essentialsgreen.EssentialsGreen;

public class skull implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label,String[] args) {
		if(sender.hasPermission("EssentialsGreen.skull")) {
			if(sender instanceof Player) {
				Player p  = (Player)sender;
				if(args.length == 0) {
					ItemStack Item = new ItemStack(Material.SKULL_ITEM, 1, (short)3);
					SkullMeta Meta = (SkullMeta)Item.getItemMeta();
					Meta.setOwner(p.getName());
					Item.setItemMeta(Meta);
					p.getInventory().addItem(Item);
					p.sendMessage(EssentialsGreen.PREFIX + "Skull add...");
				}else if(args.length > 0) {
					ItemStack Item = new ItemStack(Material.SKULL_ITEM, 1, (short)3);
					SkullMeta Meta = (SkullMeta)Item.getItemMeta();
					Meta.setOwner(args[0]);
					Item.setItemMeta(Meta);
					p.getInventory().addItem(Item);
					p.sendMessage(EssentialsGreen.PREFIX + "Skull add...");
				}
			}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("youmustplayer"));
		}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		return true;
	}
}