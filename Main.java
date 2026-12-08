package TicyTacyToe;

import TicyTacyToe.Application.InterfaceType;
import TicyTacyToe.Application.MainMenu;
import TicyTacyToe.Application.StartUp;
import TicyTacyToe.CLI.MainMenuCLI;
import TicyTacyToe.GUI.MainMenuGUI;

public class Main {

    public static void main(String[] args) {

        InterfaceType interfaceType = StartUp.UIChoose();

        if (interfaceType == InterfaceType.GUI) {
            System.out.println("Starting GUI...");
            new MainMenuGUI();

        } else if (interfaceType == InterfaceType.CLI) {
            System.out.println("Starting CLI...");
            MainMenu menu = new MainMenu(new MainMenuCLI());
            menu.start();


        }
    }
}
