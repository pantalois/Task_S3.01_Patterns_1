package level_3;

import level_3.model.commands.Accelerate;
import level_3.model.commands.Brake;
import level_3.model.commands.Start;
import level_3.model.vehicles.Bicycle;
import level_3.model.vehicles.Boat;
import level_3.model.vehicles.Car;
import level_3.model.vehicles.Plane;

public class Main {
    public static void main(String[] args){
        Invoker invoker = new Invoker();

        Car car = new Car();
        Bicycle bicycle = new Bicycle();
        Boat boat = new Boat();
        Plane plane = new Plane();


        Start startCar = new Start(car);
        Brake breakCar = new Brake(car);
        Accelerate accelerate = new Accelerate(car);

        Start startBicycle = new Start(bicycle);
        Brake breakBicycle = new Brake(bicycle);
        Accelerate accelerateBicycle = new Accelerate(bicycle);

        Start startBoat = new Start(boat);
        Brake breakBoat = new Brake(boat);
        Accelerate accelerateBoat = new Accelerate(boat);

        Start startPlane = new Start(plane);
        Brake breakPlane = new Brake(plane);
        Accelerate acceleratePlane = new Accelerate(plane);


        invoker.takeOrders(startCar);
        invoker.takeOrders(breakCar);
        invoker.takeOrders(accelerate);

        invoker.takeOrders(startBicycle);
        invoker.takeOrders(breakBicycle);
        invoker.takeOrders(accelerateBicycle);

        invoker.takeOrders(startBoat);
        invoker.takeOrders(breakBoat);
        invoker.takeOrders(accelerateBoat);

        invoker.takeOrders(startPlane);
        invoker.takeOrders(breakPlane);
        invoker.takeOrders(acceleratePlane);

        invoker.executeCommands();
    }
}
