package TicyTacyToe.Application;

import java.util.Scanner;

public class StartUp {
    public static InterfaceType UIChoose() {
        Scanner userinput = new Scanner(System.in);
        int userChoise = -1;

        while (true) {
            System.out.println("Which user interface do you want to use?");
            System.out.println("1. GUI");
            System.out.println("2. CLI");

            userChoise = userinput.nextInt();

            if (userChoise == 1) {
                return InterfaceType.GUI;
            } else if (userChoise == 2) {
                return InterfaceType.CLI;
            } else {
                System.out.println("Invalid input, try again");
            }
        }

    }


}
