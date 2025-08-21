import java.util.Scanner;

public class IvaPorCategoria {
    public static void main(String[] args) {
        /*
         * **5.2 IvaPorCategoria.java**
         * Objetivo: aplicar un porcentaje de IVA según una categoría (String) usando
         * switch.
         * 
         * Entradas desde teclado: categoría y precio base (double).
         * 
         * Salida: subtotal, IVA y total.
         * 
         * **Sugerencia:** validar entrada cuando la categoría no coincida y uniformar
         * con toLowerCase().
         * 
         */
        java.util.Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la categoria: (Carnes, Bebidas, Otros)");
        String categoria = sc.nextLine().toLowerCase();
        System.out.println("Ingrese el precio base: ");
        double precioBase = sc.nextDouble();
        double iva = 0;

        switch (categoria) {
            case "carnes":
                iva = precioBase * 0.21;
                break;
            case "bebidas":
                iva = precioBase * 0.10;
                break;
            case "otros":
                iva = precioBase * 0.05;
                break;
            default:
                System.out.println("Categoria no valida.");
                return;
        }

        double total = precioBase + iva;
        System.out.println("Subtotal: " + precioBase);
        System.out.println("IVA: " + iva);
        System.out.println("Total: " + total);

        sc.close();
    }
}
