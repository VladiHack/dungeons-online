package bg.sofia.uni.fmi.mjt.dungeons.server;

import bg.sofia.uni.fmi.mjt.dungeons.command.CommandExecutor;
import bg.sofia.uni.fmi.mjt.dungeons.constants.network.NetworkConstants;
import bg.sofia.uni.fmi.mjt.dungeons.constants.network.ServerConstants;
import bg.sofia.uni.fmi.mjt.dungeons.constants.game.GameConstants;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.GameMap;
import bg.sofia.uni.fmi.mjt.dungeons.game.map.MapFactory;
import bg.sofia.uni.fmi.mjt.dungeons.game.state.InMemoryGameState;
import bg.sofia.uni.fmi.mjt.dungeons.logger.ErrorLogger;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Executors;

public class Server {

    private static final int SERVER_PORT = NetworkConstants.PORT;
    private static final int MAX_EXECUTOR_THREADS = ServerConstants.MAX_EXECUTOR_THREADS;

    static void main() {
        Thread.currentThread().setName(ServerConstants.SERVER_THREAD_NAME);

        InMemoryGameState gameState = initializeGameState();
        CommandExecutor commandExecutor = new CommandExecutor(gameState);

        startServer(commandExecutor);
    }

    private static InMemoryGameState initializeGameState() {
        GameMap map = MapFactory.createRandomMap();
        InMemoryGameState gameState = new InMemoryGameState(map);

        spawnInitialMinions(gameState);
        return gameState;
    }

    private static void spawnInitialMinions(InMemoryGameState gameState) {
        for (int i = 0; i < GameConstants.INITIAL_MINIONS; i++) {
            gameState.spawnMinion();
        }
    }

    private static void startServer(CommandExecutor commandExecutor) {
        try (ServerSocket serverSocket = new ServerSocket(SERVER_PORT);
             var clientExecutor = Executors.newFixedThreadPool(MAX_EXECUTOR_THREADS)) {

            logServerStarted();

            while (true) {
                Socket clientSocket = serverSocket.accept();
                logClientConnected(clientSocket);

                clientExecutor.execute(new ClientRequestHandler(clientSocket, commandExecutor));
            }

        } catch (IOException e) {
            ErrorLogger.log("Server startup or socket error. Port=" + SERVER_PORT, e);
            System.out.println("Server error occurred. Check the server logs for details.");
        }
    }

    private static void logServerStarted() throws IOException {
        InetAddress serverAddress = InetAddress.getLocalHost();
        System.out.println("Server started on " +
                serverAddress.getHostAddress() +
                " and listening for connection requests on port " +
                SERVER_PORT);
    }

    private static void logClientConnected(Socket clientSocket) {
        System.out.println("Accepted connection request from client " +
                clientSocket.getInetAddress() +
                ":" +
                clientSocket.getPort());
    }
}