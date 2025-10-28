package level_3.model;

import level_3.Invoker;
import level_3.model.interfaces.Vehicle;
import level_3.model.commands.Start;
import level_3.model.commands.Accelerate;
import level_3.model.commands.Brake;

public class Parking {

    private final Invoker invoker;

    public Parking(Invoker invoker) {
        if (invoker == null) {
            throw new IllegalArgumentException("Invoker no puede ser null");
        }
        this.invoker = invoker;
    }

    public void programarAcciones(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle no puede ser null");
        }

        invoker.takeOrders(new Start(vehicle));
        invoker.takeOrders(new Accelerate(vehicle));
        invoker.takeOrders(new Brake(vehicle));
    }

    // Lo mismo, pero para toda la flota
    public void programarFlota(Vehicle[] vehicles) {
        if (vehicles == null) {
            throw new IllegalArgumentException("La lista de vehículos no puede ser null");
        }

        for (Vehicle v : vehicles) {
            programarAcciones(v);
        }
    }
}
