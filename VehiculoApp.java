// VehiculoApp.java - Programa que solicita datos de un vehículo y los muestra.
// Requisitos: Marca, Modelo, Cilindrada, Tipo de Combustible, Capacidad en pasajeros.
// Compilación: javac VehiculoApp.java ; Ejecución: java VehiculoApp

import java.util.Scanner; // Para leer datos desde el teclado.

public class VehiculoApp { // Clase pública principal.
    public static void main(String[] args) { // Método main: punto de entrada.
        Scanner sc = new Scanner(System.in); // Crear lector de teclado.

        // Solicitar y leer la marca
        System.out.print("Ingrese la marca: ");
        String marca = sc.nextLine();

        // Solicitar y leer el modelo
        System.out.print("Ingrese el modelo: ");
        String modelo = sc.nextLine();

        // Solicitar y leer la cilindrada (entero)
        System.out.print("Ingrese la cilindrada (en cc): ");
        int cilindrada = sc.nextInt();
        sc.nextLine(); // Consumir salto de línea pendiente

        // Solicitar y leer el tipo de combustible
        System.out.print("Ingrese el tipo de combustible: ");
        String combustible = sc.nextLine();

        // Solicitar y leer la capacidad de pasajeros (entero)
        System.out.print("Ingrese la capacidad en pasajeros: ");
        int capacidad = sc.nextInt();

        // Mostrar los datos en el formato requerido
        System.out.println("La marca que ha ingresado es: " + marca);
        System.out.println("El modelo que ha ingresado es: " + modelo);
        System.out.println("La cilindrada que ha ingresado es: " + cilindrada);
        System.out.println("El tipo de combustible es: " + combustible);
        System.out.println("Tiene una capacidad de " + capacidad + " pasajeros.");

        sc.close(); // Cerrar el scanner
    }
}
