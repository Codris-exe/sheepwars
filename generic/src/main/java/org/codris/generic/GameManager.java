package org.codris.generic;

import net.minestom.server.MinecraftServer;
import net.minestom.server.entity.Player;
import net.minestom.server.timer.TaskSchedule;
import org.codris.common.PlayerData;
import org.codris.common.TeamColor;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Central game manager (singleton). Manages PlayerData lifecycle and simple game utilities.
 */

public class GameManager {
    private static final GameManager INSTANCE = new GameManager();

    // In-memory player data (active players)
    private final Map<UUID, PlayerData> activePlayers = new ConcurrentHashMap<>();

    // Team assignments tracked via UUID sets
    private final Set<UUID> redTeam = ConcurrentHashMap.newKeySet();
    private final Set<UUID> blueTeam = ConcurrentHashMap.newKeySet();

    private GameManager() {}

    public static GameManager getInstance() {
        return INSTANCE;
    }

    public void init() {
        // Any initialization (register periodic saves, load config, etc.)
        // Example: periodic autosave (calls saveAll every 60s)
        MinecraftServer.getSchedulerManager()
                .buildTask(this::saveAll)
                .delay(TaskSchedule.seconds(60))
                .repeat(TaskSchedule.seconds(60))
                .schedule();
    }

    // Called when player enters server (create or load PlayerData)
    public void addPlayer(Player player) {
        UUID uuid = player.getUuid();
        PlayerData pd = activePlayers.computeIfAbsent(uuid, u -> {
            PlayerData loaded = PlayerData.loadFromDisk(u);
            if (loaded != null) {
                // reattach player reference
                loaded.setPlayer(player);
                return loaded;
            } else {
                return new PlayerData(player);
            }
        });

        // ensure username and player reference are current
        pd.setUsername(player.getUsername());
        pd.setPlayer(player);
    }

    // Called on disconnect
    public void removePlayer(Player player) {
        UUID uuid = player.getUuid();
        PlayerData pd = activePlayers.remove(uuid);
        if (pd != null) {
            // persist if desired
            pd.saveToDisk();
        }
        redTeam.remove(uuid);
        blueTeam.remove(uuid);
    }

    public PlayerData getPlayerData(Player player) {
        return activePlayers.get(player.getUuid());
    }

    public Collection<PlayerData> getAllActive() {
        return Collections.unmodifiableCollection(activePlayers.values());
    }

    // Team helpers
    public void assignTeam(Player player, TeamColor team) {
        UUID uuid = player.getUuid();
        redTeam.remove(uuid);
        blueTeam.remove(uuid);
        if (team == TeamColor.RED) redTeam.add(uuid);
        else if (team == TeamColor.BLUE) blueTeam.add(uuid);

        PlayerData pd = getPlayerData(player);
        if (pd != null) pd.setTeam(team);
    }

    public boolean isInRedTeam(Player player) { return redTeam.contains(player.getUuid()); }
    public boolean isInBlueTeam(Player player) { return blueTeam.contains(player.getUuid()); }

    // Save all active players (call periodically or on shutdown)
    public void saveAll() {
        for (PlayerData pd : activePlayers.values()) {
            pd.saveToDisk();
        }
    }

    // Simple example countdown that messages players — fix or extend as needed.
    public void startCountdown(int seconds) {
        final int[] remaining = { seconds };
        MinecraftServer.getSchedulerManager()
                .buildTask(() -> {
                    if (remaining[0] <= 0) {
                        // countdown complete - start match
                        // TODO: trigger ArenaManager.startMatch()
                    } else {
                        // broadcast to players in lobby or queued players
                        for (PlayerData pd : activePlayers.values()) {
                            Player p = pd.getPlayer();
                            if (p != null && p.isOnline()) {
                                p.sendMessage("§eMatch starts in " + remaining[0] + "s");
                            }
                        }
                        remaining[0]--;
                    }
                })
                .delay(TaskSchedule.seconds(1))
                .repeat(TaskSchedule.seconds(1))
                .schedule();
    }
}
