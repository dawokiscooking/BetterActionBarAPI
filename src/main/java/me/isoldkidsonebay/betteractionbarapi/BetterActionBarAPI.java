package me.isoldkidsonebay.betteractionbarapi;

import com.connorlinfoot.actionbarapi.ActionBarAPI;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BetterActionBarAPI {

    private static List<ActionBar> repeatingActionBars = new ArrayList<ActionBar>();
    public static Map<Player, ActionBar> allActionBars = new HashMap<Player, ActionBar>();
    private static boolean taskRunning = false;

    /**
     * Do NOT call this method from your code!
     * This only starts the bukkit task to update all ActionBars every second.
     */
    public static void startBukkitTask() {
        if (taskRunning) return;
        taskRunning = true;

        new BukkitRunnable(){
            @Override
            public void run() {
                for (ActionBar ab : repeatingActionBars) {
                    ActionBarAPI.sendActionBar(ab);
                }
            }
        }.runTaskTimer(ActionBarAPI.getInstance(), 20L, 20L);
    }

    /**
     * This shows an ActionBar to a player every second.
     * @param ab The ActionBar object.
     */
    public static void showActionBarEverySecond(ActionBar ab) {
        if (ab.getPlayer() == null || ab.getMsg() == null) {
            Bukkit.getLogger().severe("[ActionBarAPI] ActionBarAPI#sendActionBar(ActionBar) called with a weird ActionBar!");
            return;
        }

        repeatingActionBars.remove(ab);
        allActionBars.remove(ab.getPlayer());

        repeatingActionBars.add(ab);
        allActionBars.put(ab.getPlayer(), ab);
    }

    /**
     * Cleans up the players ActionBar.
     * @param player The player whose ActionBar to cleanup.
     */
    public static void cleanup(Player player) {
        repeatingActionBars.remove(allActionBars.get(player));
        allActionBars.remove(player);
    }

    /**
     * Gets an ActionBar by a player
     * @param player The player whose Actionbar to get.
     */
    public static ActionBar getActionBar(Player player) {
        return allActionBars.get(player);
    }
}
