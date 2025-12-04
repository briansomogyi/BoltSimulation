package org.example;

class VehicleFactory {
    public static Driver createVehicle(String type, String id, int location, int rangeIfScooter, RideSharingMediator mediator) {
        if (type.equalsIgnoreCase("car")) {
            return new Car(id, location, mediator);
        } else if (type.equalsIgnoreCase("scooter")) {
            return new Scooter(id, location, rangeIfScooter, mediator);
        }
        throw new IllegalArgumentException("Unknown vehicle type");
    }
}
