package net.ccbluex.essentialsgreen;

import java.io.File;
import java.io.IOException;
import java.util.logging.Logger;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.mcstats.Metrics;

import net.ccbluex.APIs.NetworkAPI;
import net.ccbluex.essentialsgreen.Player.User;
import net.ccbluex.essentialsgreen.commands.*;
import net.ccbluex.essentialsgreen.listeners.*;
import net.ccbluex.essentialsgreen.managers.EssentialsGreenManager;
import net.gravitydevelopment.updater.Updater;
import net.gravitydevelopment.updater.Updater.UpdateResult;

public class EssentialsGreen extends JavaPlugin {

	/* The maintance as static to load easy the maintance */
	public static EssentialsGreen instance;
	/* Logger */
	Logger log;
	/* The prefix of the plugin */
	public static String prefix;
	/* Save here the loaded metrics of the EssentialsGreen plugin*/
	Metrics metrics;
	/* Here save the Spawn file */
	public File SpawnFile;
	public YamlConfiguration SpawnYaml;
	
	@Override
	public void onLoad(){
		/* Load the maintance! */{
			instance = this;
		}
		
		/* Load the Logger */{
			log = getLogger();
		}
		
		/* Say to the logger the server is starting! */
		logger.startserver();
		/* Create the files! */{
			//File: plugins/EssentialsGreen/config.yml
			saveDefaultConfig();
			//File: plugins/EssentialsGreen/message.yml / extra load!
			getEssentialsGreenManager().getMessageManager().createifnotexist();
			//Load prefix
			prefix = getEssentialsGreenManager().getMessageManager().getMessage("prefix").toString() + " ";
			//File: plugins/EssentialsGreen/spawn.yml
			saveResource("spawn.yml", false);
			SpawnFile = new File("plugins/EssentialsGreen/spawn.yml");
			SpawnYaml = YamlConfiguration.loadConfiguration(SpawnFile);
			//File: plugins/EssentialsGreen/users
			File UserdataFile = new File("plugins/EssentialsGreen/users");
			UserdataFile.mkdir();
			//File: plugins/EssentialsGreen/Warp
			File WarpFile = new File("plugins/EssentialsGreen/Warp");
			WarpFile.mkdir();
			//File: plugins/EssentialsGreen/backups
			File backupFile = new File("plugins/EssentialsGreen/backups");
			backupFile.mkdir();
			//File: plugins/EssentialsGreen/plugins
			File pluginsFile = new File("plugins/EssentialsGreen/plugins");
			pluginsFile.mkdir();
		}
	}
	
	@Override
	public void onEnable(){
		//Start: onEnable
		log.info(prefix + getEssentialsGreenManager().getMessageManager().getMessage("isenable"));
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
		//Auto-Updater
		Thread AutoUp = new Thread(new Runnable() {
			
			@Override
			public void run() {
				Updater update = new Updater(EssentialsGreen.instance, 91293, getFile(), Updater.UpdateType.NO_DOWNLOAD, false);
				if(update.getResult() == UpdateResult.UPDATE_AVAILABLE){
					log.info(getEssentialsGreenManager().getMessageManager().getMessage("NewVersion"));
					try{
						log.info(getEssentialsGreenManager().getMessageManager().getMessage("Updateisdown"));
						NetworkAPI.downloadFile(update.getLatestFileLink(), "plugins/" + update.getLatestName() + ".jar");
						log.info(getEssentialsGreenManager().getMessageManager().getMessage("Updateisfinish"));
					}catch(IllegalStateException | IOException e){
						e.printStackTrace();
					}
				}else if(update.getResult() == UpdateResult.NO_UPDATE){
					log.info(getEssentialsGreenManager().getMessageManager().getMessage("NoNewVersion"));
				}else{
					log.info(getEssentialsGreenManager().getMessageManager().getMessage("NoInternetConnection"));
				}
			}
		});
		AutoUp.start();
		log.info(prefix + getEssentialsGreenManager().getMessageManager().getMessage("enable"));
	}
	
	@Override
	public void onDisable(){
		log.info(prefix + getEssentialsGreenManager().getMessageManager().getMessage("isdisable"));
		/* Say to the logger the server is stopping! */
		logger.stopserver();
		/* Stop Metrics */
		stopMetrics();
		log.info(prefix + getEssentialsGreenManager().getMessageManager().getMessage("disable"));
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
//		registerCommand("tempban", new tempban());
		registerCommand("vanish", new vanish());
		registerCommand("chat", new chat());
//		registerCommand("backup", new backup());
		registerCommand("ping", new ping());
	}
	
	private void registerListeners(){
		registerListener(new EGListener(instance));
		registerListener(new PhysicExplosionListener(instance));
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
				try{
					getEssentialsGreenManager().ReloadGroupPrefix();
				}catch(IOException e){
					e.printStackTrace();
				}
			}
		}, 0, 5);
	}
	
	public void startMetrics(){
		try{
	        metrics = new Metrics(this);
	        if(metrics.isOptOut()){
	        	metrics.start();
		        System.out.println(prefix + getEssentialsGreenManager().getMessageManager().getMessage("MetricsStart"));
	        }else{
		        throw new Exception();
	        }
	    }catch(Exception e){
	        System.err.println(prefix + getEssentialsGreenManager().getMessageManager().getMessage("MetricsStartFailed"));
	    }
	}
	
	public void stopMetrics(){
		try{
			metrics.disable();
			System.out.println(prefix + getEssentialsGreenManager().getMessageManager().getMessage("MetricsStop"));
		}catch(Exception e){
			System.err.println(prefix + getEssentialsGreenManager().getMessageManager().getMessage("MetricsStopFailed"));
			e.printStackTrace();
		}
	}
	
	private void registerCommand(String command, CommandExecutor ce){
		getCommand(command).setExecutor(ce);
		getCommand(command).setTabCompleter(new TabCompleteListener());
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
						//Message yml do not need a reload!
						sender.sendMessage("§7Message Config reload!");
						for(Player p : Bukkit.getOnlinePlayers()){
							User user = getEssentialsGreenManager().getUserManager().getUser(p.getUniqueId());
							try{
								user.UpdateUserFile();
							}catch(IOException e){
								e.printStackTrace();
							}
						}
						sender.sendMessage(prefix + "Reload completed");
					}else sender.sendMessage(prefix + getEssentialsGreenManager().getMessageManager().getMessage("nopermissions"));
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