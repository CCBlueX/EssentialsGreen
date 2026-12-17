/**
 * 
 */
package net.ccbluex.essentialsgreen.APIs;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import org.bukkit.configuration.file.YamlConfiguration;

import com.google.common.io.Files;

/**
 * @author Izuna Seikatsu
 *
 */
public class FileAPI {

	public static InputStream getResource(String filename, Class<?> Class) throws FileNotFoundException {
		return Class.getResourceAsStream("/" + filename);
	}
	
	public static File getFile(String path) {
		return new File(path);
	}
	
	public static void copyfile(InputStream from, File to) throws IOException {
	    OutputStream os = null;
	    try{
	        os = new FileOutputStream(to);
	        byte[] buffer = new byte[1024];
	        int length;
	        while ((length = from.read(buffer)) > 0) {
	            os.write(buffer, 0, length);
	        }
	    }finally{
	        from.close();
	        os.close();
	    }
	}
	
	public static void copyfile(File from, File to) throws IOException {
		Files.copy(from, to);
	}

	public static YamlConfiguration getYaml(String path) {
		return YamlConfiguration.loadConfiguration(new File(path));
	}
}