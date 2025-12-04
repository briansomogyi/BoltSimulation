package org.example;

abstract class Driver extends User {
    protected boolean isBusy = false;

    public Driver(String name, int location, RideSharingMediator mediator) {
        super(name, location, mediator);
    }

    public boolean isBusy() {
        return isBusy;
    }

    public void setBusy(boolean busy) {
        isBusy = busy;
    }

    public abstract boolean canAcceptTrip(int tripDistance);

    public abstract String getVehicleDetails();
}
