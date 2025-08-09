package org.codris.hub;

import net.minestom.server.MinecraftServer;
import net.minestom.server.entity.Player;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent;
import net.minestom.server.event.player.PlayerDisconnectEvent;
import org.codris.common.Worlds;
import org.codris.generic.GameManager;
import org.codris.generic.ScoreboardHandler;

public class LobbyManager {
    private LobbyManager() {}

    public static void init() {
        GlobalEventHandler geh = MinecraftServer.getGlobalEventHandler();

        // Configure spawn instance & create PlayerData on join
        geh.addListener(AsyncPlayerConfigurationEvent.class, event -> {
            // set the initial instance for the player
            event.setSpawningInstance(Worlds.LOBBY);

            Player player = event.getPlayer();
            // set respawn point
            player.setRespawnPoint(new Pos(0, 42, 0));

            // register player in game manager
            GameManager.getInstance().addPlayer(player);

            // show lobby scoreboard once they actually join
            // scoreboard should also be created when fully in instance (optional)
        });

        // Clean up on disconnect
        geh.addListener(PlayerDisconnectEvent.class, event -> {
            GameManager.getInstance().removePlayer(event.getPlayer());
        });
    }

    public static void sendToLobby(Player p) {
        p.setInstance(Worlds.LOBBY);
        p.teleport(new Pos(0, 42, 0));
        p.setAllowFlying(true);
        ScoreboardHandler.createLobbyBoard(p);
    }
}
