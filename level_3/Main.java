package level_3;

import level_3.model.Parking;
import level_3.model.interfaces.Vehicle;
import level_3.model.vehicles.Car;
import level_3.model.vehicles.Bicycle;
import level_3.model.vehicles.Boat;
import level_3.model.vehicles.Plane;

public class Main {

    public static void main(String[] args) {

        Invoker invoker = new Invoker();
        Parking parking = new Parking(invoker);

        Vehicle[] vehicles = {
                new Car(),
                new Bicycle(),
                new Boat(),
                new Plane()
        };

        parking.programarFlota(vehicles);

        invoker.executeOrders();
    }
}