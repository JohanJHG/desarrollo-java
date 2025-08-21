package encapsulamiento;

public class Persona {
    private String nombre;
    protected int edad;
    String direccion;
    public String pais;


    public Persona(String nombre, int edad, String direccion, String pais) {
        this.nombre = nombre;
        this.edad = edad;
        this.direccion = direccion;
        this.pais = pais;
    }

    // getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    
}
