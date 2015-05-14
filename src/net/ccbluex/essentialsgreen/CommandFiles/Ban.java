package net.ccbluex.essentialsgreen.CommandFiles;

import net.ccbluex.essentialsgreen.MainPackage.EssentialsGreen;
import java.io.File;
import java.io.IOException;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import ru.tehkode.permissions.bukkit.PermissionsEx;

public class Ban implements CommandExecutor {
	
	public String Reason = "";
	
	EssentialsGreen plugin;
	
	public Ban(EssentialsGreen main) {
		plugin = main;
	}

	@SuppressWarnings("deprecation")
	@Override
	public boolean onCommand(final CommandSender p, Command cmd, String Label, final String[] args) {
		if(p.hasPermission("EssentialsGreen.ban")){
			if(args.length == 0){
				p.sendMessage(EssentialsGreen.prefix + "/ban <Player> <Reason>");
			}else if(args.length == 1){
				p.sendMessage(EssentialsGreen.prefix + "/ban " + args[0] + " <Reason>");
			}else if(args.length > 1){
				String Reason = "";
				OfflinePlayer Player = Bukkit.getOfflinePlayer(args[0]);
				File File = new File("plugins/EssentialsGreen/UserData/" + Player.getUniqueId().toString() + ".data");
				YamlConfiguration UserFileYaml = YamlConfiguration.loadConfiguration(File);
				for(int i = 1; args.length > i; i++){
					Reason = Reason + " " + args[i];
				}
				
				if(File.exists()){
					if(!PermissionsEx.getUser(args[0]).has("EssentialsGreen.ban.exempt") | Bukkit.getOperators().contains(args[0])){
						UserFileYaml.set("Ban.Enable", "true");
						UserFileYaml.set("Ban.Reason", Reason);
						Player target = Bukkit.getPlayer(args[0]);
						if(!(target == null)){
							target.kickPlayer(plugin.getConfig().getString("Ban-Prefix").replace('&', '§') + Reason);
						}
						try{UserFileYaml.save(File);}catch (IOException e){}
						p.sendMessage(EssentialsGreen.prefix + args[0] + " banned!");
					}else p.sendMessage(EssentialsGreen.prefix + "You can not capture the player as he permmision the EssentialsGreen.ban.exempt estate");
				}else p.sendMessage(EssentialsGreen.prefix + "This player has never been on the server");
			}
		}else p.sendMessage(EssentialsGreen.prefix + "You do not have the required permissions");
		return true;
	}
}