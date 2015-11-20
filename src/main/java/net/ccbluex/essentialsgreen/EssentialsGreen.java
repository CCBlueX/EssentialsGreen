package net.ccbluex.essentialsgreen;

import java.io.File;
import java.io.IOException;
import java.util.logging.Logger;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.mcstats.Metrics;

import net.ccbluex.essentialsgreen.CommandManager.onTabCompleteManager;
import net.ccbluex.essentialsgreen.Commands.asConsole;
import net.ccbluex.essentialsgreen.Commands.ban;
import net.ccbluex.essentialsgreen.Commands.banlist;
import net.ccbluex.essentialsgreen.Commands.broadcast;
import net.ccbluex.essentialsgreen.Commands.chat;
import net.ccbluex.essentialsgreen.Commands.clear;
import net.ccbluex.essentialsgreen.Commands.defaultgamemode;
import net.ccbluex.essentialsgreen.Commands.effect;
import net.ccbluex.essentialsgreen.Commands.fly;
import net.ccbluex.essentialsgreen.Commands.gamemode;
import net.ccbluex.essentialsgreen.Commands.give;
import net.ccbluex.essentialsgreen.Commands.heal;
import net.ccbluex.essentialsgreen.Commands.invsee;
import net.ccbluex.essentialsgreen.Commands.kick;
import net.ccbluex.essentialsgreen.Commands.kill;
import net.ccbluex.essentialsgreen.Commands.list;
import net.ccbluex.essentialsgreen.Commands.msg;
import net.ccbluex.essentialsgreen.Commands.nick;
import net.ccbluex.essentialsgreen.Commands.say;
import net.ccbluex.essentialsgreen.Commands.seed;
import net.ccbluex.essentialsgreen.Commands.servermanage;
import net.ccbluex.essentialsgreen.Commands.setspawn;
import net.ccbluex.essentialsgreen.Commands.setworldspawn;
import net.ccbluex.essentialsgreen.Commands.skull;
import net.ccbluex.essentialsgreen.Commands.spawn;
import net.ccbluex.essentialsgreen.Commands.spawnmob;
import net.ccbluex.essentialsgreen.Commands.spawnpoint;
import net.ccbluex.essentialsgreen.Commands.speed;
import net.ccbluex.essentialsgreen.Commands.time;
import net.ccbluex.essentialsgreen.Commands.tp;
import net.ccbluex.essentialsgreen.Commands.tpall;
import net.ccbluex.essentialsgreen.Commands.unban;
import net.ccbluex.essentialsgreen.Commands.vanish;
import net.ccbluex.essentialsgreen.Commands.warp;
import net.ccbluex.essentialsgreen.Commands.whitelist;
import net.ccbluex.essentialsgreen.Commands.xp;
import net.ccbluex.essentialsgreen.Listeners.logger;
import net.ccbluex.essentialsgreen.Listeners.EGListener;
import net.ccbluex.essentialsgreen.Listeners.PhysicExplosionListener;
import net.ccbluex.essentialsgreen.Listeners.Signs;
import net.ccbluex.essentialsgreen.managers.EssentialsGreenManager;
import net.ccbluex.essentialsgreen.util.Message;

public class EssentialsGreen extends JavaPlugin {

	/* The maintance as static to load easy the maintance */
	public static EssentialsGreen maintance;
	/* Logger */
	Logger log;
	/* The prefix of the plugin */
	public static String prefix;
	/* Save here the loaded metrics of the EssentialsGreen plugin*/
	Metrics metrics;
	/* Here save the Spawn file */
	public File SpawnFile;
	public YamlConfiguration SpawnYaml;
	/* MessageYaml is here extra loaded! */
	private YamlConfiguration message;
	
	@Override
	public void onLoad(){
		/* Load the maintance! */{
			maintance = this;
		}
		
		/* Say to the logger the server is starting! */
		logger.startserver();
		/* Create the files! */{
			//File: plugins/EssentialsGreen/config.yml
			saveDefaultConfig();
			//File: plugins/EssentialsGreen/message.yml / extra load!
			getEssentialsGreenManager().getMessageManager().createifnotexist();
			message = getEssentialsGreenManager().getFileManager().getYaml("plugins/EssentialsGreen/message.yml");
			//Load prefix
			prefix = getMessage("prefix").toString() + " ";
			//File: plugins/EssentialsGreen/spawn.yml
			saveResource("spawn.yml", false);
			//File: plugins/EssentialsGreen/users
			File UserdataFile = new File("plugins/EssentialsGreen/users");
			UserdataFile.mkdir();
			//File: plugins/EssentialsGreen/Warp
			File WarpFile = new File("plugins/EssentialsGreen/Warp");
			WarpFile.mkdir();
			//File: plugins/EssentialsGreen/backups
			File backupFile = new File("plugins/EssentialsGreen/backups");
			backupFile.mkdir();
		}
	}
	
	@Override
	public void onEnable(){
		log.info(prefix + getMessage("isenable"));
		//Is files toooo old?
		isfilestoold();
		//Register: Commands
		registerCommands();
		//Register: Listeners
		registerListeners();
		//Register: Reload-Group-Prefix Scheudular
		groupprefixscheud();
		//Start Metrics
		startMetrics();
		//INFO: Is Update avaible?
		Thread autoup = new Thread(new Runnable() {
			
			@Override
			public void run() {
				try{
					EssentialsGreen.getEssentialsGreenManager().getUpdateManager().load();
					if(EssentialsGreen.getEssentialsGreenManager().getUpdateManager().updateNeeded()){
						log.info(prefix + getMessage("NewVersion"));
						log.info(prefix + getMessage("Updateisdown"));
						EssentialsGreen.getEssentialsGreenManager().getUpdateManager().downloadlatestfile("plugins/EssentialsGreen.jar");
						log.info(prefix + getMessage("Updateisfinish"));
					}else{
						log.info(prefix + getMessage("NoNewVersion"));
					}
				}catch(Exception e){
					log.info(prefix + getMessage("NoInternetConnection"));
				}
			}
		});
		autoup.start();
		log.info(prefix + getMessage("enable"));
	}
	
