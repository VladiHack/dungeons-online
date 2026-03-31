package bg.sofia.uni.fmi.mjt.dungeons.server;

import bg.sofia.uni.fmi.mjt.dungeons.command.Command;
import bg.sofia.uni.fmi.mjt.dungeons.command.CommandCreator;
import bg.sofia.uni.fmi.mjt.dungeons.command.CommandExecutor;
import bg.sofia.uni.fmi.mjt.dungeons.command.CommandResult;
import bg.sofia.uni.fmi.mjt.dungeons.constants.network.NetworkConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.player.Player;
import bg.sofia.uni.fmi.mjt.dungeons.logger.ErrorLogger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientRequestHandler implements Runnable {

    private final Socket socket;
    private final CommandExecutor commandExecutor;

    private Player player;

    public ClientRequestHandler(Socket socket, CommandExecutor commandExecutor) {
        this.socket = socket;
        this.commandExecutor = commandExecutor;
    }

    @Override
    public void run() {
        try (PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             socket) {

            handleClient(in, out);

        } catch (IOException e) {
            ErrorLogger.log(buildErrorContext(), e);
        } catch (Exception e) {
            ErrorLogger.log("Unexpected error in client handler.", e);
        }
    }

    private void handleClient(BufferedReader in, PrintWriter out) throws IOException {
        String inputLine;
        while ((inputLine = in.readLine()) != null) {
            processInputLine(inputLine, out);
        }
    }

    private void processInputLine(String inputLine, PrintWriter out) {
        Command cmd = CommandCreator.newCommand(inputLine);
        CommandResult result = commandExecutor.execute(cmd, player);

        updatePlayerIfNeeded(result);
        sendResponse(out, result.message());
    }

    private void updatePlayerIfNeeded(CommandResult result) {
        if (player == null && result.player() != null) {
            player = result.player();
        }
    }

    private void sendResponse(PrintWriter out, String message) {
        for (String line : message.split(System.lineSeparator())) {
            out.println(line);
        }
        out.println(NetworkConstants.RESPONSE_END_MARKER);
    }

    private String buildErrorContext() {
        String context = "Client connection error.";

        if (player != null) {
            context += " Player=" + player.getId() + ".";
        } else {
            context += " Player=NO_PLAYER.";
        }

        context += " RemoteAddress=" + socket.getRemoteSocketAddress();
        return context;
    }
}