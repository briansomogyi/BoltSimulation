package org.example;

class Scooter extends Driver {
    private final int batteryRangeKm;

    public Scooter(String name, int location, int batteryRangeKm, RideSharingMediator mediator) {
        super(name, location, mediator);
        this.batteryRangeKm = batteryRangeKm;
    }

    @Override
    public boolean canAcceptTrip(int tripDistance) {
        double coverage = (double) batteryRangeKm / tripDistance;
        return coverage >= 0.5;
    }

    @Override
    public String getVehicleDetails() {
        return "Scooter " + name + " (Loc: " + location + ", Range: " + batteryRangeKm + "km)";
    }

    public int getRange() {
        return batteryRangeKm;
    }
}
