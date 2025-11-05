import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Servidor {
    public static void main(String[] args) {
        // Implementamos la interfaz

        try {
            // Instaciar la implementacion a la interfaz
            Interfaz objRemoto = new ImplementacionInterfaz();

            // Creamos el registro RMI en un puerto especifico
            Registry registro = LocateRegistry.createRegistry(1099);

            // Vincular la implementacion de la interfaz con un nombre especifico
            registro.rebind("ClienteRemoto", objRemoto);

            System.out.println("Servidor conectado ...");
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }


    }
}
