package net.ccbluex.essentialsgreen;

import java.io.File;
import java.io.IOException;

import net.ccbluex.essentialsgreen.API.InternetAPI;
import net.ccbluex.essentialsgreen.API.Metrics;
import net.ccbluex.essentialsgreen.CommandFiles.ActionBar;
import net.ccbluex.essentialsgreen.CommandFiles.Ban;
import net.ccbluex.essentialsgreen.CommandFiles.banlist;
import net.ccbluex.essentialsgreen.CommandFiles.broadcast;
import net.ccbluex.essentialsgreen.CommandFiles.clear;
import net.ccbluex.essentialsgreen.CommandFiles.defaultgamemode;
import net.ccbluex.essentialsgreen.CommandFiles.effect;
import net.ccbluex.essentialsgreen.CommandFiles.fly;
import net.ccbluex.essentialsgreen.CommandFiles.gamemode;
import net.ccbluex.essentialsgreen.CommandFiles.give;
import net.ccbluex.essentialsgreen.CommandFiles.heal;
import net.ccbluex.essentialsgreen.CommandFiles.invsee;
import net.ccbluex.essentialsgreen.CommandFiles.kick;
import net.ccbluex.essentialsgreen.CommandFiles.kill;
import net.ccbluex.essentialsgreen.CommandFiles.list;
import net.ccbluex.essentialsgreen.CommandFiles.msg;
import net.ccbluex.essentialsgreen.CommandFiles.nick;
import net.ccbluex.essentialsgreen.CommandFiles.say;
import net.ccbluex.essentialsgreen.CommandFiles.seed;
import net.ccbluex.essentialsgreen.CommandFiles.setspawn;
import net.ccbluex.essentialsgreen.CommandFiles.setworldspawn;
import net.ccbluex.essentialsgreen.CommandFiles.skull;
import net.ccbluex.essentialsgreen.CommandFiles.spawn;
import net.ccbluex.essentialsgreen.CommandFiles.spawnmob;
import net.ccbluex.essentialsgreen.CommandFiles.speed;
import net.ccbluex.essentialsgreen.CommandFiles.time;
import net.ccbluex.essentialsgreen.CommandFiles.tp;
import net.ccbluex.essentialsgreen.CommandFiles.unban;
import net.ccbluex.essentialsgreen.CommandFiles.warp;
import net.ccbluex.essentialsgreen.CommandFiles.whitelist;
import net.ccbluex.essentialsgreen.CommandFiles.xp;
import net.ccbluex.essentialsgreen.ListenerFiles.ExplosionListener;
import net.ccbluex.essentialsgreen.ListenerFiles.LogListener;
import net.ccbluex.essentialsgreen.ListenerFiles.MainListener;
import net.ccbluex.essentialsgreen.ListenerFiles.Signs;
import net.ccbluex.essentialsgreen.ServerManageCommandFiles.Reload;
import net.ccbluex.essentialsgreen.ServerManageCommandFiles.Stop;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

@SuppressWarnings("deprecation")
public class EssentialsGreen extends JavaPlugin implements CommandExecutor {

	public static String prefix = "§2[EG]§e ";
	public File SpawnF;
	public YamlConfiguration SpawnYaml;

