package TicyTacyToe.Games.Reversi.AI;

import TicyTacyToe.Engine.AIStrategy;
import TicyTacyToe.Games.Reversi.ReversiBoard;
import TicyTacyToe.Games.Reversi.ReversiMove;
import java.util.List;
import java.util.Random;

public class ReversiRandomStrategy implements AIStrategy<ReversiBoard> {
    
    private final Random random = new Random();
    private final String player;

    public ReversiRandomStrategy(String player) {
        this.player = player;
    }

    @Override
    public ReversiMove determineMove(ReversiBoard board) {
        List<ReversiMove> validMoves = board.getValidMoves(player);

        if (validMoves.isEmpty()) {
            return null;
        }

        return validMoves.get(random.nextInt(validMoves.size()));
    }

}
