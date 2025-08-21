package mapaTemas;

import java.util.*;

/**
 * // El programa se ejecuta con java mapaTemas.Main
 * MAPA DE TEMAS - PROGRAMACIÓN ORIENTADA A OBJETOS EN JAVA

/*
 * CONCEPTO: Una clase es un molde o plantilla que define las características
 * (atributos)
 * y comportamientos que tendrán los objetos. Un objeto es una
 * instancia
 * específica de una clase con valores concretos para sus atributos.
 */
class Vehiculo {
    // Atributos: características que describen el objeto
    private String marca;
    private String modelo;
    private int año;
    private boolean encendido;

    // Constructor: método especial para crear objetos
    public Vehiculo(String marca, String modelo, int año) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.encendido = false;
    }

    // Métodos: comportamientos que puede realizar el objeto
    public void encender() {
        this.encendido = true;
        System.out.println("El " + marca + " " + modelo + " está encendido");
    }

    public void apagar() {
        this.encendido = false;
        System.out.println("El vehículo está apagado");
    }

    public void acelerar() {
        if (encendido) {
            System.out.println("El " + marca + " " + modelo + " está acelerando");
        } else {
            System.out.println("Primero debes encender el vehículo");
        }
    }

    // Métodos getter para acceder a los atributos privados
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAño() {
        return año;
    }

    public boolean isEncendido() {
        return encendido;
    }
}

// 2. ENCAPSULAMIENTO
/**
 * CONCEPTO: El encapsulamiento oculta los detalles internos de implementación
 * y controla el acceso a los datos mediante métodos públicos (getters/setters).
 * Los modificadores de acceso (private, protected, public) controlan la
 * visibilidad.
 * Las invariantes son reglas que siempre deben cumplirse en el objeto.
 */
class CuentaBancaria {
    // Atributos privados: solo accesibles desde dentro de esta clase
    private double saldo;
    private String titular;
    private String numeroCuenta;

    // Constante: invariante que define el saldo mínimo
    private static final double SALDO_MINIMO = 0.0;
    private static final double LIMITE_RETIRO_DIARIO = 5000.0;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        // Validación para mantener la invariante
        if (saldoInicial >= SALDO_MINIMO) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = SALDO_MINIMO;
            System.out.println("Saldo inicial ajustado al mínimo permitido");
        }
    }

    // Getter: permite leer el saldo de forma controlada
    public double getSaldo() {
        return saldo;
    }

    // Getter para titular (solo lectura)
    public String getTitular() {
        return titular;
    }

    // Método controlado para depositar (mantiene invariantes)
    public boolean depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
            return true;
        } else {
            System.out.println("La cantidad a depositar debe ser positiva");
            return false;
        }
    }

    // Método controlado para retirar (validaciones y límites)
    public boolean retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a retirar debe ser positiva");
            return false;
        }
        if (cantidad > LIMITE_RETIRO_DIARIO) {
            System.out.println("Cantidad excede el límite diario de retiro");
            return false;
        }
        if ((saldo - cantidad) >= SALDO_MINIMO) {
            saldo -= cantidad;
            System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
            return true;
        } else {
            System.out.println("Fondos insuficientes para realizar el retiro");
            return false;
        }
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }
}

// 3. CONSTRUCTORES, THIS, SOBRECARGA DE MÉTODOS
/**
 * CONCEPTO: Los constructores inicializan objetos cuando se crean.
 * 'this' se refiere al objeto actual y se usa para evitar ambigüedades.
 * La sobrecarga permite tener múltiples versiones de métodos con diferentes
 * parámetros.
 */
class Producto {
    private String nombre;
    private double precio;
    private String categoria;
    private int stock;
    private String codigo;

    // Constructor principal con todos los parámetros
    public Producto(String nombre, double precio, String categoria, int stock, String codigo) {
        this.nombre = nombre; // 'this' evita confusión con parámetros
        this.precio = precio;
        this.categoria = categoria;
        this.stock = stock;
        this.codigo = codigo;
    }

