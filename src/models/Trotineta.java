package models;

public class Trotineta extends Vehicle {
    private int batteryRangeKm;

    public Trotineta(String id, int location, int batteryRangeKm) {
        super(id, location);
        this.batteryRangeKm = batteryRangeKm;
    }
    @Override
    public boolean canPerformTrip(int tripDistance) {
        return batteryRangeKm >= (tripDistance * 0.5);
    }
    @Override
    public String getInfoMessage(int tripDistance) {
        if (batteryRangeKm < tripDistance) {
            return "Distanta " + batteryRangeKm + "km.";
        }
        return "Baterie (" + batteryRangeKm + "km).";
    }
    @Override
    public String toString() {
        return super.toString() + " [Baterie: " + batteryRangeKm + "km]";
    }
}