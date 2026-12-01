package TicyTacyToe.Server;

import java.io.*;
import java.net.Socket;

public class ClientConnectie {

    private static final String SERVER_IP = "20.61.215.167";
    private static final int SERVER_PORT = 8023;

    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;

    public void connect() {
        try {
            socket = new Socket(SERVER_IP, SERVER_PORT);

            reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true
            );

            System.out.println("Connected to the server.");

        } catch (IOException e) {
            System.out.println("Could not connect to the server.");
            e.printStackTrace();
        }
    }

    public void sendMessage(String message) {
        if (writer != null) {
            writer.println(message);
        }
    }

    public String receiveMessage() {
        try {
            if (reader != null) {
                return reader.readLine();
            }
        } catch (IOException e) {
            System.out.println("Could not receive message from server.");
        }

        return null;
    }

    public void disconnect() {
        try {
            if (writer != null) {
                writer.println("logout");
            }

            if (socket != null && !socket.isClosed()) {
                socket.close();
            }

            System.out.println("Disconnected from the server.");

        } catch (IOException e) {
            System.out.println("Could not disconnect from the server.");
        }
    }
}