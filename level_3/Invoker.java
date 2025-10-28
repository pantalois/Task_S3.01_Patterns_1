package level_3;

import level_3.model.interfaces.Command;

import java.util.ArrayList;
import java.util.List;

public class Invoker {

    private final List<Command> commands = new ArrayList<>();

    public void takeOrders(Command command) {
        if (command == null) {
            throw new IllegalArgumentException("El comando no puede ser null");
        }
        commands.add(command);
    }

    public void executeOrders() {
        for (Command c : commands) {
            c.execute();
        }
        commands.clear();
    }
}