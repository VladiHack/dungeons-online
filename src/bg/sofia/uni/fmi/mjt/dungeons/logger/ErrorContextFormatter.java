package bg.sofia.uni.fmi.mjt.dungeons.logger;

import bg.sofia.uni.fmi.mjt.dungeons.command.Command;
import bg.sofia.uni.fmi.mjt.dungeons.constants.logging.LoggingConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;

public final class ErrorContextFormatter {

    private ErrorContextFormatter() {
    }

    public static String format(Command cmd, Player player) {
        StringBuilder argsBuilder = new StringBuilder();

        String[] args = cmd.arguments();
        for (int i = 0; i < args.length; i++) {
            argsBuilder.append(args[i]);
            if (i < args.length - 1) {
                argsBuilder.append(LoggingConstants.ARG_SEPARATOR);
            }
        }

        String playerPart = (player == null)
                ? LoggingConstants.NO_PLAYER
                : String.valueOf(player.getId());

        return LoggingConstants.CONTEXT_COMMAND + cmd.command()
                + LoggingConstants.CONTEXT_ARGS + argsBuilder
                + LoggingConstants.CONTEXT_PLAYER + playerPart;
    }
}