	@Override
	public void onDisable(){
		log.info(prefix + getMessage("isdisable"));
		/* Say to the logger the server is stopping! */
		logger.stopserver();
		/* Stop Metrics */
		stopMetrics();
		log.info(prefix + getMessage("disable"));
	}

	private void registerCommands(){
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
		//registerCommand("tempban", new tempban());
		registerCommand("vanish", new vanish());
		registerCommand("chat", new chat());
		//registerCommand("backup", new backup());
		registerCommand("servermanage", new servermanage());
	}
	
	private void registerListeners(){
		registerListener(new EGListener(maintance));
		registerListener(new PhysicExplosionListener(maintance));
		registerListener(new Signs());
		registerListener(new logger());
	}
	
	private void isfilestoold(){
		//Is config toooo old?
		if(Double.parseDouble(getEssentialsGreenManager().getVersion()) > getConfig().getDouble("ConfigVersion")){
			File oldc = getEssentialsGreenManager().getFileManager().getFile("plugins/EssentialsGreen/config.yml");
			try{
				getEssentialsGreenManager().getFileManager().copyfile(oldc, new File("plugins/EssentialsGreen/oldconfig.yml"));
			}catch(IOException e){
				e.printStackTrace();
			}
			oldc.delete();
			saveDefaultConfig();
		}
		//Is Message toooo old?
		File messagef = EssentialsGreen.getEssentialsGreenManager().getFileManager().getFile("plugins/EssentialsGreen/message.yml");
		YamlConfiguration messageyaml = EssentialsGreen.getEssentialsGreenManager().getFileManager().getYaml("plugins/EssentialsGreen/message.yml");
		if(Double.parseDouble(getEssentialsGreenManager().getVersion()) > messageyaml.getDouble("MessageVersion")){
			try {
				getEssentialsGreenManager().getFileManager().copyfile(messagef, new File("plugins/EssentialsGreen/oldmessage.yml"));
			}catch (IOException e){
				e.printStackTrace();
			}
			getEssentialsGreenManager().getMessageManager().create();
			messageyaml = getEssentialsGreenManager().getFileManager().getYaml("plugins/EssentialsGreen/message.yml");
		}
	}
	
	private void groupprefixscheud(){
		Bukkit.getScheduler().scheduleSyncRepeatingTask(this, new Runnable(){
			@Override
			public void run(){
				getEssentialsGreenManager().ReloadGroupPrefix();
			}
		}, 0, 1);
	}
	
	public void startMetrics(){
		try{
	        metrics = new Metrics(this);
	        if(metrics.isOptOut()){
	        	metrics.start();
		        System.out.println(prefix + getMessage("MetricsStart"));
	        }else{
		        throw new Exception();
	        }
	    }catch(Exception e){
	        System.err.println(prefix + getMessage("MetricsStartFailed"));
	    }
	}
	
	public void stopMetrics(){
		try{
			metrics.disable();
			System.out.println(prefix + getMessage("MetricsStop"));
		}catch(Exception e){
			System.err.println(prefix + getMessage("MetricsStopFailed"));
			e.printStackTrace();
		}
	}
	
	/* This methode is important the getMessage api is by load buggy! */
	private Message getMessage(final String pathmess){
		return new Message(){
			String message = ChatColor.translateAlternateColorCodes('&', EssentialsGreen.maintance.message.getString(pathmess));
			
			@Override
			public String toString() {
				return message;
			}
			
		};
	}
	
	private void registerCommand(String command, CommandExecutor ce){
		getCommand(command).setExecutor(ce);
		getCommand(command).setTabCompleter(new onTabCompleteManager());
	}
	
	private void registerListener(Listener listener){
		Bukkit.getPluginManager().registerEvents(listener, this);
	}
	
	//Default: Command
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args){
		if(cmd.getName().equalsIgnoreCase("EssentialsGreen")){
			if(args.length == 0){
				sender.sendMessage(prefix + " [COMMANDS]\n§3"
						+ "/eg info\n"
						+ "/eg reload");
			}else{
				if(args[0].equalsIgnoreCase("info")){
					sender.sendMessage(prefix + "§a\n"
							+ "Name: " + getDescription().getName() + "\n"
							+ "Version: " + getDescription().getVersion() + "\n"
							+ "Authors: " + getDescription().getAuthors() + ""
					);
				}else if(args[0].equalsIgnoreCase("reload")){
					if(sender.hasPermission("EssentialsGreen.reload")){
						reloadConfig();
						sender.sendMessage("§7Config reload!");
						SpawnFile = new File("plugins/EssentialsGreen/Spawn.yml");
						SpawnYaml = YamlConfiguration.loadConfiguration(SpawnFile);
						sender.sendMessage("§7Spawn Config reload!");
						getEssentialsGreenManager().getMessageManager().reload();
						message = getEssentialsGreenManager().getFileManager().getYaml("plugins/EssentialsGreen/message.yml");
						sender.sendMessage("§7Message Config reload!");
						sender.sendMessage(prefix + "Reload completed");
					}else sender.sendMessage(prefix + getMessage("nopermissions"));
				}else sender.sendMessage(prefix + "§4[§lError§r§4] Unknown SubCommand : '§e" + args[0] + "§4'");
			}
		}
		return true;
	}
	
	/* This Methode is a API for Developer. */
	public static EssentialsGreenManager getEssentialsGreenManager(){
		return EGAPI.getAPI();
	}
}