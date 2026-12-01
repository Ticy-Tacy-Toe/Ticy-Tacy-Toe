package TicyTacyToe.Engine;

public interface AIStrategy<B extends Board> {
    Move determineMove(B board);
}