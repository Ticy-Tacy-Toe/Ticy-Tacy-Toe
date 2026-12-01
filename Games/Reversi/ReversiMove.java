package TicyTacyToe.Games.Reversi;

import TicyTacyToe.Engine.Move;

public class ReversiMove implements Move {

    private final int row;
    private final int column;

    public ReversiMove(int row, int column) {
        this.row = row;
        this.column = column;
    }

    @Override
    public int getRow() {
        return row;
    }

    @Override
    public int getColumn() {
        return column;
    }
}
