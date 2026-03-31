package bg.sofia.uni.fmi.mjt.dungeons.command;

import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;

import java.util.concurrent.CompletableFuture;

public record GameCommand(
        Command command,
        Player player,
        CompletableFuture<CommandResult> response) {
}
