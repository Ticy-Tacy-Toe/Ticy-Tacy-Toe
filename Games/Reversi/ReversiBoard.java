package TicyTacyToe.Games.Reversi;

import TicyTacyToe.Engine.Board;
import TicyTacyToe.Engine.Move;
import java.util.ArrayList;
import java.util.List;

public class ReversiBoard implements Board{

    private final String [][] board;
    public static final String BLACK = "B";
    public static final String WHITE = "W";    

    private static final int[][] DIRECTIONS = {
        {-1, -1}, {-1, 0}, {-1, 1},
        { 0, -1},          { 0, 1},
        { 1, -1}, { 1, 0}, { 1, 1}
    };


    public ReversiBoard() {
        board = new String[8][8];
        clearBoard();
    }

    @Override
    public void printBoard() {
        System.out.print("   ");
        for (int row = 0; row < board.length; row++) {
            System.out.print(" " + (row + 1) + " ");
        }
        System.out.println();
        for (int column = 0; column < board[0].length; column++) {
            System.out.print(" " + (column + 1) + " ");
            for (int row = 0; row < board.length; row++) {
                System.out.print("[" + board[row][column] + "]");
            }
            System.out.println();
        }
    }

    @Override
    public void clearBoard() {
        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                board[row][column] = " ";
            }
        }
        board[3][3] = WHITE;
        board[4][4] = WHITE;
        board[3][4] = BLACK;
        board[4][3] = BLACK;
    }

    @Override
    public String[][] getBoard() {
        return board;
    }

    @Override
    public boolean checkWin() {
        return checkFull() || (!hasValidMove(BLACK) && !hasValidMove(WHITE));
    }

    public boolean checkDraw() {
        return countStones(BLACK) == countStones(WHITE);
    }

    @Override
    public boolean checkFull() {
        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                if (board[row][column].equals(" ")){
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public boolean checkMove(int row, int column, char playerSymbol) {

        String player = String.valueOf(playerSymbol);

        if (!isOnBoard(row, column) || !board[row][column].equals(" ")) {
            return false;
        }
        for (int[] direction : DIRECTIONS) {
            int rowStep = direction[0];
            int columnStep = direction[1];
            if (countFlips(row, column, rowStep, columnStep, player) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void doMove(Move move, char playerSymbol) {
        int row = move.getRow();
        int column = move.getColumn();
        String player = String.valueOf(playerSymbol);
        
        if (!checkMove(row, column, player.charAt(0))) {
            return;
        }

        board[row][column] = player;

        for (int[] direction : DIRECTIONS) {
            int rowStep = direction[0];
            int columnStep = direction[1];
            int stonesToFlip = countFlips(row, column, rowStep, columnStep, player);

            for (int step = 1; step <= stonesToFlip; step++) {
                board[row + step * rowStep][column + step * columnStep] = player;
            }
        }
    }
    
    public boolean hasValidMove(String player) {
        return !getValidMoves(player).isEmpty();
    }

    public List<ReversiMove> getValidMoves(String player) {
        List<ReversiMove> moves = new ArrayList<>();

        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                if (checkMove(row, column, player.charAt(0))) {
                    moves.add(new ReversiMove(row, column));
                }
            }
        }
        return moves;
    }

    public int countStones(String player) {
        int count = 0;
        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                if (board[row][column].equals(player)) {
                    count++;
                }
            }
        }
        return count;
    }

    private int countFlips(int row, int column, int rowStep, int columnStep, String player) {
        String opponent = player.equals(BLACK) ? WHITE : BLACK;
        int opponentStones = 0;
        int currentRow = row + rowStep;
        int currentColumn = column + columnStep;

        while (isOnBoard(currentRow, currentColumn) && board[currentRow][currentColumn].equals(opponent)) {
            opponentStones++;
            currentRow = currentRow + rowStep;
            currentColumn = currentColumn + columnStep;
        }

        if (isOnBoard(currentRow, currentColumn) && board[currentRow][currentColumn].equals(player)) {
            return opponentStones;
        }
        return 0;
    }

    private boolean isOnBoard(int row, int column) {
        return row >= 0 && row < 8 && column >= 0 && column < 8;
    }
}
