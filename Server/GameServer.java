package TicyTacyToe.Server;

public class GameServer {

    private ClientConnectie connection;
    private String username;

    public GameServer(String username) {
        this.username = username;
        this.connection = new ClientConnectie();
    }

    public void connect() {
        connection.connect();
    }

    public void login() {
        connection.sendMessage("login " + username);
    }

    public void getGameList() {
        connection.sendMessage("get gamelist");
    }

    public void getPlayerList() {
        connection.sendMessage("get playerlist");
    }

    public void subscribe(String gameType) {
        connection.sendMessage("subscribe " + gameType);
    }

    public void move(int move) {
        connection.sendMessage("choose " + move);
    }

    public void forfeit() {
        connection.sendMessage("forfeit");
    }

    public void challenge(String player, String gameType) {
        connection.sendMessage("challenge \"" + player + "\" \"" + gameType + "\"");
    }

    public void acceptChallenge(String challengeNumber) {
        connection.sendMessage("challenge accept " + challengeNumber);
    }

    public void sendMessage(String message) {
        connection.sendMessage("message " + message);
    }

    public String receiveMessage() {
        return connection.receiveMessage();
    }

    public void disconnect() {
        connection.disconnect();
    }
}