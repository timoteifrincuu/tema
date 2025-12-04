import mediator.BoltSystem;
import models.Client;
import models.Masina;
import models.Trotineta;

public class Main {
    public static void main(String[] args) {
        BoltSystem boltApp = new BoltSystem();

        boltApp.registerVehicle(new Masina("VW", 10));
        boltApp.registerVehicle(new Trotineta("Trotineta1", 25, 10));
        boltApp.registerVehicle(new Masina("Mercedes", 25));
        boltApp.registerVehicle(new Trotineta("Trotineta2", 12, 2));
        boltApp.registerVehicle(new Masina("Subaru", 70));
        
        Client client = new Client("Timo", 20, boltApp);
        System.out.println("Porneste simularea!");
        client.searchForRide(5);
    }
}