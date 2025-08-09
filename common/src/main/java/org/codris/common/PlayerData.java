package org.codris.common;

import net.minestom.server.entity.Player;
import org.codris.generic.TeamColor;

import java.util.UUID;

/**
 * In-memory player data object.
 * Add persistence (file / DB) in saveToDisk/loadFromDisk methods if you want to persist across restarts.
 */
public class PlayerData {

    private final UUID uuid;
    private String username;
    private int kills;
    private int deaths;
    private int coins;
    private TeamColor team = TeamColor.NONE;

    // Keep a transient reference to the Minestom Player for convenience (not required)
    private transient Player player;

    public PlayerData(Player player) {
        this.uuid = player.getUuid();
        this.username = player.getUsername();
        this.player = player;
        this.kills = 0;
        this.deaths = 0;
        this.coins = 0;
        this.team = TeamColor.NONE;
    }

    public UUID getUuid() { return uuid; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public Player getPlayer() { return player; }
    public void setPlayer(Player player) { this.player = player; }

    public int getKills() { return kills; }
    public void addKill() { this.kills++; }

    public int getDeaths() { return deaths; }
    public void addDeath() { this.deaths++; }

    public int getCoins() { return coins; }
    public void addCoins(int amount) { this.coins += amount; }
    public void removeCoins(int amount) { this.coins = Math.max(0, this.coins - amount); }

    public TeamColor getTeam() { return team; }
    public void setTeam(TeamColor team) { this.team = team; }

    // ---------- Persistence placeholders ----------
    // Implement these methods to persist/load data (e.g., JSON/YAML/database).
    public void saveToDisk() {
        // TODO: implement persistence (file/DB). Called on disconnect or periodic save.
    }

    public static PlayerData loadFromDisk(UUID uuid) {
        // TODO: implement loading by UUID. If nothing found, return null and caller will create fresh.
        return null;
    }
}