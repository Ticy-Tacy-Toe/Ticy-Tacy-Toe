
package TicyTacyToe.Server;

import java.util.Scanner;

import TicyTacyToe.Engine.GameEngine;
import TicyTacyToe.Engine.Move;
import TicyTacyToe.Engine.Players.HumanPlayer;
import TicyTacyToe.Engine.Players.Player;
import TicyTacyToe.Games.TicTacToe.TicTacToeGame;
import TicyTacyToe.Games.TicTacToe.TicTacToeMove;

public class GameFactory {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your username: ");
        String username = scanner.nextLine().toLowerCase();

        GameServer gameServer = new GameServer(username);

        // Create game engine
        Player player1 = new HumanPlayer("Player 1", 1);
        Player player2 = new HumanPlayer("Player 2", 2);

        TicTacToeGame game = new TicTacToeGame(player1, player2);
        GameEngine engine = new GameEngine(game);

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

            // Handle incoming player moves
            if (message.startsWith("SVR GAME MOVE")
                    || message.startsWith("SVR GAME CHOOSE")) {

                try {

                    // Extract player name
                    String playerName = message.substring(
                            message.indexOf("PLAYER:") + 7
                    ).split("[,}]")[0].replace("\"", "").trim();

                    // Determine which field contains the move
                    String moveField = message.startsWith("SVR GAME CHOOSE")
                            ? "CHOOSE:"
                            : "MOVE:";

                    int moveIndex = message.indexOf(moveField);

                    if (moveIndex == -1) {
                        System.out.println("Move field not found: " + message);
                        continue;
                    }

                    // Extract move value
                    String moveValue = message.substring(
                            moveIndex + moveField.length()
                    ).split("[,}]")[0].replace("\"", "").trim();

                    int serverMove = Integer.parseInt(moveValue);

                    // Ignore our own move because it is already applied locally
                    if (!playerName.equalsIgnoreCase(username)) {

                        int row = serverMove / 3;
                        int column = serverMove % 3;

                        System.out.println(
                                "Opponent " + playerName + " played: "
                                        + (row + 1) + "," + (column + 1)
                        );

                        Move move = new TicTacToeMove(row, column);

                        // Apply opponent's move to local engine
                        if (engine.makeMove(move)) {

                            System.out.println("Updated board:");
                            engine.getBoard().printBoard();

                        } else {
                            System.out.println(
                                    "Could not apply opponent's move: "
                                            + serverMove
                            );
                        }
                    }

                } catch (Exception e) {
                    System.out.println(
                            "Could not process server move: " + message
                    );
                    e.printStackTrace();
                }
            }

            // Our turn
            else if (message.startsWith("SVR GAME YOURTURN")) {

                engine.getBoard().printBoard();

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

                    // Convert coordinates to server move (0-8)
                    int serverMove = (row - 1) * 3 + (column - 1);

                    // Create local Move object
                    Move move = new TicTacToeMove(row - 1, column - 1);

                    // Apply move to local engine
                    if (!engine.makeMove(move)) {
                        System.out.println("Invalid move. Try again.");
                        continue;
                    }

                    // Display updated board
                    engine.getBoard().printBoard();

                    // Send move to server
                    System.out.println("Sending move: " + serverMove);
                    gameServer.move(serverMove);

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Invalid input. Use row,column (for example 1,2)."
                    );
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