    // Constructor sobrecargado: llama al constructor principal con this()
    public Producto(String nombre, double precio, String categoria) {
        this(nombre, precio, categoria, 0, generarCodigo()); // Delegación
    }

    // Constructor sobrecargado con menos parámetros
    public Producto(String nombre, double precio) {
        this(nombre, precio, "General"); // Llamada a otro constructor
    }

    // Constructor sobrecargado mínimo
    public Producto(String nombre) {
        this(nombre, 0.0); // Delegación en cadena
    }

    // Método estático auxiliar para generar códigos
    private static String generarCodigo() {
        return "PROD" + System.currentTimeMillis() % 10000;
    }

    // SOBRECARGA DE MÉTODOS: mismo nombre, diferentes parámetros

    // Aplicar descuento porcentual
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            this.precio = this.precio * (1 - porcentaje / 100);
            System.out.println("Descuento del " + porcentaje + "% aplicado");
        }
    }

    // Aplicar descuento fijo en dinero
    public void aplicarDescuento(double cantidad, boolean esDescuentoFijo) {
        if (esDescuentoFijo && cantidad > 0) {
            this.precio = Math.max(0, this.precio - cantidad);
            System.out.println("Descuento fijo de $" + cantidad + " aplicado");
        }
    }

    // Aplicar descuento con límite mínimo
    public void aplicarDescuento(double porcentaje, double precioMinimo) {
        double nuevoPrecio = this.precio * (1 - porcentaje / 100);
        this.precio = Math.max(precioMinimo, nuevoPrecio);
        System.out.println("Descuento aplicado con precio mínimo de $" + precioMinimo);
    }

    public String getInfo() {
        return String.format("[%s] %s - $%.2f (%s) Stock: %d",
                codigo, nombre, precio, categoria, stock);
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getStock() {
        return stock;
    }
}

// 4. HERENCIA Y SUPER
/**
 * CONCEPTO: La herencia permite que una clase hija herede características
 * y comportamientos de otra clase padre. 'super' se refiere a la clase padre
 * y permite acceder a sus constructores y métodos.
 */
class Animal {
    protected String nombre; // protected: accesible en clases hijas
    protected int edad;
    protected String especie;

    public Animal(String nombre, int edad, String especie) {
        this.nombre = nombre;
        this.edad = edad;
        this.especie = especie;
        System.out.println("Animal creado: " + nombre);
    }

    public void dormir() {
        System.out.println(nombre + " está durmiendo");
    }

    public void comer() {
        System.out.println(nombre + " está comiendo");
    }

    public void moverse() {
        System.out.println(nombre + " se está moviendo");
    }

    public String getInfo() {
        return String.format("Animal: %s, edad: %d años, especie: %s",
                nombre, edad, especie);
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getEspecie() {
        return especie;
    }
}

class Perro extends Animal { // Perro hereda de Animal
    private String raza;
    private boolean adiestrado;

    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad, "Canino"); // Llamada al constructor del padre
        this.raza = raza;
        this.adiestrado = false;
        System.out.println("Perro de raza " + raza + " creado");
    }

    // Método específico de Perro
    public void ladrar() {
        System.out.println(nombre + " está ladrando: ¡Guau guau!");
    }

    public void jugar() {
        System.out.println(nombre + " está jugando con una pelota");
    }

    // Sobrescribir método del padre
    @Override
    public void comer() {
        super.comer(); // Llamar al método del padre primero
        System.out.println("El perro mueve la cola mientras come");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " corre y salta alegremente");
    }

    // Extender el método getInfo del padre
    @Override
    public String getInfo() {
        return super.getInfo() + ", raza: " + raza +
                ", adiestrado: " + (adiestrado ? "Sí" : "No");
    }

    public String getRaza() {
        return raza;
    }

    public boolean isAdiestrado() {
        return adiestrado;
    }

    public void setAdiestrado(boolean adiestrado) {
        this.adiestrado = adiestrado;
    }
}

