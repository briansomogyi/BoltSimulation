package org.example;

import java.util.List;

class Client extends User {
    public Client(String name, int location, RideSharingMediator mediator) {
        super(name, location, mediator);
    }

    public void askForRide(int destination) {
        System.out.println("\n[Client] " + this.name + " is at " + this.location + " and wants to go to " + destination + " (Distance: " + Math.abs(destination - location) + "km).");

        List<Driver> options = mediator.requestRide(this, destination);

        if (!options.isEmpty()) {
            Driver chosenDriver = options.get(0);
            System.out.println("[Client] " + this.name + " chose " + chosenDriver.getVehicleDetails());

            mediator.confirmRide(this, chosenDriver);
        } else {
            System.out.println("[Client] No valid vehicles found for " + this.name);
        }
    }
}
