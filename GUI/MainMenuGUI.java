
package TicyTacyToe.GUI;

import javax.swing.*;
import java.awt.*;

public class MainMenuGUI extends JFrame {

    public MainMenuGUI() {

        setTitle("TicyTacyToe");
        setSize(400, 300);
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

        JButton start = new JButton("Start Game");

        panel.add(new JLabel("Game mode:"));
        panel.add(mode);

        panel.add(new JLabel("Game:"));
        panel.add(game);

        panel.add(new JLabel("Player / Opponent:"));
        panel.add(player);

        panel.add(new JLabel());
        panel.add(start);

        add(panel);

        start.addActionListener(e -> {

            String selectedMode = (String) mode.getSelectedItem();
            String selectedGame = (String) game.getSelectedItem();
            String selectedPlayer = (String) player.getSelectedItem();

            System.out.println("Mode: " + selectedMode);
            System.out.println("Game: " + selectedGame);
            System.out.println("Player: " + selectedPlayer);

            dispose();
        });

        setVisible(true);
    }
}