// 5. POLIMORFISMO
/**
 * CONCEPTO: El polimorfismo permite que objetos de diferentes clases respondan
 * de manera distinta al mismo mensaje/método. @Override indica sobrescritura.
 * El despacho dinámico decide qué método llamar en tiempo de ejecución según
 * el tipo real del objeto. El upcasting permite tratar objetos hijos como
 * padres.
 */
abstract class Forma {
    protected String color;
    protected double x, y; // Posición

    public Forma(String color, double x, double y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    // Método abstracto: debe ser implementado por las clases hijas
    public abstract double calcularArea();

    public abstract double calcularPerimetro();

    public abstract void dibujar();

    // Método concreto que pueden usar todas las hijas
    public void mover(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
        System.out.println("Forma movida a posición (" + x + ", " + y + ")");
    }

    public String getColor() {
        return color;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}

class Circulo extends Forma {
    private double radio;

    public Circulo(String color, double x, double y, double radio) {
        super(color, x, y);
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando círculo " + color + " en (" + x + ", " + y +
                ") con radio " + radio);
    }

    public double getRadio() {
        return radio;
    }
}

class Rectangulo extends Forma {
    private double ancho, alto;

    public Rectangulo(String color, double x, double y, double ancho, double alto) {
        super(color, x, y);
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double calcularArea() {
        return ancho * alto;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (ancho + alto);
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando rectángulo " + color + " en (" + x + ", " + y +
                ") de " + ancho + "x" + alto);
    }

    public double getAncho() {
        return ancho;
    }

    public double getAlto() {
        return alto;
    }
}


// 6. ABSTRACCIÓN (CLASES ABSTRACTAS E INTERFACES)
/**
 * CONCEPTO: Las interfaces definen contratos que las clases deben cumplir.
 * Los métodos default (Java 8+) permiten implementaciones por defecto.
 * Las clases abstractas pueden tener métodos concretos y abstractos.
 */
interface Volador {
    // Métodos abstractos por defecto
    void volar();

    void aterrizar();

    // Método default: implementación por defecto que pueden usar todas las clases
    default void planear() {
        System.out.println("Planeando suavemente por el aire...");
    }

    default void reportarAltitud(double altitud) {
        System.out.println("Volando a " + altitud + " metros de altura");
    }

    // Método estático en interface (Java 8+)
    static void mostrarReglasVuelo() {
        System.out.println("Reglas de vuelo: mantener altitud segura y comunicarse con torre de control");
    }
}

interface Nadador {
    void nadar();

    void bucear();

    default void flotar() {
        System.out.println("Flotando tranquilamente en el agua");
    }
}

interface Corredor {
    void correr();

    default void trotar() {
        System.out.println("Trotando a ritmo moderado");
    }
}

class Pato extends Animal implements Volador, Nadador, Corredor {
    private double velocidadVuelo;

    public Pato(String nombre, int edad, double velocidadVuelo) {
        super(nombre, edad, "Ave acuática");
        this.velocidadVuelo = velocidadVuelo;
    }

    // Implementación de interface Volador
    @Override
    public void volar() {
        System.out.println(nombre + " vuela a " + velocidadVuelo + " km/h con sus alas");
    }

    @Override
    public void aterrizar() {
        System.out.println(nombre + " aterrizó suavemente en el agua");
    }

    // Implementación de interface Nadador
    @Override
    public void nadar() {
        System.out.println(nombre + " nada elegantemente en el estanque");
    }

    @Override
    public void bucear() {
        System.out.println(nombre + " se sumerge buscando peces");
    }

    // Implementación de interface Corredor
    @Override
    public void correr() {
        System.out.println(nombre + " corre torpemente con sus patas palmeadas");
    }

    // Método específico
    public void graznar() {
        System.out.println(nombre + " hace: ¡Cuac cuac!");
    }
}

// 7. STATIC Y FINAL
/**
 * CONCEPTO: 'static' indica que un miembro pertenece a la clase, no a
 * instancias.
 * 'final' indica que algo no puede ser modificado o sobrescrito.
 * Útil para constantes, contadores, métodos de utilidad y patrones de fábrica.
 */
class Contador {
    // Variable de clase: compartida por todas las instancias
    private static int contadorGlobal = 0;

    // Constante de clase
    private static final String PREFIJO = "CONT-";
    private static final int MAXIMO_CONTADORES = 1000;

    // Variable de instancia final: no puede cambiar después de inicialización
    private final int id;
    private final String fechaCreacion;

    public Contador() {
        if (contadorGlobal >= MAXIMO_CONTADORES) {
            throw new RuntimeException("Máximo número de contadores alcanzado");
        }
        contadorGlobal++;
        this.id = contadorGlobal;
        this.fechaCreacion = java.time.LocalDateTime.now().toString();
    }

    // Método estático: pertenece a la clase, no a instancias
    public static int getTotalContadores() {
        return contadorGlobal;
    }

    // Método de fábrica estático
    public static Contador crearContador() {
        return new Contador();
    }

    // Método estático de utilidad
    public static void reiniciarContadorGlobal() {
        contadorGlobal = 0;
        System.out.println("Contador global reiniciado");
    }

    // Método final: no puede ser sobrescrito por clases hijas
    public final void mostrarInfo() {
        System.out.printf("%s%d creado el %s%n", PREFIJO, id, fechaCreacion);
    }

    public int getId() {
        return id;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }
}

// Clase final: no puede ser heredada
final class UtilMatematicas {
    // Constantes matemáticas
    public static final double PI = 3.14159265359;
    public static final double E = 2.71828182846;
    public static final double PHI = 1.61803398875; // Proporción áurea

    // Constructor privado: clase de solo utilidades estáticas
    private UtilMatematicas() {
        throw new UnsupportedOperationException("Clase de utilidades - no instanciar");
    }

    // Métodos estáticos de utilidad
    public static double calcularCircunferencia(double radio) {
        return 2 * PI * radio;
    }

    public static double calcularAreaCirculo(double radio) {
        return PI * radio * radio;
    }

    public static long factorial(int n) {
        if (n < 0)
            throw new IllegalArgumentException("n debe ser >= 0");
        if (n <= 1)
            return 1;
        return n * factorial(n - 1);
    }

    public static boolean esPrimo(int numero) {
        if (numero < 2)
            return false;
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0)
                return false;
        }
        return true;
    }
}

// 8. PAQUETES Y ORGANIZACIÓN DEL CÓDIGO
/**
 * CONCEPTO: Los paquetes organizan el código y controlan la visibilidad.
 * Niveles de acceso de menor a mayor:
 * - private: solo en la misma clase
 * - package-private (sin modificador): mismo paquete
 * - protected: mismo paquete + clases hijas
 * - public: acceso desde cualquier lugar
 */
class EjemploVisibilidad {
    // Diferentes niveles de visibilidad para demostración
    @SuppressWarnings("unused")
    private String datoPrivado = "Solo visible en esta clase";

