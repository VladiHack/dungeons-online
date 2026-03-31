package bg.sofia.uni.fmi.mjt.dungeons.client;

import bg.sofia.uni.fmi.mjt.dungeons.constants.network.ClientConstants;
import bg.sofia.uni.fmi.mjt.dungeons.constants.network.NetworkConstants;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    static void main() {
        try (Socket socket = new Socket(NetworkConstants.HOST, NetworkConstants.PORT);
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner scanner = new Scanner(System.in)) {

            Thread.currentThread().setName(ClientConstants.CLIENT_THREAD_NAME_PREFIX + socket.getLocalPort());
            System.out.println("Connected to the server.");
            System.out.println("To join the game type \"join <id>\"");

            while (true) {
                System.out.print("Enter message: ");
                String message = scanner.nextLine();
                if (ClientConstants.QUIT_COMMAND.equals(message)) {
                    break;
                }

                writer.println(message);

                String line;
                while ((line = reader.readLine()) != null && !line.equals(NetworkConstants.RESPONSE_END_MARKER)) {
                    System.out.println(line);
                }

            }

        } catch (IOException e) {
            System.out.println("Unable to connect to the server. Please try again later.");
        }
    }
}
