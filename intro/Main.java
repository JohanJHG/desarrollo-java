import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        /* System.out.print("Hola Mundo");
        System.out.println("Programacion en Java");
        System.out.print("Java Programming"); */

        // Manejo de variables
        // int numero = 10;
        // String texto = "Hola Mundo";
        // char caracter = 'A';
        // boolean esVerdadero = true;
        // System.out.println("Numero: " + numero);
        // System.out.println("Texto: " + texto);
        // System.out.println("Caracter: " + caracter);
        // System.out.println("Es Verdadero: " + esVerdadero);

        // // Como concatenar un texto con la variable edad
        // int edad = 25;
        // // Dos formas de concatenar
        // String mensaje1 = "Mi edad es: " + edad;
        // String mensaje2 = String.format("Mi edad es: %d", edad);

        // System.out.println(mensaje1);
        // System.out.println(mensaje2);
        

        // Uso de scanner para capturar datos desde la consola

        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Ingrese su nombre:\n");
        String nombre = sc.nextLine();
        System.out.println("Nombre: " + nombre);

        // Capturar un numero entero
        System.out.print("Ingrese su edad:\n");
        int edad = sc.nextInt();
        System.out.println("Edad: " + edad);

        // Capturar un numero decimal
        System.out.print("Ingrese su altura:\n");
        double altura = sc.nextDouble();    
        System.out.println("Altura: " + altura);
        
        // Capturar un caracter
        System.out.print("Ingrese su inicial:\n");
        char inicial = sc.next().charAt(0);
        System.out.println("Inicial: " + inicial);
        sc.nextLine(); // Consumir el salto de línea pendiente
        sc.close();

    }
}