	@Override
	public void onEnable(){
		//Register Commands
		getCommand("tp").setExecutor(new tp());
		getCommand("gm").setExecutor(new gamemode());
		getCommand("Gamemode").setExecutor(new gamemode());
		getCommand("SetSpawn").setExecutor(new setspawn(this));
		getCommand("Spawn").setExecutor(new spawn(this));
		getCommand("kick").setExecutor(new kick(this));
		getCommand("ban").setExecutor(new Ban(this));
		getCommand("unban").setExecutor(new unban(this));
		getCommand("banlist").setExecutor(new banlist());
		getCommand("give").setExecutor(new give());
		getCommand("msg").setExecutor(new msg());
		getCommand("time").setExecutor(new time());
		getCommand("XP").setExecutor(new xp());
		getCommand("broadcast").setExecutor(new broadcast());
		getCommand("say").setExecutor(new say());
		getCommand("kill").setExecutor(new kill());
		getCommand("fly").setExecutor(new fly());
		getCommand("speed").setExecutor(new speed());
		getCommand("invsee").setExecutor(new invsee());
		getCommand("heal").setExecutor(new heal());
		getCommand("nick").setExecutor(new nick(this));
		getCommand("setworldspawn").setExecutor(new setworldspawn());
		getCommand("seed").setExecutor(new seed());
		getCommand("clear").setExecutor(new clear());
		getCommand("list").setExecutor(new list());
		getCommand("defaultgamemode").setExecutor(new defaultgamemode());
		getCommand("stop").setExecutor(new Stop());
		getCommand("reload").setExecutor(new Reload());
		getCommand("rl").setExecutor(new Reload());
		getCommand("whitelist").setExecutor(new whitelist());
		getCommand("warp").setExecutor(new warp());
		getCommand("skull").setExecutor(new skull());
		getCommand("spawnmob").setExecutor(new spawnmob());
		getCommand("effect").setExecutor(new effect());
		//1.8.X Spigot Commands
		String[] ver = Bukkit.getVersion().split(":");
		if(ver[1].equalsIgnoreCase("1.8>") | ver[1].equalsIgnoreCase("1.8.3>")){
			getCommand("actionbar").setExecutor(new ActionBar());
			System.out.println("[EssentialsGreen] The 1.8 Commands is enable");
		}else System.out.println("[EssentialsGreen] The 1.8 Commands is for the 1.8.X Bukkit/Spigot");
		//Register Listeners
		Bukkit.getPluginManager().registerEvents(new MainListener(this), this);
		Bukkit.getPluginManager().registerEvents(new ExplosionListener(this), this);
		Bukkit.getPluginManager().registerEvents(new Signs(), this);
		Bukkit.getPluginManager().registerEvents(new LogListener(), this);
		//StartMetrics
		try{
	        Metrics metrics = new Metrics(this);
	        metrics.start();
	        System.out.println("[EssentialsGreen] Metrics start!");
	    }catch (IOException e) {
	        System.err.println("[EssentialsGreen] Metrics start failed!");
	    }
		//ConfigFile
		saveDefaultConfig();
		//SpawnFile
		SpawnF = new File("plugins/EssentialsGreen/Spawn.yml");
		SpawnYaml = YamlConfiguration.loadConfiguration(SpawnF);
		try{SpawnYaml.save(SpawnF);}catch (IOException e){e.printStackTrace();}
		//UserdateFile
		File UserdataFile = new File("plugins/EssentialsGreen/userdata");
		UserdataFile.mkdir();
		//WarpFile
		File WarpFile = new File("plugins/EssentialsGreen/Warp");
		WarpFile.mkdir();
		//ReloadGroupPrefix
		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable(){
			@Override
			public void run(){
				SetforAllPlayerGroupPrefix();
			}
		}, 0, 20);
		System.out.println("[EssentialsGreen] Load Completed");
		//AutoUpdater
		YamlConfiguration Dec = YamlConfiguration.loadConfiguration(getResource("plugin.yml"));
		if(Dec.getString("IsDevBuild").equalsIgnoreCase("false")){
			String[] File = InternetAPI.ReadURL("https://www.dropbox.com/s/p2h0a0umvwmcmy5/Info.txt?dl=1").split(",");
			if(File[0].contains(getDescription().getVersion())){
				System.out.println("[EssentialsGreen] No New Version Avaible");
			}else{
				System.out.println("[EssentialsGreen] New Version Avaible");
				if(getConfig().getString("AutoUpdate").equalsIgnoreCase("true")){
					System.out.println("[EssentialsGreen] The new version is in Downloading...\nBy the restart is the new version on!");
					try{
						InternetAPI.downloadFile(File[1], "plugins/EssentialsGreen.jar");
					}catch(IllegalStateException | IOException e){
						e.printStackTrace();
					}
				}
			}
		}else System.out.println("[EssentialsGreen] Disable AutoUpdater rampart this version a Developer Version is!");
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args){
		if(cmd.getName().equalsIgnoreCase("eg") | cmd.getName().equalsIgnoreCase("EssentialsGreen")){
			if(args.length == 0){
				sender.sendMessage(prefix + "By Izuna Seikatsu | [Izuna]\n§3"
						+ "/eg info\n"
						+ "/eg reload\n"
						+ "/eg reloadGroupPrefix");
			}else{
				if(args[0].equalsIgnoreCase("info")){
					sender.sendMessage(prefix + "§a\n"
							+ "Name: " + getDescription().getName() + "\n"
							+ "Version: " + getDescription().getVersion() + "\n"
							+ "Authors: " + getDescription().getAuthors());
				}else if(args[0].equalsIgnoreCase("reload")){
					if(sender.hasPermission("EssentialsGreen.reload")){
						reloadConfig();
						SpawnF = new File("plugins/EssentialsGreen/Spawn.yml");
						SpawnYaml = YamlConfiguration.loadConfiguration(SpawnF);
						sender.sendMessage(prefix + "Config Reload completed");
					}else sender.sendMessage(EssentialsGreen.prefix + "You do not have the required permissions");
				}else if(args[0].equalsIgnoreCase("RelaodGroupPrefix")){
					SetforAllPlayerGroupPrefix();
					sender.sendMessage(prefix + "GroupPrefix relaoded!");
				}
			}
		}
		return true;
	}
	
	public void SetforAllPlayerGroupPrefix(){
		for(Player p : Bukkit.getOnlinePlayers()){
			File File = new File("plugins/EssentialsGreen/userdata/" + p.getUniqueId().toString() + ".data");
			YamlConfiguration YF = YamlConfiguration.loadConfiguration(File);
			if(Bukkit.getPluginCommand("pex") != null){
				YF.set("GroupPrefix", ru.tehkode.permissions.bukkit.PermissionsEx.getUser(p).getPrefix());
			}else YF.set("GroupPrefix", "");
			try{YF.save(File);}catch(IOException e){e.printStackTrace();}
		}
	}
}