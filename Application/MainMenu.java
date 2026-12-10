
package TicyTacyToe.Application;

import TicyTacyToe.CLI.MainMenuCLI;
import TicyTacyToe.Application.GameBuilder.GameType;
import TicyTacyToe.Application.GameBuilder.PlayerType;

public class MainMenu {

    private final MainMenuCLI cli;

    public MainMenu(MainMenuCLI cli) {
        this.cli = cli;
    }

    public void start() {

        while (cli.continuePlaying()) {

            boolean online = cli.isOnline();

            GameType gameType = cli.selectGame();

            PlayerType playerType = cli.selectPlayer(online);

            boolean tournamentMode = false;

            if (online) {
                tournamentMode = cli.selectTournamentMode();
            }

            // GameBuilder creates the required objects.
            // Start the corresponding application.
        }
    }
}
