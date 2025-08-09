package org.codris.generic;

import net.kyori.adventure.text.Component;
import net.minestom.server.entity.Player;
import net.minestom.server.scoreboard.Sidebar;

/**
 * Minimal scoreboard helper. Replace with more feature-rich implementation if desired.
 */
public class ScoreboardHandler {
    private ScoreboardHandler() {}

    public static void createLobbyBoard(Player p) {
        // Create a sidebar with a title
        Sidebar sidebar = new Sidebar(Component.text("SheepWars Lobby"));

        // Create and add a scoreboard line with a unique ID, content, and score position
        sidebar.createLine(new Sidebar.ScoreboardLine(
                "waiting_line",               // unique identifier
                Component.text("Waiting for players"),
                1                             // line order (higher = higher on screen)
        ));

        // Add the player to view this sidebar
        sidebar.addViewer(p);
    }

    public static void createArenaBoard(Player p) {
        Sidebar sidebar = new Sidebar(Component.text("SheepWars - Live"));

        sidebar.createLine(new Sidebar.ScoreboardLine(
                "kills_line",
                Component.text("Kills: 0"),
                1
        ));

        sidebar.addViewer(p);
    }
}
