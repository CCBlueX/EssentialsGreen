/**
 * 
 */
package net.ccbluex.essentialsgreen.signs;

import org.bukkit.Bukkit;
import org.bukkit.block.Sign;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import net.ccbluex.essentialsgreen.APIs.ItemAPI;
import net.ccbluex.essentialsgreen.APIs.StringAPI;
import net.ccbluex.essentialsgreen.utils.EventSign;

/**
 * @author Izuna Seikatsu
 *
 */
@SuppressWarnings("all")
public class ItemSign extends EventSign {
	
	/**
	 * @param name
	 */
	public ItemSign() {
		super("ItemSign");
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#getTag()
	 */
	@Override
	public String getTag() {
		return "[Item]";
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#change(org.bukkit.block.Sign)
	 */
	@Override
	public Sign change(Player p, Sign sign) {
		if(p.hasPermission("EssentialsGreen.create.ItemSign")) {
			if(sign.getLine(1) != null) {
				sign.setLine(0, "§1[Item]");
				if(sign.getLine(1).split(":").length == 2) {
					String[] splits = sign.getLine(1).split(":");
					if(StringAPI.getCount(sign.getLine(1), ':') == 1) {
						int ID = Integer.parseInt(splits[0]);
						if(!ItemAPI.checkID(ID))
							sign.setLine(1, "§4Error Item");
					}else sign.setLine(1, "§4Error Item");
				}else sign.setLine(1, "<ID:SubID>");
			}else sign.setLine(1, "<ID:SubID>");
		}
		return sign;
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#execute(org.bukkit.entity.Player, java.lang.String[], org.bukkit.block.Sign)
	 */
	@Override
	public void execute(Player p, Sign sign) {
		if(sign.getLine(0).equalsIgnoreCase("§1[Item]")) {
			if(!sign.getLine(1).equalsIgnoreCase("§4Error Item")) {
				String[] split = sign.getLine(1).split(":");
				ItemStack item = new ItemStack(new Integer(split[0]), 1, (short) 0, new Byte(split[1]));
				item.setAmount(item.getMaxStackSize());
				Inventory inventory = Bukkit.createInventory(null, InventoryType.CHEST, "§1§l[ITEM]");
				for(int i = 0; i < inventory.getSize(); i++)
					inventory.setItem(i, item);
				p.openInventory(inventory);
			}
		}
	}
}