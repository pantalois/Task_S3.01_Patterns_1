package level_3.model.vehicles;

import level_3.model.interfaces.Vehicle;

public class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car start");
    }

    @Override
    public void brake() {
        System.out.println("Car brake");

    }

    @Override
    public void accelerate() {
        System.out.println("Car accelerate");

    }
}
