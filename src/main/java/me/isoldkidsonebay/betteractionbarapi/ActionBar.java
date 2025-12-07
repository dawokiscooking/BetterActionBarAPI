package me.isoldkidsonebay.betteractionbarapi;

import org.bukkit.entity.Player;

public class ActionBar {

    Player player;
    String msg;

    public ActionBar(Player player, String msg) {
        this.msg = msg;
        this.player = player;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }

    public Player getPlayer() {
        return player;
    }
}
