package models;

import java.util.List;

import interfaces.RideMediator;

public class Client {
    private String name;
    private int location;
    private RideMediator app;

    public Client(String name, int location, RideMediator app) {
        this.name = name;
        this.location = location;
        this.app = app;
    }

    public void searchForRide(int tripDistance) {
        System.out.println("Clientul " + name + " (Locatia " + location + ") cauta cursa de " + tripDistance + "km.");

        List<Vehicle> options = app.requestRide(this, tripDistance);

        if (options.isEmpty()) {
            System.out.println("Indisponibil!");
        } else {
            System.out.println("Disponibil:");
            for (Vehicle v : options) {
                System.out.println(" - " + v + " | Distanta: " + v.getDistanceFrom(this.location) + "km");
                System.out.println("   Stare: " + v.getInfoMessage(tripDistance));
            }
        }
    }

    public int getLocation() {
        return location;
    }
}