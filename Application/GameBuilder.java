
package TicyTacyToe.Application;

import TicyTacyToe.Engine.Game;
import TicyTacyToe.Engine.AIStrategy;
import TicyTacyToe.Engine.Players.Player;
import TicyTacyToe.Engine.Players.HumanPlayer;
import TicyTacyToe.Engine.Players.AIPlayer;

import TicyTacyToe.Games.TicTacToe.TicTacToeGame;
import TicyTacyToe.Games.Reversi.ReversiGame;

public class GameBuilder {

    public enum GameType {
        TICTACTOE,
        REVERSI
    }

    public enum PlayerType {
        HUMAN,
        RANDOM_AI,
        MINIMAX_AI
    }

    public static Player createPlayer(
            PlayerType type,
            String name,
            int number,
            AIStrategy strategy) {

        return switch (type) {
            case HUMAN -> new HumanPlayer(name, number);
            case RANDOM_AI, MINIMAX_AI -> new AIPlayer(name, number, strategy);
            default -> throw new IllegalArgumentException("Unknown player type");
        };
    }

    public static Game createGame(
            GameType gameType,
            Player player1,
            Player player2) {

        return switch (gameType) {
            case TICTACTOE -> new TicTacToeGame(player1, player2);
            case REVERSI -> new ReversiGame(player1, player2);
            default -> throw new IllegalArgumentException("Unknown game type");
        };
    }
}
