package net.ccbluex.essentialsgreen.Plugin;

import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;

public class PluginLoader {
	
	public static PluginLoader maintance;
	static ArrayList<Plugin> plugins = new ArrayList<>();
	
	public PluginLoader(){
		
	}

	public static Plugin getPlugin(String name){
		for(Plugin plugin : plugins){
			if(plugin.getName().equalsIgnoreCase(name)){
				return plugin;
			}
		}
		return null;
	}
	
	@SuppressWarnings("resource")
	public void loadPlugins() throws FileNotFoundException, IOException, ClassNotFoundException, InstantiationException, IllegalAccessException {
		File[] jarFiles = new File("plugins/EssentialsGreen/plugins").listFiles(new FileFilter(){            
			@Override
			public boolean accept(File f){
				return f.getName().toLowerCase().endsWith(".jar");
			}
		});

		URL[] urls = new URL[jarFiles.length];
		for(int i=0; i<jarFiles.length; i++){
			urls[i] = jarFiles[i].toURI().toURL();
		}

		ClassLoader loader = new URLClassLoader(urls);

		for(File jarFile : jarFiles){        
			JarInputStream jaris = new JarInputStream(new FileInputStream(jarFile));
			JarEntry entry;
			while((entry = jaris.getNextJarEntry()) != null){              
				if(entry.getName().toLowerCase().endsWith(".class")){
					String className = entry.getName().substring(0, entry.getName().length() - 6).replace('/', '.');
					Class<?> cls = loader.loadClass(className);
					for(Class<?> i : cls.getInterfaces()){
						if(i.equals(Plugin.class)){
							plugins.add((Plugin)cls.newInstance());
							break;
						}
					}                    
				}
			}
		}
	}
	
	public void enableplugins(){
		for(Plugin plugin : plugins){
			plugin.onEnable();
		}
	}
	
	public void disableplugins(){
		for(Plugin plugin : plugins){
			plugin.onDisable();
		}
	}
}