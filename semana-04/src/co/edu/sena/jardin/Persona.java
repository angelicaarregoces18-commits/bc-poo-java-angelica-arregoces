package co.edu.sena.jardin;

public class Persona {
    // Atributos PROTECTED (accesibles por subclases)
    protected String nombre;
    protected String identificacion;
    protected int edad;

    // Constructor completo
    public Persona(String nombre, String identificacion, int edad) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.edad = edad;
    }

    // Métodos que serán heredados

    // 1. Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + identificacion);
        System.out.println("Edad: " + edad + " años");
    }

    // 2. Método que será sobrescrito por subclases
    public String getRol() {
        return "Persona";
    }

    // 3. Método común para todas las personas
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getIdentificacion() { return identificacion; }
    public int getEdad() { return edad; }
}