package TicyTacyToe;

import TicyTacyToe.Application.InterfaceType;
import TicyTacyToe.Application.StartUp;
import TicyTacyToe.CLI.TicTacToeCLI;
import TicyTacyToe.GUI.MainMenu;

public class Main {

    public static void main(String[] args) {

        InterfaceType interfaceType = StartUp.UIChoose();

        if (interfaceType == InterfaceType.GUI) {
            System.out.println("Starting GUI...");
            MainMenu.run();

        } else if (interfaceType == InterfaceType.CLI) {
            System.out.println("Starting CLI...");
            TicTacToeCLI cli = new TicTacToeCLI();
            cli.start();
        }
    }
}