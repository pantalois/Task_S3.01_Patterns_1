package level_3.model.vehicles;

import level_3.model.interfaces.Vehicle;

public class Plane implements Vehicle {

    @Override
    public void start() {
        System.out.println("Plane starting");

    }

    @Override
    public void brake() {
        System.out.println("Plane braking");

    }

    @Override
    public void accelerate() {
        System.out.println("Plane accelerating");
    }
}
