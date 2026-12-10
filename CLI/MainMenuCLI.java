
package TicyTacyToe.CLI;

import java.util.Scanner;

import TicyTacyToe.Application.GameBuilder.GameType;
import TicyTacyToe.Application.GameBuilder.PlayerType;

public class MainMenuCLI {

    private final Scanner scanner = new Scanner(System.in);

    public boolean continuePlaying() {

        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Continue");
        System.out.println("2. Exit");

        return getChoice(1, 2) == 1;
    }

    public boolean isOnline() {

        System.out.println("\n===== GAME MODE =====");
        System.out.println("1. Online");
        System.out.println("2. Offline");

        return getChoice(1, 2) == 1;
    }

    public GameType selectGame() {

        System.out.println("\n===== SELECT GAME =====");
        System.out.println("1. TicTacToe");
        System.out.println("2. Reversi");

        int choice = getChoice(1, 2);

        return choice == 1 ? GameType.TICTACTOE : GameType.REVERSI;
    }

    public PlayerType selectPlayer(boolean online) {

        System.out.println("\n===== SELECT " +
                (online ? "YOUR PLAYER" : "YOUR OPPONENT") + " =====");

        System.out.println("1. Human");
        System.out.println("2. Random AI");
        System.out.println("3. Minimax AI");

        int choice = getChoice(1, 3);

        return switch (choice) {
            case 1 -> PlayerType.HUMAN;
            case 2 -> PlayerType.RANDOM_AI;
            case 3 -> PlayerType.MINIMAX_AI;
            default -> throw new IllegalStateException();
        };
    }

    public boolean selectTournamentMode() {

        System.out.println("\n===== TOURNAMENT MODE =====");
        System.out.println("1. Yes");
        System.out.println("2. No");

        return getChoice(1, 2) == 1;
    }



    private int getChoice(int min, int max) {

        while (true) {

            System.out.print("Choose an option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                if (choice >= min && choice <= max) {
                    return choice;
                }

            } catch (NumberFormatException ignored) {
                // Invalid input
            }

            System.out.println("Invalid choice. Try again.");
        }
    }
}
