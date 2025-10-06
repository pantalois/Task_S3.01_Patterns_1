package level_3.model.commands;

import level_3.model.interfaces.Command;
import level_3.model.interfaces.Vehicle;

public class Accelerate implements Command {

    private Vehicle vehicle;

    public Accelerate(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public void execute() {
        this.vehicle.accelerate();
    }

}
