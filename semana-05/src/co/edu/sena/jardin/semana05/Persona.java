package co.edu.sena.jardin.semana05;

public class Persona {
    protected String nombre;
    protected String identificacion;
    protected int edad;

    public Persona(String nombre, String identificacion, int edad) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.edad = edad;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + identificacion);
        System.out.println("Edad: " + edad + " años");
    }

    public String getRol() {
        return "Persona";
    }

    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

    // Métodos para polimorfismo
    public double calcularCosto() {
        return 0.0;
    }

    public String obtenerDetalle() {
        return "Persona: " + nombre + " - ID: " + identificacion;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getIdentificacion() { return identificacion; }
    public int getEdad() { return edad; }
}