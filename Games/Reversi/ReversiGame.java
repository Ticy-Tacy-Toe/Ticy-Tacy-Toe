package TicyTacyToe.Games.Reversi;

import TicyTacyToe.Engine.Board;
import TicyTacyToe.Engine.Game;
import TicyTacyToe.Engine.GameState;
import TicyTacyToe.Engine.Move;
import TicyTacyToe.Engine.Players.Player;

public class ReversiGame implements Game {

    private final ReversiBoard board;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;

    private GameState state;

    public ReversiGame(Player player1, Player player2) {
        this.board = new ReversiBoard();
        this.player1 = player1;
        this.player2 = player2;
        this.state = GameState.PLAYING;
        this.currentPlayer = player1;

    }
        
    
    @Override
    public boolean makeMove(Move move) {
        if (state != GameState.PLAYING) {
            return false;
        }

        String color = getColor(currentPlayer);
        if (!board.checkMove(move.getRow(), move.getColumn(), color.charAt(0))) {
            return false;
        }

        board.doMove(move, color.charAt(0));
        updateTurn();
        return true;
    }

    private void updateTurn() {
        Player opponent = getOpponent();

        if (board.hasValidMove(getColor(opponent))) {
            currentPlayer = opponent;
        } else if (!board.hasValidMove(getColor(currentPlayer))) {
            endGame();
        }
    }

    private void endGame() {
        int blackStones = board.countStones(getColor(player1));
        int whiteStones = board.countStones(getColor(player2));

        if (blackStones > whiteStones) {
            state = GameState.PLAYER1_WON;
            player1.addPoint();
        } else if (whiteStones > blackStones) {
            state = GameState.PLAYER2_WON;
            player2.addPoint();
        } else {
            state = GameState.DRAW;
        }
    }

    private String getColor(Player player) {
        if (player == player1) {
            return ReversiBoard.BLACK;
        }
        return ReversiBoard.WHITE;
    }

    private Player getOpponent() {
        if (currentPlayer == player1) {
            return player2;
        }
        return player1;
    }

    @Override
    public boolean isGameOver() {
        return state != GameState.PLAYING;
    }

    @Override
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    @Override
    public Board getBoard() {
        return board;
    }

    @Override
    public GameState getState() {
        return state;
    }
}