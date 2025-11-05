import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Interfaz extends Remote {
    // Metodos al cliente pueda invocar de forma remota


    //  Calculadora
    float sumar(float a, float b) throws RemoteException;
    float restar(float a, float b) throws RemoteException;
    float multiplicar(float a, float b) throws RemoteException;
    float dividir(float a, float b) throws RemoteException;

    //  Conversión de temperatura
    float celsiusAFahrenheit(float celsius) throws RemoteException;
    float fahrenheitACelsius(float fahrenheit) throws RemoteException;
}

