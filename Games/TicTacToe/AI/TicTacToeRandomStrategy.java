package TicyTacyToe.Games.TicTacToe.AI;

import TicyTacyToe.Engine.AIStrategy;
import TicyTacyToe.Games.TicTacToe.TicTacToeBoard;
import TicyTacyToe.Games.TicTacToe.TicTacToeMove;

public class TicTacToeRandomStrategy implements AIStrategy<TicTacToeBoard> {
   
    @Override
    public TicTacToeMove determineMove(TicTacToeBoard board) {
        int[] move = aiChoice(board);
        
        return new TicTacToeMove(move[0], move[1]);
    }

    public static int[] aiChoice(TicTacToeBoard board) {
        int row;
        int column;

        do { 
            row = (int) (Math.random() * 3);
            column = (int) (Math.random() * 3);
        } while (!board.checkMove(row, column));

        return new int[]{row, column};
        
    }
}
