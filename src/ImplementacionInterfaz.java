import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ImplementacionInterfaz extends UnicastRemoteObject implements Interfaz{
    // Constructor
    public ImplementacionInterfaz() throws RemoteException {
        super();
    }

    //  Calculadora
    public float sumar(float a, float b){
        return a + b;
    }
    public float restar(float a, float b) {
        return a - b;
    }
    public float multiplicar(float a, float b) {
        return a * b;
    }
    public float dividir(float a, float b) throws RemoteException {
        if (b == 0) throw new RemoteException("Error no se puede dividir entre 0.");
        return a / b;
    }

    //  Conversión de temperatura
    public float celsiusAFahrenheit(float celsius) {
        return (celsius * 9 / 5) + 32;
    }
    public float fahrenheitACelsius(float fahrenheit)  {
        return (fahrenheit - 32) * 5 / 9;
    }
}
