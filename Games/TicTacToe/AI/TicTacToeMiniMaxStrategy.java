package TicyTacyToe.Games.TicTacToe.AI;

import TicyTacyToe.Engine.AIStrategy;
import TicyTacyToe.Games.TicTacToe.TicTacToeBoard;
import TicyTacyToe.Games.TicTacToe.TicTacToeMove;
import java.util.ArrayList;
import java.util.List;

public class TicTacToeMiniMaxStrategy implements AIStrategy<TicTacToeBoard> {

    private final char mySymbol;
    private final char opponentSymbol;
    
    public TicTacToeMiniMaxStrategy(char mySymbol, char opponentSymbol) {
        this.mySymbol = mySymbol;
        this.opponentSymbol = opponentSymbol;
    }
    
    @Override 
    public TicTacToeMove determineMove(TicTacToeBoard board) {
        int[] move = bestMove(board, mySymbol, opponentSymbol);

        return new TicTacToeMove(move[0], move[1]);
    }

    private int[] bestMove(TicTacToeBoard board, char mySymbol, char opponentSymbol) {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = {-1, -1};

        String[][] grid = board.getBoard();

        for (int[] cell : emptyCells(board)) {
            grid[cell[0]][cell[1]] = String.valueOf(mySymbol);

            int score = miniMax(board, 0, false, mySymbol, opponentSymbol);

            grid[cell[0]][cell[1]] = " ";

            if (score > bestScore) {
                bestScore = score;
                bestMove = cell;
            }
        }
        return bestMove;
    }

    private int miniMax(TicTacToeBoard board, int depth, boolean maximizing, char mySymbol, char opponentSymbol) {
        char winner = getWinner(board);

        if (winner == mySymbol) {
            return 10 - depth;
        }

        if (winner == opponentSymbol) {
            return depth - 10;
        }

        if (board.checkFull()) {
            return 0;
        }

        if (maximizing) {
            int bestScore = Integer.MIN_VALUE;

            for (int[] cell : emptyCells(board)) {
                board.getBoard()[cell[0]][cell[1]] = String.valueOf(mySymbol);

                int score = miniMax(board, depth + 1, false, mySymbol, opponentSymbol);

                board.getBoard()[cell[0]][cell[1]] = " ";

                bestScore = Math.max(bestScore, score);
            }
            return bestScore;
        }

        int bestScore = Integer.MAX_VALUE;

        for (int[] cell : emptyCells(board)) {

            board.getBoard()[cell[0]][cell[1]] =
                    String.valueOf(opponentSymbol);

            int score = miniMax(board, depth + 1, true, mySymbol, opponentSymbol);

            board.getBoard()[cell[0]][cell[1]] = " ";

            bestScore = Math.min(bestScore, score);
        }
        return bestScore;
    }
    private List<int[]> emptyCells(TicTacToeBoard board) {

        List<int[]> cells = new ArrayList<>();

        String[][] grid = board.getBoard();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                if (grid[row][col].equals(" ")) {
                    cells.add(new int[]{row, col});
                }
            }
        }

        return cells;
    }

    private char getWinner(TicTacToeBoard board) {

        String[][] grid = board.getBoard();

        for (int i = 0; i < 3; i++) {

            char rowWinner = lineWinner(
                    grid[i][0],
                    grid[i][1],
                    grid[i][2]
            );

            if (rowWinner != ' ') {
                return rowWinner;
            }

            char colWinner = lineWinner(
                    grid[0][i],
                    grid[1][i],
                    grid[2][i]
            );

            if (colWinner != ' ') {
                return colWinner;
            }
        }

        char diagonalWinner = lineWinner(
                grid[0][0],
                grid[1][1],
                grid[2][2]
        );

        if (diagonalWinner != ' ') {
            return diagonalWinner;
        }

        return lineWinner(
                grid[0][2],
                grid[1][1],
                grid[2][0]
        );
    }

    private char lineWinner(
            String a,
            String b,
            String c) {

        if (!a.equals(" ")
                && a.equals(b)
                && b.equals(c)) {

            return a.charAt(0);
        }

        return ' ';
    }
}
