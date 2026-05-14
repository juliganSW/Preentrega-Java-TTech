package util;

import java.util.InputMismatchException;
import java.util.Scanner;

//lectuda desde consola 
public class Consola {

   public static int capturarInt(Scanner scanner, String mensaje) {
      
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = scanner.nextInt();
                scanner.nextLine(); 
                return valor;
            } catch (InputMismatchException e) {
                System.out.println(" Debe ingresar un número entero. Intente nuevamente.");
                scanner.nextLine();
            }
        }
    }

    public static double capturarDouble(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = scanner.nextDouble();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Debe ingresar un número (puede ser nro decimal). Intente nuevamente.");
                scanner.nextLine(); 
            }
        }
    }

    public static String capturarCadena(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine(); 
    }

}
    

