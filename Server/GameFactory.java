package TicyTacyToe.Server;

import java.util.Scanner;

public class GameFactory {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[][] board = new String[3][3];

        // Fill the board with empty spaces
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                board[row][column] = " ";
            }
        }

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

            if (message.startsWith("SVR GAME MOVE")) {

                String player = getValue(message, "PLAYER");
                String moveValue = getValue(message, "MOVE");

                if (moveValue != null) {

                    int move = Integer.parseInt(moveValue);

                    int row = move / 3;
                    int column = move % 3;

                    // Determine the symbol
                    String symbol;

                    if (player.equals(username)) {
                        symbol = "X";
                    } else {
                        symbol = "O";
                    }

                    board[row][column] = symbol;

                    printBoard(board);
                }
            }

            else if (message.startsWith("SVR GAME YOURTURN")) {

                System.out.print("Your move (row,column): ");

                String input = scanner.nextLine();

                String[] coordinates = input.split(",");

                if (coordinates.length != 2) {
                    System.out.println(
                            "Invalid input. Use row,column (for example 1,2)."
                    );
                    continue;
                }

                try {
                    int row = Integer.parseInt(coordinates[0].trim());
                    int column = Integer.parseInt(coordinates[1].trim());

                    if (row < 1 || row > 3 || column < 1 || column > 3) {
                        System.out.println(
                                "Invalid move. Row and column must be between 1 and 3."
                        );
                        continue;
                    }

                    // Convert 1-3 coordinates to server move 0-8
                    int move = (row - 1) * 3 + (column - 1);

                    // Check if the position is already occupied
                    if (!board[row - 1][column - 1].equals(" ")) {
                        System.out.println("That position is already occupied.");
                        continue;
                    }

                    System.out.println("Sending move: " + move);

                    gameServer.move(move);

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Invalid input. Use row,column (for example 1,2)."
                    );
                }
            }

            else if (message.startsWith("SVR GAME WIN")) {

                printBoard(board);
                System.out.println("You won!");
                running = false;
            }

            else if (message.startsWith("SVR GAME LOSS")) {

                printBoard(board);
                System.out.println("You lost!");
                running = false;
            }

            else if (message.startsWith("SVR GAME DRAW")) {

                printBoard(board);
                System.out.println("The game ended in a draw.");
                running = false;
            }
        }

        gameServer.disconnect();
        scanner.close();

        System.out.println("Game ended.");
    }

    private static void printBoard(String[][] board) {

        System.out.println();
        System.out.println("-------------");

        for (int row = 0; row < 3; row++) {

            System.out.print("| ");

            for (int column = 0; column < 3; column++) {
                System.out.print(board[row][column] + " | ");
            }

            System.out.println();
            System.out.println("-------------");
        }

        System.out.println();
    }

    private static String getValue(String message, String key) {

        String search = key + ": \"";
        int start = message.indexOf(search);

        if (start == -1) {
            return null;
        }

        start += search.length();

        int end = message.indexOf("\"", start);

        if (end == -1) {
            return null;
        }

        return message.substring(start, end);
    }
}