package net.ccbluex.APIs;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

@SuppressWarnings("all")
public class ItemAPI {
	
	public static Boolean checkMaterial(String Materiel){
		if(Material.matchMaterial(Materiel) != null)
			return true;
		else
			return false;
	}
	
	public static Boolean checkID(int id){
		if(Material.getMaterial(id) == null)
			return false;
		else
			return true;
	}
	
	public static Material getMaterial(int id){;
		return Material.getMaterial(id);
	}
	
	public static int getID(Material material){
		return new ItemStack(material).getType().getId();
	}
}