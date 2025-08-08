public class Ejercicio {
    public static void main (String[] args) {
        
        String[] articulos = {"Zapatos", "Tenis", "Camisetas", "Jeans"};
        int[] precios = {350000, 280000, 175000, 200000};

        System.out.print("Articulos Disponibles:\n");

        int sumaTotal = 0;
        for (int i = 0; i < articulos.length; i++) {
            System.out.printf("%d. %s - $%d\n", i + 1, articulos[i], precios[i]);
            sumaTotal += precios[i];
        }

        System.out.print("El costo total de los 4 productos es: $" + sumaTotal + "\n");

        System.out.print("El promedio de los 4 productos es: $" + (sumaTotal / articulos.length) + "\n");

        System.out.print("Descuentos y Aumentos de los productos: \n");

        
        System.out.print("El precio de los jeans aumento un 6.2%: $" + (precios[3] * 1.062) + "\n");
        System.out.print("El precio de los zapatos disminuyo un 0.8%: $" + (precios[0] * 0.992) + "\n");
    }
}
