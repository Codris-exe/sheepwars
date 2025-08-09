package org.codris.loader;

import net.minestom.server.MinecraftServer;
import net.minestom.server.extras.MojangAuth;
import org.codris.common.Worlds;
import org.codris.generic.GameManager;

public class LoaderMain {
    public static void main(String[] args) {
        // Initialize Minestom
        MinecraftServer server = MinecraftServer.init();

        // Optional: enable Mojang auth if desired
        MojangAuth.init();

        // Initialize worlds and game manager
        Worlds.init();
        GameManager.getInstance().init();

        // Start the server
        server.start("0.0.0.0", 25565);
    }
}
