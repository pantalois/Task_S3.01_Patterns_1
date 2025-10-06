package level_3.model.vehicles;

import level_3.model.interfaces.Vehicle;

public class Bicycle implements Vehicle {

    @Override
    public void start() {
        System.out.println("Bicycle started");
    }

    @Override
    public void brake() {
        System.out.println("Bicycle braking");

    }

    @Override
    public void accelerate() {
        System.out.println("Bicycle accelerating");
    }
}
