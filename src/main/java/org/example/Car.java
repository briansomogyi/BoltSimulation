package org.example;

class Car extends Driver {
    public Car(String name, int location, RideSharingMediator mediator) {
        super(name, location, mediator);
    }

    @Override
    public boolean canAcceptTrip(int tripDistance) {
        return true;
    }

    @Override
    public String getVehicleDetails() {
        return "Car " + name + " (Loc: " + location + ")";
    }
}
