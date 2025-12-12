package co.edu.sena.jardin;

public class Niño {
    private String nombre;
    private int edad;
    private String nombreAcudiente;
    private String alergias;
    private boolean activo;

    // Constructor
    public Niño(String nombre, int edad, String nombreAcudiente, String alergias) {
        this.nombre = nombre;
        this.edad = edad;
        this.nombreAcudiente = nombreAcudiente;
        this.alergias = alergias;
        this.activo = true;  // Por defecto activo
    }
    public void mostrarInformacion() {
        System.out.println("=== INFORMACIÓN DEL NIÑO ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Acudiente: " + nombreAcudiente);
        System.out.println("Alergias: " + alergias);
        System.out.println("Estado: " + (activo ? "ACTIVO" : "RETIRADO"));
    }

    public String determinarGrupo() {
        if (edad >= 1 && edad <= 2) {
            return "Lactantes";
        } else if (edad >= 3 && edad <= 4) {
            return "Párvulos";
        } else if (edad >= 5 && edad <= 6) {
            return "Pre-jardín";
        } else {
            return "No aplica";
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public boolean puedeIngresar() {
        return edad >= 1 && edad <= 6;
    }
}