    String datoPaquete = "Visible en el mismo paquete"; // package-private

    protected String datoProtegido = "Visible en paquete y clases hijas";

    public String datoPublico = "Visible desde cualquier lugar";

    // Métodos con diferentes visibilidades
    @SuppressWarnings("unused")
    private void metodoPrivado() {
        System.out.println("Método privado ejecutado");
    }

    void metodoPaquete() {
        System.out.println("Método package-private ejecutado");
    }

    protected void metodoProtegido() {
        System.out.println("Método protegido ejecutado");
    }

    public void metodoPublico() {
        System.out.println("Método público ejecutado");
        // Un método público puede acceder a todos los niveles
        metodoPrivado();
        metodoPaquete();
        metodoProtegido();
    }
}

// 9. toString, equals y hashCode

/**
 * CONCEPTO: Estos métodos son fundamentales para el correcto funcionamiento
 * de objetos en colecciones (HashSet, HashMap) y para comparaciones
 * significativas.
 * Deben ser consistentes entre sí: si dos objetos son equals, deben tener el
 * mismo hashCode.
 */
class Persona {
    private String nombre;
    private int edad;
    private String dni;
    private String email;

    public Persona(String nombre, int edad, String dni, String email) {
        this.nombre = nombre;
        this.edad = edad;
        this.dni = dni;
        this.email = email;
    }

