
package TicyTacyToe.GUI;

import javax.swing.*;
import java.awt.*;

public class MainMenuGUI extends JFrame {

    public MainMenuGUI() {

        setTitle("TicyTacyToe");
        setSize(400, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        JComboBox<String> mode = new JComboBox<>(
                new String[]{"Online", "Offline"}
        );

        JComboBox<String> game = new JComboBox<>(
                new String[]{"TicTacToe", "Reversi"}
        );

        JComboBox<String> player = new JComboBox<>(
                new String[]{"Human", "Random AI", "Minimax AI"}
        );

        JComboBox<String> tournament = new JComboBox<>(
                new String[]{"No", "Yes"}
        );

        // Tournament information label
        JLabel tournamentInfo = new JLabel(
                "Only available in online games"
        );

        tournamentInfo.setFont(new Font("Arial", Font.PLAIN, 10));
        tournamentInfo.setForeground(Color.GRAY);

        JButton start = new JButton("Start Game");

        panel.add(new JLabel("Game mode:"));
        panel.add(mode);

        panel.add(new JLabel("Game:"));
        panel.add(game);

        panel.add(new JLabel("Player / Opponent:"));
        panel.add(player);

        panel.add(new JLabel("Tournament mode:"));

        // Tournament dropdown and information label
        JPanel tournamentPanel = new JPanel();
        tournamentPanel.setLayout(new BoxLayout(
                tournamentPanel, BoxLayout.Y_AXIS
        ));

        tournamentPanel.add(tournament);
        tournamentPanel.add(tournamentInfo);

        panel.add(tournamentPanel);

        panel.add(new JLabel());
        panel.add(start);

        add(panel);

        // Initially disable tournament mode if offline
        tournament.setEnabled(false);

        // Listen for changes to the game mode
        mode.addActionListener(e -> {

            boolean isOnline =
                    mode.getSelectedItem().equals("Online");

            tournament.setEnabled(isOnline);

            // Reset tournament selection when switching offline
            if (!isOnline) {
                tournament.setSelectedIndex(0);
            }
        });

        start.addActionListener(e -> {

            String selectedMode = (String) mode.getSelectedItem();
            String selectedGame = (String) game.getSelectedItem();
            String selectedPlayer = (String) player.getSelectedItem();
            String selectedTournament =
                    (String) tournament.getSelectedItem();

            System.out.println("Mode: " + selectedMode);
            System.out.println("Game: " + selectedGame);
            System.out.println("Player: " + selectedPlayer);
            System.out.println("Tournament: " + selectedTournament);

            dispose();
        });

        setVisible(true);
    }
}
