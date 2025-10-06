package level_3;

import level_3.model.interfaces.Command;

import java.util.ArrayList;
import java.util.List;

public class Invoker {

    private List<Command> commands = new ArrayList<Command>();

    public void takeOrders(Command command){
        commands.add(command);
    }

    public void executeCommands(){
        for(Command command : commands){
            command.execute();
        }
        commands.clear();
    }
}
