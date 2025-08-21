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
        // System.out.print("Ingrese su nombre:\n");
        // String nombre = sc.nextLine();
       
        // System.out.println("Nombre: " + nombre);

        // Capturar un numero entero
        System.out.print("Ingrese su edad:\n");
        int edad = sc.nextInt();
        System.out.println("Edad: " + edad);
        int edad_parametro = 18;
        boolean tieneBoleta = true;

        // if (!(edad < edad_parametro || !tieneBoleta)){
        //     System.out.println("Puede ingresar.");
        // } else {
        //     System.out.println("No puede ingresar.");
        // }

        // // Capturar un numero decimal
        // System.out.print("Ingrese su altura:\n");
        // double altura = sc.nextDouble();    
        // System.out.println("Altura: " + altura);
        
        // // Capturar un caracter
        // System.out.print("Ingrese su inicial:\n");
        // char inicial = sc.next().charAt(0);
        // System.out.println("Inicial: " + inicial);
        // sc.nextLine(); // Consumir el salto de línea pendiente

        // if (edad >= 18 && tieneBoleta){
        //     System.out.println("Puede ingresar");
        // } else if (edad >= 18 && !tieneBoleta) {
        //     System.out.println("No puede ingresar.");
        // } else if (edad < 18 && tieneBoleta) {
        //     System.out.println("No puede ingresar.");
        // } else {
        //     System.out.println("No puede ingresar.");
        // }
        java.time.LocalDate fechaevento = java.time.LocalDate.parse("2025-08-14");
        java.time.LocalDate fechaActual = java.time.LocalDate.now();
        if (edad >= 18) {
            if (tieneBoleta) {
                if (fechaevento.equals(fechaActual) || fechaevento.isAfter(fechaActual)) {
                    System.out.println("Puede ingresar.");
                } else {
                    System.out.println("No puede ingresar.");
                }
            }
        }

        int[] numeros = {1, 2, 3, 4, 5};
        int numeroBuscado = 3;
        boolean encontrado = false;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == numeroBuscado) {
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            System.out.println("Numero Encontrado: " + numeroBuscado);
        } else {
            System.out.println("Numero no encontrado.");
        }

        // Ejercicios
        /*

---

**5.2 IvaPorCategoria.java**
Objetivo: aplicar un porcentaje de IVA según una categoría (String) usando switch.

Entradas desde teclado: categoría y precio base (double).

Salida: subtotal, IVA y total.

* **Sugerencia:** validar entrada cuando la categoría no coincida y uniformar con toLowerCase().

---

**5.3 EstadisticasLecturas.java**
Objetivo: cargar N lecturas en una List<Double> y calcular promedio, mínimo y máximo usando foreach.

Entradas desde teclado: cantidad N y N valores double.

Salida: resumen con listado numerado y estadísticas.

* **Sugerencia:** manejar el caso N <= 0 y formatear la salida con printf.

---

         * 
         */

        
        sc.close();

    }
}
