package level_1.model;

import java.util.ArrayList;
import java.util.List;


public class Undo {
    private static Undo instance;
    private List<String> commandsList;

    private Undo() {
        this.commandsList = new ArrayList<>();
    }


    public static Undo getInstance() {
        if (instance == null) {
            instance = new Undo();
        }
        return instance;
    }

    public void addCommand(String command) {
        commandsList.add(command);
    }

    public void removeCommand() {
        commandsList.removeLast();
    }

    public void listCommands() {
        for (int i = 0; i < commandsList.size(); i++) {
            System.out.println((i + 1) + " " + commandsList.get(i));
        }
    }

    public boolean hasCommands() {
        return !commandsList.isEmpty();
    }
}
