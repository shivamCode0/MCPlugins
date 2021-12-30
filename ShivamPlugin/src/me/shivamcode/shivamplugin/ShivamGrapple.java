package me.shivamcode.shivamplugin;
import java.util.ArrayList;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.util.Vector;
public class ShivamGrapple implements Listener {
	ShivamPlugin plugin;	
	public ShivamGrapple(ShivamPlugin instance) { this.plugin = instance; }
	private ArrayList<Player> nofall = new ArrayList<Player>();
	@EventHandler
	public void onGrappleThrow(PlayerFishEvent e) {	
		Player p = e.getPlayer();
		if (e.getState().equals(PlayerFishEvent.State.FISHING)) return;
        if (!p.hasPermission("shivamplugin.grapple")) return;
         Location target = e.getHook().getLocation();
         if (target == null) {
              e.setCancelled(true);
              return;
         }
         final Vector v = getVectorForPoints(p.getLocation(), target).multiply(2);
         if (!nofall.contains(p)) nofall.add(p);
         if (v.getY() > 1.5) v.setY(1.5);
         p.setVelocity(v);
         
    }
    @EventHandler
    public void onEntityDamage(EntityDamageEvent e) {
         if (!(e.getEntity() instanceof Player)) return;
         if (!e.getCause().equals(DamageCause.FALL)) return;
         Player p = (Player) e.getEntity();
         if (nofall.contains(p)) {
              e.setCancelled(true);
              nofall.remove(p);
         }
    }
    private Vector getVectorForPoints(Location l1, Location l2) {
         double g = -0.08;
         double d = l2.distance(l1);
         double t = d;
         double vX = (1.0+0.07*t) * (l2.getX() - l1.getX())/t;
         double vY = (1.0+0.03*t) * (l2.getY() - l1.getY())/t - 0.5*g*t;
         double vZ = (1.0+0.07*t) * (l2.getZ() - l1.getZ())/t;
         return new Vector(vX, vY, vZ);
    }
}
