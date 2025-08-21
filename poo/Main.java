public class Main {
    public static void main(String[] args) {
        // Book laAccionHumana = new Book("La accion humana", "Ludwing Von Mises", 1969, "Economia"); 
        // Book JavaForDummies = new Book("Java for Dummies", "Barry Burd", 2017, "Programacion" );

        // JavaForDummies.displayInfo();
        // laAccionHumana.displayInfo();

        Personaje goku = new Personaje("Goku", "Saiyan", 9000);

        Personaje vegeta = new Personaje("Vegeta", "Saiyan", 8000);

        goku.pelear(500);
        goku.entrenar(6000);
        System.out.println("---------");
        vegeta.pelear(500);
        System.out.println("---------");

        Personaje.mostrarTotalPersonajes();

        // Encapsulamiento
        /* 
         * Su objetivo es proteger los datos de una clase, y controlar como estos datos son accedidos y controlados.
         * 
         * Sirve para ocultar los detalles de una clase
         * Proteger el acceso indebido de una clase, desde otra
         * Controlar el acceso atraves de getters para lectura, y setters para escritura.
         * 
         * Es proporciona Seguridad, este brinda mantenibilidad 
         * Los principales modificadores de acceso son, public, private y protected.
         * Se usa public cuando se quiere que un metodo o propiedad este dispobible globalmente en nuestro programa, en metodos que debn ser accesibles para interactuar con la clase actual.
         * Private: nos limita el acceso a las proiedades y metodos, no son visible ni accesible desde afuera de las clase que los define. Se debe usar cuando se busca proteger los datos de accesos externos no autorizados, para crear metodos de utilidad que solo se usen en la misma clase
         * Protected; nos permite acceder a los metodos desde su mismo paquete, se usa cuando queremos que los metodos sean accesibles desde clases derivadas pero no clases que no tengan que ver con el modificador protected.
         * 
         * 
         */
        
    }
    
}