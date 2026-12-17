package net.ccbluex.essentialsgreen;

import java.io.File;
import java.io.IOException;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.mcstats.MetricsLite;

import net.ccbluex.essentialsgreen.APIs.FileAPI;
import net.ccbluex.essentialsgreen.commands.*;
import net.ccbluex.essentialsgreen.listeners.*;
import net.ccbluex.essentialsgreen.managers.SignManager;
import net.ccbluex.essentialsgreen.utils.User;

public class EssentialsGreen extends JavaPlugin {

	public static EssentialsGreen INSTANCE;
	public static String PREFIX;
	/* Metrics */
	public MetricsLite metrics;
	/* Managers */
	public SignManager signmanager;
	
	@Override
	public void onLoad() {
		/* Load the maintance! */
		INSTANCE = this;
		
		/* Say to the logger the server is starting! */
		logger.startserver();
		/* Create the files! */
		//File: plugins/EssentialsGreen/config.yml
		saveDefaultConfig();
		//File: plugins/EssentialsGreen/message.yml / extra load!
		getAPI().getMessageManager().createifnotexist();
		//Load prefix
		PREFIX = getAPI().getMessageManager().getMessage("prefix").toString() + " ";
		//File: plugins/EssentialsGreen/spawn.yml
		saveResource("spawn.yml", false);;
		//File: plugins/EssentialsGreen/users
		File userdatafile = new File("plugins/EssentialsGreen/users");
		userdatafile.mkdir();
		//File: plugins/EssentialsGreen/Warp
		File warpFile = new File("plugins/EssentialsGreen/Warp");
		warpFile.mkdir();
	}
	
	@Override
	public void onEnable() {
		System.out.println(PREFIX + getAPI().getMessageManager().getMessage("isenable"));
		//Check is files to old.
		isfilestoold();
		//Load signmanager
		signmanager = new SignManager();
		signmanager.init();
		//Register: Commands
		registerCommands();
		//Register: Listeners
		registerListeners();
		//Register: Reload-Group-Prefix Scheudular
		groupprefixscheud();
		//Start metrics.
		startMetrics();
		System.out.println(PREFIX + getAPI().getMessageManager().getMessage("enable"));
	}
	
	@Override
	public void onDisable() {
		System.out.println(PREFIX + getAPI().getMessageManager().getMessage("isdisable"));
		//Say to the logger server is stopping.
		logger.stopserver();
		//Stop the metrics
		stopMetrics();
		System.out.println(PREFIX + getAPI().getMessageManager().getMessage("disable"));
	}

	private void registerCommands() {
		// * Commands * //
		registerCommand("tp", new tp());
		registerCommand("gamemode", new gamemode());
		registerCommand("setspawn", new setspawn());
		registerCommand("spawn", new spawn());
		registerCommand("kick", new kick());
		registerCommand("ban", new ban());
		registerCommand("unban", new unban());
		registerCommand("banlist", new banlist());
		registerCommand("give", new give());
		registerCommand("msg", new msg());
		registerCommand("time", new time());
		registerCommand("xp", new xp());
		registerCommand("broadcast", new broadcast());
		registerCommand("say", new say());
		registerCommand("kill", new kill());
		registerCommand("fly", new fly());
		registerCommand("speed", new speed());
		registerCommand("invsee", new invsee());
		registerCommand("heal", new heal());
		registerCommand("nick", new nick());
		registerCommand("setworldspawn", new setworldspawn());
		registerCommand("seed", new seed());
		registerCommand("clear", new clear());
		registerCommand("list", new list());
		registerCommand("defaultgamemode", new defaultgamemode());
		registerCommand("whitelist", new whitelist());
		registerCommand("warp", new warp());
		registerCommand("skull", new skull());
		registerCommand("spawnmob", new spawnmob());
		registerCommand("spawnpoint", new spawnpoint());
		registerCommand("effect", new effect());
		registerCommand("asConsole", new asConsole());
		registerCommand("tpall", new tpall());
//		registerCommand("tempban", new tempban());
		registerCommand("vanish", new vanish());
		registerCommand("chat", new chat());
		registerCommand("ping", new ping());
	}
	
