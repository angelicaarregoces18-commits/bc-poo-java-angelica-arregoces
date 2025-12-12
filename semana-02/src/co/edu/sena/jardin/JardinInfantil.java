// En JardinInfantil.java
package co.edu.sena.jardin;

import java.util.ArrayList;

public class JardinInfantil {
    private String nombre;
    private ArrayList<Nino> listaNinos; // sin ñ
    private ArrayList<Asignacion> listaAsignaciones;

    public JardinInfantil(String nombre) {
        this.nombre = nombre;
        this.listaNinos = new ArrayList<>();
        this.listaAsignaciones = new ArrayList<>();
    }

    public void agregarNino(Nino nino) {
        listaNinos.add(nino);
        System.out.println("Nino " + nino.getNombre() + " agregado al jardin");
    }

    public void asignarNinoAMaestro(Asignacion asignacion) {
        listaAsignaciones.add(asignacion);
        System.out.println("Asignacion creada: " + asignacion.getResumenAsignacion());
    }

    public void mostrarTodosNinos() {
        System.out.println("\n=== LISTA DE NINOS EN " + nombre.toUpperCase() + " ===");
        for (Nino nino : listaNinos) {
            System.out.println("- " + nino.getNombre());
        }
    }

    public int contarNinos() {
        return listaNinos.size();
    }

    public String getNombre() {
        return nombre;
    }
}