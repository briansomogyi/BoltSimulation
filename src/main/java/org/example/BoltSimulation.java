package org.example;

public class BoltSimulation {
    public static void main(String[] args) {
        RideSharingMediator boltApp = new BoltServer();

        Driver car1 = VehicleFactory.createVehicle("car", "C1", 10, 0, boltApp);
        Driver car2 = VehicleFactory.createVehicle("car", "C2", 50, 0, boltApp);
        Driver car3 = VehicleFactory.createVehicle("car", "C3", 95, 0, boltApp);
        Driver car4 = VehicleFactory.createVehicle("car", "C4_Busy", 42, 0, boltApp);
        car4.setBusy(true);

        Driver scoot1 = VehicleFactory.createVehicle("scooter", "S1", 25, 2, boltApp);
        Driver scoot2 = VehicleFactory.createVehicle("scooter", "S2", 65, 20, boltApp);

        boltApp.registerDriver(car1);
        boltApp.registerDriver(car2);
        boltApp.registerDriver(car3);
        boltApp.registerDriver(car4);
        boltApp.registerDriver(scoot1);
        boltApp.registerDriver(scoot2);

        Client client = new Client("StudentUser", 40, boltApp);
        boltApp.registerClient(client);

        System.out.println("--- SCENARIO 1: Short Trip (3km) ---");
        client.askForRide(43);

        System.out.println("\n-----------------------------------\n");

        car1.setBusy(false);
        car2.setBusy(false);
        car3.setBusy(false);
        scoot1.setBusy(false);

        System.out.println("--- SCENARIO 2: Long Trip (10km) ---");
        client.askForRide(50);
    }
}