    // toString: representación textual legible del objeto
    @Override
    public String toString() {
        return String.format("Persona{nombre='%s', edad=%d, dni='%s', email='%s'}",
                nombre, edad, dni, email);
    }

    // equals: define cuándo dos objetos son considerados "iguales"
    @Override
    public boolean equals(Object obj) {
        // Verificación de referencia (optimización)
        if (this == obj)
            return true;

        // Verificación de nulo y tipo
        if (obj == null || getClass() != obj.getClass())
            return false;

        // Cast seguro y comparación de campos
        Persona persona = (Persona) obj;
        return edad == persona.edad &&
                Objects.equals(nombre, persona.nombre) &&
                Objects.equals(dni, persona.dni) &&
                Objects.equals(email, persona.email);
    }

    // hashCode: debe ser consistente con equals para colecciones hash
    @Override
    public int hashCode() {
        return Objects.hash(nombre, edad, dni, email);
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getDni() {
        return dni;
    }

    public String getEmail() {
        return email;
    }
}

// 10. COMPOSICIÓN VS. HERENCIA
/**
 * CONCEPTO:
 * Composición: "tiene un" - contiene objetos de otras clases como atributos
 * Herencia: "es un" - extiende funcionalidad de otra clase
 * Regla general: Preferir composición sobre herencia para mayor flexibilidad
 * y bajo acoplamiento.
 */

// Ejemplo de COMPOSICIÓN (generalmente preferible)
class Motor {
    private String tipo;
    private int potencia;
    private boolean encendido;

    public Motor(String tipo, int potencia) {
        this.tipo = tipo;
        this.potencia = potencia;
        this.encendido = false;
    }

    public void encender() {
        encendido = true;
        System.out.println("Motor " + tipo + " encendido (" + potencia + " HP)");
    }

    public void apagar() {
        encendido = false;
        System.out.println("Motor apagado");
    }

    public boolean isEncendido() {
        return encendido;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPotencia() {
        return potencia;
    }
}

class SistemaElectrico {
    private int voltaje;
    private boolean funcionando;

    public SistemaElectrico(int voltaje) {
        this.voltaje = voltaje;
        this.funcionando = true;
    }

    public void encenderLuces() {
        if (funcionando) {
            System.out.println("Luces encendidas (" + voltaje + "V)");
        }
    }

    public void activarAireAcondicionado() {
        if (funcionando) {
            System.out.println("Aire acondicionado activado");
        }
    }

    public boolean isFuncionando() {
        return funcionando;
    }
}

// Clase que usa COMPOSICIÓN
class Automovil {
    // Composición: el automóvil "tiene un" motor y "tiene un" sistema eléctrico
    private Motor motor;
    private SistemaElectrico sistemaElectrico;
    private String marca;
    private String modelo;
    private int año;

    public Automovil(String marca, String modelo, int año, Motor motor, SistemaElectrico sistemaElectrico) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.motor = motor; // Inyección de dependencia
        this.sistemaElectrico = sistemaElectrico;
    }

    public void arrancar() {
        System.out.println("Arrancando " + marca + " " + modelo + " (" + año + ")");
        motor.encender(); // Delegar al objeto compuesto
        sistemaElectrico.encenderLuces();
    }

    public void detener() {
        motor.apagar();
        System.out.println("Automóvil detenido");
    }

    public void usarAireAcondicionado() {
        if (motor.isEncendido()) {
            sistemaElectrico.activarAireAcondicionado();
        } else {
            System.out.println("Debe encender el motor primero");
        }
    }

    // Getters
    public Motor getMotor() {
        return motor;
    }

    public SistemaElectrico getSistemaElectrico() {
        return sistemaElectrico;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }
}

// Ejemplo de HERENCIA (cuando hay una relación "es-un" clara)
class VehiculoElectrico extends Vehiculo {
    private int autonomiaKm;
    private int nivelBateria; // porcentaje 0-100
    private int capacidadBateria; // kWh

