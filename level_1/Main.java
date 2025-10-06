package level_1;

import level_1.model.Undo;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Undo instance = Undo.getInstance();

        System.out.println("Enter 5 commands");
        for(int i = 0; i < 5 ; i++) {
            String commando = sc.nextLine();

            if (commando.isEmpty()) {
                System.out.println("Invalid command");
            }
            else {
                instance.addCommand(commando);
            }
        }

        if (instance.hasCommands()) {
            System.out.println("You are watching now the commands history");
            instance.listCommands();


            System.out.println("Now we removed the last command, as the Undo commands does");
            instance.removeCommand();


            System.out.println("Now you are watching the commands history without the last command ");
            instance.listCommands();
        }

        else {
            System.out.println("You did not enter any valid commands");
        }

        sc.close();

    }
}