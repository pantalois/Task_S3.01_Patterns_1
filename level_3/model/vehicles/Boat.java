package level_3.model.vehicles;

import level_3.model.interfaces.Vehicle;

public class Boat implements Vehicle {

    @Override
    public void start() {
        System.out.println("Boat starting");
    }

    @Override
    public void brake() {
        System.out.println("Boat braking");

    }

    @Override
    public void accelerate() {
        System.out.println("Boat accelerating");
    }
}
