package TicyTacyToe.Server;

import java.util.Scanner;

public class GameFactory {

    //just for now to test out online
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your username: ");
        String username = scanner.nextLine().toLowerCase();

        GameServer gameServer = new GameServer(username);

        System.out.println("Connecting to server...");
        gameServer.connect();

        System.out.println("Logging in...");
        gameServer.login();

        System.out.println("Subscribing to Tic-Tac-Toe...");
        gameServer.subscribe("tic-tac-toe");

        System.out.println("Waiting for an opponent...");

        boolean running = true;

        while (running) {

            String message = gameServer.receiveMessage();

            if (message == null) {
                System.out.println("Connection to server lost.");
                break;
            }

            System.out.println("SERVER: " + message);

            if (message.startsWith("SVR GAME YOURTURN")) {

                System.out.print("Your move (0-8): ");

                int move = scanner.nextInt();

                while (move < 0 || move > 8) {
                    System.out.print("Invalid move. Enter a number from 0-8: ");
                    move = scanner.nextInt();
                }

                gameServer.move(move);
            }

            else if (message.startsWith("SVR GAME WIN")) {

                System.out.println("You won!");
                running = false;
            }

            else if (message.startsWith("SVR GAME LOSS")) {

                System.out.println("You lost!");
                running = false;
            }

            else if (message.startsWith("SVR GAME DRAW")) {

                System.out.println("The game ended in a draw.");
                running = false;
            }
        }

        gameServer.disconnect();
        scanner.close();

        System.out.println("Game ended.");
    }
}
