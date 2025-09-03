// NombreEdad.java - Programa básico que pide nombre y edad y los muestra por pantalla.
// Requiere JDK 8+. Compilación: javac NombreEdad.java ; Ejecución: java NombreEdad

import java.util.Scanner; // Importamos la clase Scanner para leer desde teclado.

public class NombreEdad { // Declaramos la clase pública NombreEdad; debe coincidir con el nombre del archivo.
    public static void main(String[] args) { // Punto de entrada del programa.
        Scanner sc = new Scanner(System.in); // Instanciamos Scanner para leer desde System.in (teclado).

        System.out.print("Ingrese su nombre: "); // Pedimos el nombre al usuario.
        String nombre = sc.nextLine(); // Leemos la línea completa como String y la guardamos en 'nombre'.

        System.out.print("Ingrese su edad: "); // Pedimos la edad.
        int edad = sc.nextInt(); // Leemos un entero y lo guardamos en 'edad'.

        // Mostramos los datos ingresados en la pantalla con el formato requerido.
        System.out.println("Nombre ingresado: " + nombre); // Concatenamos y mostramos el nombre.
        System.out.println("Edad ingresada: " + edad); // Concatenamos y mostramos la edad.

        sc.close(); // Cerramos el Scanner para liberar el recurso.
    } // Fin de main.
} // Fin de clase.
