package org.codris.common;


import net.minestom.server.MinecraftServer;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.event.GlobalEventHandler;
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent;
import net.minestom.server.instance.Instance;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.instance.InstanceManager;
import net.minestom.server.instance.block.Block;
import net.minestom.server.instance.generator.GenerationUnit;

public class Worlds {
    public static Instance LOBBY;
    public static Instance ARENA;

    private Worlds() {}

    public static void init() {
        InstanceManager im = MinecraftServer.getInstanceManager();

        // Create a void/flat lobby instance
        InstanceContainer lobby = im.createInstanceContainer();
        lobby.setGenerator((GenerationUnit unit) ->
                unit.modifier().fillHeight(0, 0, Block.AIR)
        );
        LOBBY = lobby;

        // Create a void/flat arena instance
        InstanceContainer arena = im.createInstanceContainer();
        arena.setGenerator((GenerationUnit unit) ->
                unit.modifier().fillHeight(0, 0, Block.AIR)
        );
        ARENA = arena;

        // Configure initial player spawning instance and respawn point
        GlobalEventHandler geh = MinecraftServer.getGlobalEventHandler();
        geh.addListener(AsyncPlayerConfigurationEvent.class, event -> {
            event.setSpawningInstance(LOBBY);
            event.getPlayer().setRespawnPoint(new Pos(0, 42, 0));
        });
    }
}