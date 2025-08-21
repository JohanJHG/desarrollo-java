import java.util.Scanner;
public class EstadisticasLecturas {
    public static void main(String[] args) {
        /*
         * **5.3 EstadisticasLecturas.java**
         * Objetivo: cargar N lecturas en una List<Double> y calcular promedio, mínimo y
         * máximo usando foreach.
         * 
         * Entradas desde teclado: cantidad N y N valores double.
         * 
         * Salida: resumen con listado numerado y estadísticas.
         * 
         * **Sugerencia:** manejar el caso N <= 0 y formatear la salida con printf.
         */

         java.util.Scanner sc = new java.util.Scanner(System.in);
         System.out.print("Ingrese la cantidad de lecturas: ");
         int n = sc.nextInt();

         if (n <= 0) {
             System.out.println("Cantidad no válida.");
             return;
         }

         java.util.List<Double> lecturas = new java.util.ArrayList<>();
         for (int i = 0; i < n; i++) {
             System.out.print("Ingrese la lectura " + (i + 1) + ": ");
             double lectura = sc.nextDouble();
             lecturas.add(lectura);
         }

         double suma = 0;
         double max = Double.MIN_VALUE;
         double min = Double.MAX_VALUE;

         for (double lectura : lecturas) {
             suma += lectura;
             if (lectura > max) max = lectura;
             if (lectura < min) min = lectura;
         }

         double promedio = suma / lecturas.size();

         System.out.printf("Resumen de lecturas:\n");
         for (int i = 0; i < lecturas.size(); i++) {
             System.out.printf("Lectura %d: %.2f\n", i + 1, lecturas.get(i));
         }
         System.out.printf("Promedio: %.2f\n", promedio);
         System.out.printf("Mínimo: %.2f\n", min);
         System.out.printf("Máximo: %.2f\n", max);

         sc.close();
    }
}
