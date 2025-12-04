package org.example;

import java.util.ArrayList;
import java.util.List;

class BoltServer implements RideSharingMediator {
    private final List<Driver> drivers = new ArrayList<>();
    private final List<Client> clients = new ArrayList<>();

    @Override
    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    @Override
    public void registerClient(Client client) {
        clients.add(client);
    }

    @Override
    public List<Driver> requestRide(Client client, int destination) {
        int startLocation = client.getLocation();
        int tripDistance = Math.abs(destination - startLocation);

        List<Driver> validOptions = new ArrayList<>();

        System.out.println("[Server] Filtering vehicles for trip of " + tripDistance + "km...");

        for (Driver d : drivers) {
            // 1. Basic Availability Check
            if (d.isBusy()) continue;

            // 2. Specific Vehicle Logic (Polymorphism)
            // Cars return true always, Scooters check the 50% rule
            if (d.canAcceptTrip(tripDistance)) {

                // Special print for Scooter warning logic mentioned in requirements
                if (d instanceof Scooter s) {
                    if (s.getRange() < tripDistance) {
                        System.out.println("   -> Found Scooter " + s.name + " but it only covers " + s.getRange() + "km (Partial trip allowed).");
                    }
                }
                validOptions.add(d);
            }
        }

        validOptions.sort((d1, d2) -> {
            int dist1 = Math.abs(d1.getLocation() - startLocation);
            int dist2 = Math.abs(d2.getLocation() - startLocation);
            return Integer.compare(dist1, dist2);
        });

        // 4. Return top 3
        int resultCount = Math.min(3, validOptions.size());
        List<Driver> finalResult = validOptions.subList(0, resultCount);

        System.out.println("[Server] Sending " + resultCount + " options to client.");
        for (Driver d : finalResult) {
            int distToClient = Math.abs(d.getLocation() - startLocation);
            System.out.println("   Option: " + d.getVehicleDetails() + " is " + distToClient + "km away.");
        }

        return finalResult;
    }

    @Override
    public void confirmRide(Client client, Driver driver) {
        System.out.println("[Server] Transaction Processed: " + client.getName() + " is riding with " + driver.getName());
        driver.setBusy(true);
    }
}
