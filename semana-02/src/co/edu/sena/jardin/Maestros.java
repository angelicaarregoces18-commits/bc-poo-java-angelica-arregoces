package co.edu.sena.jardin;

public class Maestros {
    private String nombre;
    private String especialidad;
    private int añosExperiencia;
    private int ninosACargo; // Cambiado a sin ñ

    // Constructor con 4 parámetros, pero el cuarto no se usa, así que lo quitamos
    // O bien, usamos el cuarto parámetro para inicializar ninosACargo
    // Como en el Main solo pasas 3, voy a cambiar el constructor a 3 parámetros
    // y inicializar ninosACargo en 0.
    public Maestros(String nombre, String especialidad, int añosExperiencia) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.añosExperiencia = añosExperiencia;
        this.ninosACargo = 0; // Siempre inicia en 0
    }

    public void mostrarDatos() {
        System.out.println("=== DATOS DEL MAESTRO ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Experiencia: " + añosExperiencia + " años");
        System.out.println("Niños a cargo: " + ninosACargo);
    }

    public void agregarNino() {
        ninosACargo++;
        System.out.println(nombre + " ahora tiene " + ninosACargo + " niños a cargo.");
    }

    public boolean puedeAsignarMas() {
        return ninosACargo < 10; // Máximo 10 niños por maestro
    }

    public String getNombre() {
        return nombre;
    }
}