package net.ccbluex.essentialsgreen.listeners;

import org.bukkit.EntityEffect;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.FallingBlock;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.util.Vector;

import net.ccbluex.essentialsgreen.EssentialsGreen;

public class PhysicListener implements Listener {

	@SuppressWarnings("deprecation")
	@EventHandler
	public void ExplosionEvent(EntityExplodeEvent e) {
		//Physic Explosion
		if(!e.isCancelled()) {
			if(!e.blockList().isEmpty()) {
				String pea = EssentialsGreen.INSTANCE.getConfig().getString("PhysicExplosion");
				if(pea.equalsIgnoreCase("true")) {
					e.setYield(0F);
					double x = (double)(Math.random() * 0.2D);
					double y = 0.5D;
					double z = (double)(Math.random() * 0.1D);
					World World = e.getLocation().getWorld();
					for(int i = 0; i < e.blockList().size(); i++) {
						Block b = e.blockList().get(i);
						FallingBlock fb = World.spawnFallingBlock(b.getLocation(), b.getType(), b.getData());
						fb.setDropItem(true);
						fb.setVelocity(new Vector(x,y,z));
						fb.playEffect(EntityEffect.DEATH);
					}
				}
			}
		}
	}
}