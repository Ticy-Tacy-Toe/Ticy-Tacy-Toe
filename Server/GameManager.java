package TicyTacyToe.Server;

import TicyTacyToe.Engine.Game;
import TicyTacyToe.Engine.Move;

public class GameManager {

    private GameServer gameServer;
    private GameSession gameSession;
    private String username;

    public GameManager(String username) {
        this.username = username;
        gameServer = new GameServer(username);
    }

    public void connect() {
        gameServer.connect();
        gameServer.login();
    }

    public void startGame(Game game, String opponent, String gameType) {
        gameSession = new GameSession(
                game,
                username,
                opponent,
                gameType
        );
    }

    public void makeMove(int move) {
        if (gameSession != null && gameSession.isYourTurn()) {
            gameServer.move(move);
            gameSession.setYourTurn(false);
        }
    }

    public void handleServerMessage(String message) {

        if (message == null || message.isEmpty()) {
            return;
        }

        if (message.startsWith("SVR GAME MATCH")) {
            handleMatch(message);

        } else if (message.startsWith("SVR GAME YOURTURN")) {
            handleYourTurn(message);

        } else if (message.startsWith("SVR GAME MOVE")) {
            handleMove(message);

        } else if (message.startsWith("SVR GAME WIN")) {
            handleGameResult("WIN");

        } else if (message.startsWith("SVR GAME LOSS")) {
            handleGameResult("LOSS");

        } else if (message.startsWith("SVR GAME DRAW")) {
            handleGameResult("DRAW");
        }
    }

    private void handleMatch(String message) {

        String opponent = getValue(message, "OPPONENT");
        String gameType = getValue(message, "GAMETYPE");

        System.out.println("Match started.");
        System.out.println("Opponent: " + opponent);
        System.out.println("Game: " + gameType);

        // The Game object can be created by your GameFactory.
        //
        // Example:
        //
        // Game game = GameFactory.createGame(gameType);
        // startGame(game, opponent, gameType);
    }

    private void handleYourTurn(String message) {

        if (gameSession != null) {
            gameSession.setYourTurn(true);
        }

        String turnMessage = getValue(message, "TURNMESSAGE");

        if (turnMessage != null) {
            System.out.println(turnMessage);
        }
    }

    private void handleMove(String message) {

        String player = getValue(message, "PLAYER");
        String move = getValue(message, "MOVE");
        String choose = getValue(message,"CHOOSE" );
        String details = getValue(message, "DETAILS");

        System.out.println(player + " made move " + move);

        if (details != null) {
            System.out.println(details);
        }
        if (move != null) {
            // We received a MOVE
        } else if (choose != null) {
            // We received a CHOOSE
        }

        /*
         * The server sends the move as an integer.
         *
         * TicTacToe: 0 - 8
         * Reversi:   0 - 63
         *
         * The move can later be converted into the correct
         * Move object for the current game.
         */
    }

    private void handleGameResult(String result) {

        System.out.println("Game result: " + result);

        if (gameSession != null) {
            gameSession.endSession();
        }
    }

    private String getValue(String message, String key) {

        String search = key + ": \"";
        int start = message.indexOf(search);

        if (start == -1) {
            return null;
        }

        start += search.length();

        int end = message.indexOf("\"", start);

        if (end == -1) {
            return null;
        }

        return message.substring(start, end);
    }

    public GameSession getGameSession() {
        return gameSession;
    }

    public GameServer getGameServer() {
        return gameServer;
    }

    public void endGame() {

        if (gameSession != null) {
            gameSession.endSession();
            gameSession = null;
        }
    }

    public void disconnect() {
        gameServer.disconnect();
    }
}