	private void registerListeners() {
		registerListener(new EGListener());
		registerListener(new PhysicListener());
		registerListener(signmanager);
		registerListener(new logger());
	}
	
	private void isfilestoold() {
		//if is config to old.
		if(Double.parseDouble(getAPI().getVersion()) > getConfig().getDouble("ConfigVersion")) {
			File oldconfig = FileAPI.getFile("plugins/EssentialsGreen/config.yml");
			try{
				FileAPI.copyfile(oldconfig, new File("plugins/EssentialsGreen/oldconfig.yml"));
				oldconfig.delete();
			}catch(IOException e) {
				e.printStackTrace();
			}
			saveDefaultConfig();
		}
		//if is message file to old.
		File messagefile = FileAPI.getFile("plugins/EssentialsGreen/message.yml");
		YamlConfiguration messageyaml = FileAPI.getYaml("plugins/EssentialsGreen/message.yml");
		if(Double.parseDouble(getAPI().getVersion()) > messageyaml.getDouble("MessageVersion")) {
			try{
				FileAPI.copyfile(messagefile, new File("plugins/EssentialsGreen/oldmessage.yml"));
			}catch (IOException e) {
				e.printStackTrace();
			}
			getAPI().getMessageManager().create();
			messageyaml = FileAPI.getYaml("plugins/EssentialsGreen/message.yml");
		}
	}
	
	private void groupprefixscheud() {
		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable() {
			@Override
			public void run() {
				try{
					getAPI().reloadPrefix();
				}catch(IOException e) {
					e.printStackTrace();
				}
			}
		}, 0, 5);
	}
	
	public void startMetrics() {
		try{
	        metrics = new MetricsLite(this);
	        if(metrics.isOptOut()) {
	        	metrics.start();
		        System.out.println(PREFIX + getAPI().getMessageManager().getMessage("MetricsStart"));
	        }else{
		        throw new Exception();
	        }
	    }catch(Exception e) {
	        System.err.println(PREFIX + getAPI().getMessageManager().getMessage("MetricsStartFailed"));
	    }
	}
	
	public void stopMetrics() {
		try{
			metrics.disable();
			System.out.println(PREFIX + getAPI().getMessageManager().getMessage("MetricsStop"));
		}catch(Exception e) {
			System.err.println(PREFIX + getAPI().getMessageManager().getMessage("MetricsStopFailed"));
			e.printStackTrace();
		}
	}
	
	private void registerCommand(String command, CommandExecutor ce) {
		getCommand(command).setExecutor(ce);
		getCommand(command).setTabCompleter(new TabCompleteListener());
	}
	
	private void registerListener(Listener listener) {
		Bukkit.getPluginManager().registerEvents(listener, this);
	}
	
	//Default: Command
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(cmd.getName().equalsIgnoreCase("EssentialsGreen")) {
			if(args.length == 0) {
				sender.sendMessage(PREFIX + " [COMMANDS]\n§3"
						+ "/eg info\n"
						+ "/eg reload");
			}else{
				if(args[0].equalsIgnoreCase("info")) {
					sender.sendMessage(PREFIX + "§a\n"
							+ "Name: " + getDescription().getName() + "\n"
							+ "Version: " + getDescription().getVersion() + "\n"
							+ "Authors: " + getDescription().getAuthors() + ""
					);
				}else if(args[0].equalsIgnoreCase("reload")) {
					if(sender.hasPermission("EssentialsGreen.reload")) {
						reloadConfig();
						sender.sendMessage("§7Config reload!");
						for(Player p : Bukkit.getOnlinePlayers()) {
							User user = getAPI().getUserManager().getUser(p.getUniqueId());
							try{
								user.updateUser();
							}catch(IOException e) {
								e.printStackTrace();
							}
						}
						sender.sendMessage(PREFIX + "Reload completed");
					}else sender.sendMessage(PREFIX + getAPI().getMessageManager().getMessage("nopermissions"));
				}else sender.sendMessage(PREFIX + "§4[§lError§r§4] Unknown SubCommand : '§e" + args[0] + "§4'");
			}
		}
		return true;
	}
	
	/* This Methode is a API for Developer. */
	public static API getAPI() {
		return API.getAPI();
	}
}