    public VehiculoElectrico(String marca, String modelo, int año, int autonomiaKm, int capacidadBateria) {
        super(marca, modelo, año); // Llamar al constructor padre
        this.autonomiaKm = autonomiaKm;
        this.capacidadBateria = capacidadBateria;
        this.nivelBateria = 100; // Comienza con batería completa
    }

    @Override
    public void acelerar() {
        if (nivelBateria > 0) {
            if (isEncendido()) {
                super.acelerar(); // Comportamiento del padre
                nivelBateria = Math.max(0, nivelBateria - 2); // Consumir batería
                System.out.println("Batería: " + nivelBateria + "% - Autonomía restante: " +
                        calcularAutonomiaRestante() + " km");
            } else {
                System.out.println("Primero debes encender el vehículo eléctrico");
            }
        } else {
            System.out.println("Batería agotada. Necesita recarga.");
        }
    }

    // Métodos específicos del vehículo eléctrico
    public void cargarBateria() {
        nivelBateria = 100;
        System.out.println("Batería cargada al 100%. Autonomía: " + autonomiaKm + " km");
    }

    public void cargarBateria(int porcentaje) {
        nivelBateria = Math.min(100, nivelBateria + porcentaje);
        System.out.println("Batería cargada al " + nivelBateria + "%");
    }

    public int calcularAutonomiaRestante() {
        return (autonomiaKm * nivelBateria) / 100;
    }

    public void mostrarEstadoBateria() {
        System.out.println("Estado de la batería:");
        System.out.println("- Nivel: " + nivelBateria + "%");
        System.out.println("- Capacidad: " + capacidadBateria + " kWh");
        System.out.println("- Autonomía restante: " + calcularAutonomiaRestante() + " km");
    }

    public int getAutonomiaKm() {
        return autonomiaKm;
    }

    public int getNivelBateria() {
        return nivelBateria;
    }

