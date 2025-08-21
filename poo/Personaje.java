public class Personaje {
    // Propiedades de Instancia
    private String nombre;
    private String raza;
    private int nivelDePoder;

    // Propiedades estaticas
    public static int totalPersonajes;

    // Constructores
    public Personaje(String nombre, String Raza, int nivelDePoder) {
        this.nombre = nombre;
        this.raza = raza;
        this.nivelDePoder = nivelDePoder;
        totalPersonajes++;
    }

    public Personaje() {
    }

    // Metodos de instancia
    public void entrenar(int incremento){
        nivelDePoder += incremento;
        System.out.println(nombre + " ha entrenado, Nivel de poder actual:  " + nivelDePoder);
    }

    public void pelear(int decremento) {
        nivelDePoder -= decremento;
        if (nivelDePoder < 0) {
            nivelDePoder = 0;
        }
        System.out.println(nombre + " ha peleado. Nivel de poder actual: " + nivelDePoder);
    }

    // Metodos estaticos
    public static void mostrarTotalPersonajes() {
        System.out.println("Numero total de personajes: " + totalPersonajes);
    }

    // Getters y Setters
    // Dando clic derecho y en la opcion de "Accion  de codigo fuente", se le da a crear getter setter
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getNivelDePoder() {
        return nivelDePoder;
    }

    public void setNivelDePoder(int nivelDePoder) {
        this.nivelDePoder = nivelDePoder;
    }
    
}
