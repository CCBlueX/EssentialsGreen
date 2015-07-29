package net.ccbluex.essentialsgreen;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

import net.ccbluex.essentialsgreen.API.InternetAPI;
import net.ccbluex.essentialsgreen.API.ItemManagerAPI;
import net.ccbluex.essentialsgreen.API.JavaAPI;
import net.ccbluex.essentialsgreen.API.Metrics;
import net.ccbluex.essentialsgreen.API.MySQLAPI;
import net.ccbluex.essentialsgreen.API.StringAPI;
import net.ccbluex.essentialsgreen.API.TablistTitleAPI;
import net.ccbluex.essentialsgreen.API.TitleAPI;
import net.ccbluex.essentialsgreen.CommandFiles.Reload;
import net.ccbluex.essentialsgreen.CommandFiles.Stop;
import net.ccbluex.essentialsgreen.CommandFiles.actionbar;
import net.ccbluex.essentialsgreen.CommandFiles.Ban;
import net.ccbluex.essentialsgreen.CommandFiles.asConsole;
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
import net.ccbluex.essentialsgreen.CommandFiles.spawnpoint;
import net.ccbluex.essentialsgreen.CommandFiles.speed;
import net.ccbluex.essentialsgreen.CommandFiles.time;
import net.ccbluex.essentialsgreen.CommandFiles.tp;
import net.ccbluex.essentialsgreen.CommandFiles.unban;
import net.ccbluex.essentialsgreen.CommandFiles.warp;
import net.ccbluex.essentialsgreen.CommandFiles.whitelist;
import net.ccbluex.essentialsgreen.CommandFiles.xp;
import net.ccbluex.essentialsgreen.CommandManager.onTabCompleteManager;
import net.ccbluex.essentialsgreen.ListenerFiles.ExplosionListener;
import net.ccbluex.essentialsgreen.ListenerFiles.LogListener;
import net.ccbluex.essentialsgreen.ListenerFiles.MainListener;
import net.ccbluex.essentialsgreen.ListenerFiles.Signs;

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
		/* Here Register all Commands!
		 * And The TabCompleter!
		 */
		getCommand("tp").setExecutor(new tp());
		getCommand("tp").setTabCompleter(new onTabCompleteManager(this));
		getCommand("gm").setExecutor(new gamemode());
		getCommand("gm").setTabCompleter(new onTabCompleteManager(this));
		getCommand("gamemode").setExecutor(new gamemode());
		getCommand("gamemode").setTabCompleter(new onTabCompleteManager(this));
		getCommand("setspawn").setExecutor(new setspawn(this));
		getCommand("setspawn").setTabCompleter(new onTabCompleteManager(this));
		getCommand("spawn").setExecutor(new spawn(this));
		getCommand("spawn").setTabCompleter(new onTabCompleteManager(this));
		getCommand("kick").setExecutor(new kick(this));
		getCommand("kick").setTabCompleter(new onTabCompleteManager(this));
		getCommand("ban").setExecutor(new Ban(this));
		getCommand("ban").setTabCompleter(new onTabCompleteManager(this));
		getCommand("unban").setExecutor(new unban(this));
		getCommand("unban").setTabCompleter(new onTabCompleteManager(this));
		getCommand("banlist").setExecutor(new banlist());
		getCommand("banlist").setTabCompleter(new onTabCompleteManager(this));
		getCommand("give").setExecutor(new give());
		getCommand("give").setTabCompleter(new onTabCompleteManager(this));
		getCommand("msg").setExecutor(new msg());
		getCommand("msg").setTabCompleter(new onTabCompleteManager(this));
		getCommand("time").setExecutor(new time());
		getCommand("time").setTabCompleter(new onTabCompleteManager(this));
		getCommand("xp").setExecutor(new xp());
		getCommand("xp").setTabCompleter(new onTabCompleteManager(this));
		getCommand("broadcast").setExecutor(new broadcast());
		getCommand("broadcast").setTabCompleter(new onTabCompleteManager(this));
		getCommand("say").setExecutor(new say());
		getCommand("say").setTabCompleter(new onTabCompleteManager(this));
		getCommand("kill").setExecutor(new kill());
		getCommand("kill").setTabCompleter(new onTabCompleteManager(this));
		getCommand("fly").setExecutor(new fly());
		getCommand("fly").setTabCompleter(new onTabCompleteManager(this));
		getCommand("speed").setExecutor(new speed());
		getCommand("speed").setTabCompleter(new onTabCompleteManager(this));
		getCommand("invsee").setExecutor(new invsee());
		getCommand("invsee").setTabCompleter(new onTabCompleteManager(this));
		getCommand("heal").setExecutor(new heal());
		getCommand("heal").setTabCompleter(new onTabCompleteManager(this));
		getCommand("nick").setExecutor(new nick(this));
		getCommand("nick").setTabCompleter(new onTabCompleteManager(this));
		getCommand("setworldspawn").setExecutor(new setworldspawn());
		getCommand("setworldspawn").setTabCompleter(new onTabCompleteManager(this));
		getCommand("seed").setExecutor(new seed());
		getCommand("seed").setTabCompleter(new onTabCompleteManager(this));
		getCommand("clear").setExecutor(new clear());
		getCommand("clear").setTabCompleter(new onTabCompleteManager(this));
		getCommand("list").setExecutor(new list());
		getCommand("list").setTabCompleter(new onTabCompleteManager(this));
		getCommand("defaultgamemode").setExecutor(new defaultgamemode());
		getCommand("defaultgamemode").setTabCompleter(new onTabCompleteManager(this));
		getCommand("stop").setExecutor(new Stop());
		getCommand("stop").setTabCompleter(new onTabCompleteManager(this));
		getCommand("reload").setExecutor(new Reload());
		getCommand("reload").setTabCompleter(new onTabCompleteManager(this));
		getCommand("rl").setExecutor(new Reload());
		getCommand("rl").setTabCompleter(new onTabCompleteManager(this));
		getCommand("whitelist").setExecutor(new whitelist());
		getCommand("whitelist").setTabCompleter(new onTabCompleteManager(this));
		getCommand("warp").setExecutor(new warp());
		getCommand("warp").setTabCompleter(new onTabCompleteManager(this));
		getCommand("skull").setExecutor(new skull());
		getCommand("skull").setTabCompleter(new onTabCompleteManager(this));
		getCommand("spawnmob").setExecutor(new spawnmob());
		getCommand("spawnmob").setTabCompleter(new onTabCompleteManager(this));
		getCommand("spawnpoint").setExecutor(new spawnpoint());
		getCommand("spawnpoint").setTabCompleter(new onTabCompleteManager(this));
		getCommand("effect").setExecutor(new effect());
		getCommand("effect").setTabCompleter(new onTabCompleteManager(this));
		getCommand("asConsole").setExecutor(new asConsole());
		getCommand("asConsole").setTabCompleter(new onTabCompleteManager(this));
		//1.8.7 CraftBukkit/Spigot commands
		try{
			Class.forName("org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer");
			getCommand("actionbar").setExecutor(new actionbar());
			getCommand("actionbar").setTabCompleter(new onTabCompleteManager(this));
			System.out.println("[EssentialsGreen] The actionbar command is avaible");
		}catch(ClassNotFoundException e1){
			System.out.println("[EssentialsGreen] Please update your version to the Spigot 1.8.7 : The Actionbar command is disable!");
		}
		//Register Listeners
		Bukkit.getPluginManager().registerEvents(new MainListener(this), this);
		Bukkit.getPluginManager().registerEvents(new ExplosionListener(this), this);
		Bukkit.getPluginManager().registerEvents(new Signs(), this);
		Bukkit.getPluginManager().registerEvents(new LogListener(), this);
		//Start Metrics
		try{
	        Metrics metrics = new Metrics(this);
	        metrics.start();
	        System.out.println("[EssentialsGreen] Metrics start!");
	    }catch(IOException e){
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
				SFAGroup();
			}
		}, 0, 5);
		//APIManaging
		Collection<Object> APIs = new ArrayList<Object>();
		APIs.add(new JavaAPI());
		APIs.add(new InternetAPI());
		APIs.add(new ItemManagerAPI());
		APIs.add(new StringAPI());
		APIs.add(new TitleAPI());
		APIs.add(new TablistTitleAPI());
		APIs.add(new MySQLAPI());
		JavaAPI.RegisterAPIs(APIs);
		//AutoUpdater
		String AutoUpdateString = null;
		YamlConfiguration Dec = YamlConfiguration.loadConfiguration(getResource("plugin.yml"));
		if(Dec.getString("IsDevBuild").equalsIgnoreCase("false")){
			String[] File = InternetAPI.ReadURL("https://www.dropbox.com/s/p2h0a0umvwmcmy5/Info.txt?dl=1").split(",");
			if(!File[0].contains(getDescription().getVersion())){
				AutoUpdateString = "[EssentialsGreen] New Version Avaible";
				if(getConfig().getString("AutoUpdate").equalsIgnoreCase("true")){
					AutoUpdateString = "[EssentialsGreen] The new version is in Downloading...!";
					try{
						InternetAPI.downloadFile(File[1], "plugins/EssentialsGreen.jar");
						Bukkit.reload();
					}catch(IllegalStateException | IOException e){
						e.printStackTrace();
					}
				}
			}else{
				AutoUpdateString = "[EssentialsGreen] No New Version Avaible";
			}
		}else AutoUpdateString = "[EssentialsGreen] Disable AutoUpdater rampart this version a Developer Version is!";
		System.out.println(AutoUpdateString);
		System.out.println("[EssentialsGreen] Load Completed");
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args){
		if(cmd.getName().equalsIgnoreCase("eg") | cmd.getName().equalsIgnoreCase("EssentialsGreen")){
			if(args.length == 0){
				sender.sendMessage(prefix + "By Izuna Seikatsu | [Izuna]\n§3"
						+ "/eg info\n"
						+ "/eg reload");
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
				}
			}
		}
		return true;
	}
	
	/*
	 * This Methode controled the Prefix
	 */
	public void SFAGroup(){
		for(Player p : Bukkit.getOnlinePlayers()){
			File File = new File("plugins/EssentialsGreen/userdata/" + p.getUniqueId().toString() + ".data");
			YamlConfiguration YF = YamlConfiguration.loadConfiguration(File);
			try{
				Class.forName("ru.tehkode.permissions.bukkit.PermissionsEx");
			    YF.set("GroupPrefix", ru.tehkode.permissions.bukkit.PermissionsEx.getUser(p).getPrefix());
			    try{
			    	YF.save(File);
			    }catch(IOException e2){
			    	e2.printStackTrace();
			    }
			}catch(ClassNotFoundException e){
				YF.set("GroupPrefix", "");
				try{
			    	YF.save(File);
			    }catch(IOException e2){
			    	e.printStackTrace();
			    }
			}
			
		}
	}
}