    public int getCapacidadBateria() {
        return capacidadBateria;
    }
}

// ========================================
// CLASE PRINCIPAL CON EJEMPLOS DE USO
// ========================================
public class Main {
    public static void main(String[] args) {
        System.out.println("=== MAPA DE TEMAS: POO EN JAVA ===");
        System.out.println("Ejemplos prácticos de todos los conceptos fundamentales\n");

        // 1. CLASES Y OBJETOS
        System.out.println("1. CLASES Y OBJETOS:");
        System.out.println("Creando objetos (instancias) de la clase Vehiculo...");

        Vehiculo vehiculo1 = new Vehiculo("Toyota", "Corolla", 2023);
        Vehiculo vehiculo2 = new Vehiculo("Honda", "Civic", 2022);

        vehiculo1.encender();
        vehiculo1.acelerar();
        System.out.println("Vehículo: " + vehiculo1.getMarca() + " " + vehiculo1.getModelo());
        vehiculo1.apagar();
        vehiculo2.acelerar(); // Intentar acelerar sin encender
        System.out.println();

        // 2. ENCAPSULAMIENTO
        System.out.println("2. ENCAPSULAMIENTO:");
        System.out.println("Demostrando control de acceso y validaciones...");

        CuentaBancaria cuenta = new CuentaBancaria("Ana García", "123456789", 1000.0);
        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Saldo inicial: $" + cuenta.getSaldo());

        cuenta.depositar(500.0); // Operación válida
        cuenta.depositar(-100.0); // Operación inválida
        cuenta.retirar(200.0); // Operación válida
        cuenta.retirar(10000.0); // Excede límite
        cuenta.retirar(2000.0); // Fondos insuficientes
        System.out.println();

        // 
        // 3. CONSTRUCTORES Y SOBRECARGA
        // 
        System.out.println("3. CONSTRUCTORES, THIS Y SOBRECARGA:");
        System.out.println("Usando diferentes constructores y métodos sobrecargados...");

        Producto prod1 = new Producto("Laptop Gaming", 1500.0, "Electrónicos", 5, "TECH001");
        Producto prod2 = new Producto("Mouse Inalámbrico", 25.0, "Accesorios");
        Producto prod3 = new Producto("Teclado Mecánico", 80.0);
        Producto prod4 = new Producto("Monitor");

        System.out.println(prod1.getInfo());
        System.out.println(prod2.getInfo());
        System.out.println(prod3.getInfo());
        System.out.println(prod4.getInfo());

        // Demostrando sobrecarga de métodos
        prod1.aplicarDescuento(10.0); // Descuento porcentual
        prod2.aplicarDescuento(5.0, true); // Descuento fijo
        prod3.aplicarDescuento(15.0, 50.0); // Descuento con precio mínimo
        System.out.println();

        // 
        // 4. HERENCIA Y SUPER
        // 
        System.out.println("4. HERENCIA Y SUPER:");
        System.out.println("Demostrando herencia y uso de super...");

        Animal animal = new Animal("Rex", 5, "Mamífero");
        Perro perro = new Perro("Bobby", 3, "Golden Retriever");

        System.out.println(animal.getInfo());
        System.out.println(perro.getInfo());

        animal.comer(); // Método del padre
        perro.comer(); // Método sobrescrito en el hijo
        perro.ladrar(); // Método específico del hijo
        perro.jugar();
        System.out.println();

        // 
        // 5. POLIMORFISMO
        // 
        System.out.println("5. POLIMORFISMO:");
        System.out.println("Demostrando polimorfismo con diferentes formas...");

        // Upcasting: tratar objetos hijos como padre
        List<Forma> formas = Arrays.asList(
                new Circulo("rojo", 10, 10, 5.0),
                new Rectangulo("azul", 20, 20, 4.0, 6.0),
                new Circulo("verde", 30, 30, 3.0),
                new Rectangulo("amarillo", 40, 40, 8.0, 3.0));

        System.out.println("Procesando formas polimórficamente:");
        for (Forma forma : formas) {
            forma.dibujar(); // Despacho dinámico
            System.out.printf("Área: %.2f, Perímetro: %.2f%n",
                    forma.calcularArea(), forma.calcularPerimetro());
            forma.mover(5, 5);
            System.out.println("---");
        }
        System.out.println();

        // 
        // 6. ABSTRACCIÓN E INTERFACES
        // 
        System.out.println("6. ABSTRACCIÓN E INTERFACES:");
        System.out.println("Demostrando interfaces y métodos default...");

        Pato pato = new Pato("Donald", 2, 45.0);
        System.out.println(pato.getInfo());

        // Usando métodos de las interfaces
        pato.volar();
        pato.reportarAltitud(150);
        pato.planear(); // Método default
        pato.aterrizar();

        pato.nadar();
        pato.bucear();
        pato.flotar(); // Método default

        pato.correr();
        pato.trotar(); // Método default

        pato.graznar();

        // Método estático de interface
        Volador.mostrarReglasVuelo();
        System.out.println();

        // 
        // 7. STATIC Y FINAL
        // 
        System.out.println("7. STATIC Y FINAL:");
        System.out.println("Demostrando miembros estáticos y finales...");

        // Usando métodos estáticos sin crear instancias
        System.out.println("Contadores antes de crear: " + Contador.getTotalContadores());

        Contador cont1 = new Contador();
        Contador cont2 = Contador.crearContador(); // Método de fábrica
        Contador cont3 = new Contador();

        cont1.mostrarInfo();
        cont2.mostrarInfo();
        cont3.mostrarInfo();

        System.out.println("Total contadores creados: " + Contador.getTotalContadores());

        // Usando clase de utilidades
        System.out.printf("PI = %.5f%n", UtilMatematicas.PI);
        System.out.printf("Circunferencia (radio 5): %.2f%n",
                UtilMatematicas.calcularCircunferencia(5.0));
        System.out.printf("Área círculo (radio 5): %.2f%n",
                UtilMatematicas.calcularAreaCirculo(5.0));
        System.out.println("Factorial de 5: " + UtilMatematicas.factorial(5));
        System.out.println("¿Es 17 primo? " + UtilMatematicas.esPrimo(17));
        System.out.println();

        // 
        // 8. VISIBILIDAD Y ORGANIZACIÓN
        // 
        System.out.println("8. PAQUETES Y VISIBILIDAD:");
        System.out.println("Demostrando diferentes niveles de acceso...");

        EjemploVisibilidad ejemplo = new EjemploVisibilidad();
        System.out.println("Dato público: " + ejemplo.datoPublico);
        System.out.println("Dato package: " + ejemplo.datoPaquete);
        System.out.println("Dato protegido: " + ejemplo.datoProtegido);

        ejemplo.metodoPublico(); // Accede a todos los métodos internamente
        ejemplo.metodoProtegido();
        ejemplo.metodoPaquete();
        System.out.println();

        // 
        // 9. toString, equals, hashCode
        // 
        System.out.println("9. toString, equals, hashCode:");
        System.out.println("Demostrando importancia en colecciones...");

        Persona persona1 = new Persona("Ana García", 25, "12345678A", "ana@email.com");
        Persona persona2 = new Persona("Ana García", 25, "12345678A", "ana@email.com");
        Persona persona3 = new Persona("Luis López", 30, "87654321B", "luis@email.com");

        System.out.println("persona1: " + persona1); // toString
        System.out.println("persona2: " + persona2);
        System.out.println("persona3: " + persona3);

        System.out.println("persona1.equals(persona2): " + persona1.equals(persona2));
        System.out.println("persona1.equals(persona3): " + persona1.equals(persona3));
        System.out.println("HashCode persona1: " + persona1.hashCode());
        System.out.println("HashCode persona2: " + persona2.hashCode());

        // Importancia en colecciones
        Set<Persona> personas = new HashSet<>();
        personas.add(persona1);
        personas.add(persona2); // No se añade (equals retorna true)
        personas.add(persona3);
        System.out.println("Personas únicas en HashSet: " + personas.size());

        Map<Persona, String> personaTrabajo = new HashMap<>();
        personaTrabajo.put(persona1, "Ingeniera");
        personaTrabajo.put(persona2, "Doctora"); // Sobrescribe el anterior
        personaTrabajo.put(persona3, "Abogado");
        System.out.println("Entradas en HashMap: " + personaTrabajo.size());
        System.out.println();

        // 
        // 10. COMPOSICIÓN VS HERENCIA
        // 
        System.out.println("10. COMPOSICIÓN VS HERENCIA:");
        System.out.println("Comparando ambos enfoques...");

        // COMPOSICIÓN - Mayor flexibilidad
        System.out.println("--- COMPOSICIÓN ---");
        Motor motorV8 = new Motor("V8 Turbo", 450);
        SistemaElectrico sistema12V = new SistemaElectrico(12);

        Automovil mustang = new Automovil("Ford", "Mustang GT", 2023, motorV8, sistema12V);
        mustang.arrancar();
        mustang.usarAireAcondicionado();
        mustang.detener();

        // HERENCIA - Relación "es-un"
        System.out.println("\n--- HERENCIA ---");
        VehiculoElectrico tesla = new VehiculoElectrico("Tesla", "Model 3", 2023, 500, 75);

        tesla.encender();
        tesla.acelerar();
        tesla.acelerar();
        tesla.acelerar();
        tesla.mostrarEstadoBateria();

        tesla.cargarBateria(20);
        tesla.acelerar();
        tesla.mostrarEstadoBateria();

        System.out.println("\n=== ANÁLISIS COMPOSICIÓN VS HERENCIA ===");
        System.out.println("COMPOSICIÓN (preferible cuando):");
        System.out.println("- Relación 'tiene-un'");
        System.out.println("- Mayor flexibilidad en tiempo de ejecución");
        System.out.println("- Bajo acoplamiento");
        System.out.println("- Fácil testing con mocks");

        System.out.println("\nHERENCIA (usar cuando):");
        System.out.println("- Relación 'es-un' clara y estable");
        System.out.println("- Necesitas polimorfismo");
        System.out.println("- Compartir implementación común");
        System.out.println("- Estructura jerárquica natural");

        System.out.println("\n=== FIN DE EJEMPLOS DE POO ===");
    }
}
