import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try {
            // Obtener el registro
            Registry registro = LocateRegistry.getRegistry("localhost", 1099);

            // Instanciar la interfaz
            Interfaz objRemoto = (Interfaz) registro.lookup("ClienteRemoto");

            Scanner sc = new Scanner(System.in);
            int opcion = -1;


            while (opcion != 0) {
                System.out.println("\n MENU DE OPERACIONES");
                System.out.println("1. Calculadora");
                System.out.println("2. Conversor de temperatura");
                System.out.println("0. Salir");
                System.out.print("Selecciona una opción: ");
                opcion = sc.nextInt();

                if (opcion == 1) {
                    System.out.println("\n CALCULADORA ");
                    System.out.println("1. Sumar");
                    System.out.println("2. Restar");
                    System.out.println("3. Multiplicar");
                    System.out.println("4. Dividir");
                    System.out.print("Elige una opcion: ");
                    int opCalc = sc.nextInt();

                    System.out.print("Ingresa un numero: ");
                    float a = sc.nextFloat();
                    System.out.print("Ingrese otro numero: ");
                    float b = sc.nextFloat();

                    if (opCalc == 1)
                        System.out.println("El resultado es: " + objRemoto.sumar(a, b));
                    else if (opCalc == 2)
                        System.out.println("El resultado es: " + objRemoto.restar(a, b));
                    else if (opCalc == 3)
                        System.out.println("El resultado es: " + objRemoto.multiplicar(a, b));
                    else if (opCalc == 4)
                        System.out.println("Resultado de la operacion: " + objRemoto.dividir(a, b));
                    else
                        System.out.println("Opcion no valida");

                } else if (opcion == 2) {
                    System.out.println("\n CONVERSOR DE TEMPERATURA ");
                    System.out.println("1. Celsius a Fahrenheit");
                    System.out.println("2. Fahrenheit a Celsius");
                    System.out.print("Elige una opcion: ");
                    int opTemp = sc.nextInt();

                    System.out.print("Temperatura: ");
                    float temp = sc.nextFloat();

                    if (opTemp == 1)
                        System.out.println("El resultado es:: " + objRemoto.celsiusAFahrenheit(temp));
                    else if (opTemp == 2)
                        System.out.println("El resultado es:: " + objRemoto.fahrenheitACelsius(temp));
                    else
                        System.out.println("Opción inválida");

                } else if (opcion == 0) {
                    System.out.println("Cerrando el servidor ...");
                } else {
                    System.out.println("Opción no valida");
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
