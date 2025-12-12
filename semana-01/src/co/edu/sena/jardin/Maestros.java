package co.edu.sena.jardin;

public class Maestros {
    private String nombre;
    private String especialidad;
    private int añosExperiencia;
    private int niñosACargo;

    public Maestros(String nombre, String especialidad, int añosExperiencia) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.añosExperiencia = añosExperiencia;
        this.niñosACargo = 0;
    }

    public void mostrarDatos() {
        System.out.println("=== DATOS DEL MAESTRO ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Experiencia: " + añosExperiencia + " años");
        System.out.println("Niños a cargo: " + niñosACargo);
    }

    public void agregarNino() {
        niñosACargo++;
        System.out.println(nombre + " ahora tiene " + niñosACargo + " niños a cargo.");
    }

    public boolean puedeAsignarMas() {
        return niñosACargo < 10; // Máximo 10 niños por maestro
    }

    public String getNombre() {
        return nombre;
    }
}