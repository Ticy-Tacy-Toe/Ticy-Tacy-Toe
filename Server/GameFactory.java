package TicyTacyToe.Server;

import java.util.Scanner;

public class GameFactory {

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

                System.out.print("Your move (row,column): ");

                String input = scanner.nextLine();

                String[] coordinates = input.split(",");

                if (coordinates.length != 2) {
                    System.out.println("Invalid input. Use row,column (for example 1,2).");
                    continue;
                }

                try {
                    int row = Integer.parseInt(coordinates[0].trim());
                    int column = Integer.parseInt(coordinates[1].trim());

                    if (row < 1 || row > 3 || column < 1 || column > 3) {
                        System.out.println("Invalid move. Row and column must be between 1 and 3.");
                        continue;
                    }

                    int move = (row - 1) * 3 + (column - 1);

                    System.out.println("Sending move: " + move);

                    gameServer.move(move);


                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Use row,column (for example 1,2).");
                }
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
