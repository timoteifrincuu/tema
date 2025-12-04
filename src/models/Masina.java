package models;

public class Masina extends Vehicle {

    public Masina(String id, int location) {
        super(id, location);
    }
    @Override
    public boolean canPerformTrip(int tripDistance) {
        return true;
    }
    @Override
    public String getInfoMessage(int tripDistance) {
        return "Masina pregatita!";
    }
}