package rmiClient;

import rmiService.IConversion;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionClient {
    public static void main(String[] args) {
        try {
            // Chercher le RMI registry sur localhost et port 1099
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Chercher l'objet distant
            IConversion stub = (IConversion) registry.lookup("conversion");

            // Appeler la méthode distante
            double res = stub.convertirMontant(500);
            System.out.println("Résultat = " + res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
