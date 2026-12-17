/**
 * 
 */
package net.ccbluex.essentialsgreen.managers;

import java.util.ArrayList;

import org.bukkit.block.Sign;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.player.PlayerInteractEvent;

import net.ccbluex.essentialsgreen.signs.ColorSign;
import net.ccbluex.essentialsgreen.signs.CommandSign;
import net.ccbluex.essentialsgreen.signs.ItemSign;
import net.ccbluex.essentialsgreen.signs.WarpSign;
import net.ccbluex.essentialsgreen.utils.EventSign;

/**
 * @author Izuna Seikatsu
 *
 */
public class SignManager implements Listener {

	private ArrayList<EventSign> signs = new ArrayList<>();
	
	public void init() {
		registerSign(new ItemSign());
		registerSign(new ColorSign());
		registerSign(new CommandSign());
		registerSign(new WarpSign());
	}
	
	public void registerSign(EventSign sign) {
		signs.add(sign);
	}
	
	@EventHandler
	public void onInteract(PlayerInteractEvent e) {
		Player p = e.getPlayer();
		if(e.getAction().equals(Action.RIGHT_CLICK_BLOCK)) {
			if(e.getClickedBlock().getState() instanceof Sign) {
				Sign s = (Sign)e.getClickedBlock().getState();
				for(EventSign sign : signs)
					sign.execute(p, s);
			}
		}
	}
	
	@EventHandler
	public void onSignChange(SignChangeEvent e) {
		Player p = e.getPlayer();
		for(EventSign eventsign : signs) {
			if(eventsign.getTag() == null || (e.getLine(0) != null && eventsign.getTag().equalsIgnoreCase(e.getLine(0)))) {
				Sign currentsign = (Sign)e.getBlock().getState();
				for(int i = 0; i < e.getLines().length; i++) {
					currentsign.setLine(i, e.getLine(i));
				}
				
				Sign sign = eventsign.change(p, currentsign);
				for(int i = 0; i < sign.getLines().length; i++) {
					e.setLine(i, sign.getLine(i));
				}
			}
		}
	}
}