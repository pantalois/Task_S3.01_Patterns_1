package level_3.model.commands;

import level_3.model.interfaces.Command;
import level_3.model.interfaces.Vehicle;

public class Start implements Command {

    private Vehicle vehicle;

    public Start(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public void execute() {
        this.vehicle.start();
    }
}
