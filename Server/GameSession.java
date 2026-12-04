package TicyTacyToe.Server;

import TicyTacyToe.Engine.Game;
import TicyTacyToe.Engine.Move;

public class GameSession {

    private final Game game;
    private final String username;
    private String opponent;
    private String gameType;
    private boolean yourTurn;
    private boolean active;

    public GameSession(Game game, String username, String opponent, String gameType) {
        this.game = game;
        this.username = username;
        this.opponent = opponent;
        this.gameType = gameType;
        this.yourTurn = false;
        this.active = true;
    }

    public Game getGame() {
        return game;
    }

    public String getUsername() {
        return username;
    }

    public String getOpponent() {
        return opponent;
    }

    public String getGameType() {
        return gameType;
    }

    public boolean isYourTurn() {
        return yourTurn;
    }

    public boolean isActive() {
        return active;
    }

    public void setYourTurn(boolean yourTurn) {
        this.yourTurn = yourTurn;
    }

    public void applyMove(Move move) {
        game.makeMove(move);
    }

    public void endSession() {
        active = false;
        yourTurn = false;
    }
}
