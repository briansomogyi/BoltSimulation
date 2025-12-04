package org.example;

import java.util.List;

interface RideSharingMediator {
    void registerDriver(Driver driver);

    void registerClient(Client client);

    List<Driver> requestRide(Client client, int destinationLocation);

    void confirmRide(Client client, Driver driver);
}
