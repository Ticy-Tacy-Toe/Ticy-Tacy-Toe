package TicyTacyToe.CLI;

import TicyTacyToe.Engine.GameEngine;
import TicyTacyToe.Engine.GameState;
import TicyTacyToe.Engine.Players.AIPlayer;
import TicyTacyToe.Engine.Players.HumanPlayer;
import TicyTacyToe.Engine.Players.Player;
import TicyTacyToe.Games.Reversi.ReversiGame;
import TicyTacyToe.Games.Reversi.AI.ReversiRandomStrategy;
import TicyTacyToe.Games.TicTacToe.AI.TicTacToeRandomStrategy;
import TicyTacyToe.Games.Reversi.ReversiBoard;

public class ReversiCLI {

    public void start() {
        Player player1 = new HumanPlayer("Player 1", 1);
        // Player player2 = new HumanPlayer("Player 2", 2);
        Player player2 = new AIPlayer(
                "AI", 2, new ReversiRandomStrategy(ReversiBoard.WHITE));
        ReversiGame game = new ReversiGame(player1, player2);
        GameEngine engine = new GameEngine(game);

        while (!engine.isGameOver()) {

            engine.getBoard().printBoard();

            Player currentPlayer = game.getCurrentPlayer();

            System.out.println();
            ReversiBoard board = (ReversiBoard) game.getBoard();
            int blackStones = board.countStones(ReversiBoard.BLACK);
            int whiteStones = board.countStones(ReversiBoard.WHITE);
            System.out.println("Score: white " + whiteStones + ", Black "+ blackStones);
            System.out.println(currentPlayer.getName() + "'s turn");

            var move = currentPlayer.makeMove(engine.getBoard());
            engine.makeMove(move);
        }

        engine.getBoard().printBoard();

        System.out.println();

        GameState state = engine.getGameState();

        if (state == GameState.PLAYER1_WON) {
            System.out.println("Player 1 wins!");
        } else if (state == GameState.PLAYER2_WON) {
            System.out.println("Player 2 wins!");
        } else if (state == GameState.DRAW) {
            System.out.println("It's a draw!");
        }

    }

}
