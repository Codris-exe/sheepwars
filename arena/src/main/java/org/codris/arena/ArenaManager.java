package org.codris.arena;

import net.minestom.server.entity.Player;
import net.minestom.server.coordinate.Pos;
import org.codris.common.Worlds;
import org.codris.generic.GameManager;
import org.codris.generic.ScoreboardHandler;
import org.codris.generic.TeamColor;

import java.util.*;

public class ArenaManager {
    private static final int MIN_PLAYERS = 2;
    private static final List<Player> queue = Collections.synchronizedList(new ArrayList<>());

    private ArenaManager() {}

    public static void init() {
        // nothing required yet
    }

    public static void joinQueue(Player p) {
        synchronized (queue) {
            if (!queue.contains(p)) queue.add(p);
            if (queue.size() >= MIN_PLAYERS) startGame();
        }
    }

    private static void startGame() {
        List<Player> players;
        synchronized (queue) {
            players = new ArrayList<>(queue);
            queue.clear();
        }

        Collections.shuffle(players);
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            TeamColor team = (i % 2 == 0) ? TeamColor.RED : TeamColor.BLUE;
            GameManager.getInstance().assignTeam(p, team);

            // teleport to team spawn in arena instance
            p.setInstance(Worlds.ARENA);
            Pos spawn = new Pos((team == TeamColor.RED ? -10 : 10), 42, 0);
            p.teleport(spawn);

            // give scoreboard
            ScoreboardHandler.createArenaBoard(p);
        }

        // TODO: Start game lifecycle (countdown, spawn sheep, track victory, etc.)
    }
}
