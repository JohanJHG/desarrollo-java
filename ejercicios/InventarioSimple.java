import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class InventarioSimple {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de productos: ");
        int n = sc.nextInt();

        List<String> productos = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el nombre del producto " + (i + 1) + ": ");
            String producto = sc.next();
            productos.add(producto);
        }

        List<Integer> cantidades = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la cantidad del producto " + (i + 1) + ": ");
            int cantidad = sc.nextInt();
            cantidades.add(cantidad);
        }

        System.out.println("Productos ingresados:");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println("- " + productos.get(i) + ": " + cantidades.get(i));
        }

        sc.close();
    }
}
