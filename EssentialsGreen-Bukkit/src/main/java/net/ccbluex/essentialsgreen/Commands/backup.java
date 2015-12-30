/**
 * 
 */
package net.ccbluex.essentialsgreen.Commands;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.google.common.io.Files;

import net.ccbluex.essentialsgreen.EssentialsGreen;
import net.ccbluex.essentialsgreen.Annotation.Working;

/**
 * @author Izuna
 *
 */
public class backup implements CommandExecutor {

	@Working
	@Override
	public boolean onCommand(final CommandSender sender, Command cmd, String label, String[] args){
		if(sender.hasPermission("EssentialsGreen.backup")){
			sender.sendMessage(EssentialsGreen.prefix + "The backup is starting!");
			//Save all data
			{
				//Player saving
				for(Player p : Bukkit.getOnlinePlayers()){
					p.saveData();
				}
				
				Bukkit.savePlayers();
			}
			
			{
				//World saving
				for(World w : Bukkit.getWorlds()){
					w.save();
				}
			}
			//Tread for copy all files!
			Thread copy = new Thread(new Runnable() {
				@Override
				public void run() {
					//Copy all files
					Date date = new Date();
					SimpleDateFormat time = new SimpleDateFormat("dd.MM.yyyy (HH.mm.ss)");
					File[] all = new File("/").listFiles();
					File out = new File("plugins/EssentialsGreen/backups/" + time.format(date));
					out.mkdir();
					for(File f : all){
						try{
							Files.copy(f, out);
						}catch(FileNotFoundException e){
						}catch(Exception e){
							e.printStackTrace();
						}
					}
					sender.sendMessage(EssentialsGreen.prefix + "The backup is finish!");
				}
			});
			copy.start();
			sender.sendMessage(EssentialsGreen.prefix + "The Backup is running!");
		}
		return true;
	}
}