
import java.text.DecimalFormat;

public class Agua {
    public static void main(String[] args) {
        System.out.print("Ingrese el nombre de usuario:");
        java.util.Scanner sc = new java.util.Scanner(System.in);
        String nombre = sc.nextLine();
        System.out.print("Ingrese la lectura inicial del mes (en litros): ");
        double lecturaInicial = sc.nextDouble();
        System.out.print("Ingrese la lectura final del mes (en litros): ");
        double lecturaFinal = sc.nextDouble();

        sc.close();

        System.out.print("--- Resumen del consumo ---\n");
        System.out.printf("Usuario: %s\n", nombre);
        
        double consumo = lecturaFinal - lecturaInicial;
        System.out.printf("Consumo total: %.2f litros\n", consumo);
        double costoPorLitro = 0.15; 

        System.out.print("Costo total del consumo: $" + new DecimalFormat("#.00").format(consumo * costoPorLitro) + "\n");

    }
}
