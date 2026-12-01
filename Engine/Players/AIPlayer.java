package TicyTacyToe.Engine.Players;

import TicyTacyToe.Engine.AIStrategy;
import TicyTacyToe.Engine.Board;
import TicyTacyToe.Engine.Move;

public class AIPlayer extends Player {

   private final AIStrategy strategy;

   public AIPlayer(String name, int number, AIStrategy strategy) {
       super(name, number);
       this.strategy = strategy;
   }

   @Override
   public Move makeMove(Board board) {
       return strategy.determineMove(board);
   }
}