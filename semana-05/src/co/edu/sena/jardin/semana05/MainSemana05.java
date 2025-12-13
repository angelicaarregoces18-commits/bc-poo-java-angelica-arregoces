package co.edu.sena.jardin.semana05;

import java.util.ArrayList;

public class MainSemana05 {
    public static void main(String[] args) {
        System.out.println("=== SEMANA 5: POLIMORFISMO ===\n");

        // Crear objetos
        NinoHerencia nino1 = new NinoHerencia("Ana", "N001", 4, "María", "Párvulos");
        NinoHerencia nino2 = new NinoHerencia("Carlos", "N002", 6, "Pedro", "Pre-jardín");
        MaestroHerencia maestro1 = new MaestroHerencia("Laura", "M001", 35, "Infantil", 2000000);
        MaestroHerencia maestro2 = new MaestroHerencia("Sofía", "M002", 28, "Música", 1800000);

        // Demostrar SOBRECARGA (ahora con métodos de nombres distintos)
        System.out.println("=== DEMOSTRACIÓN SOBRECARGA (métodos con nombres diferentes) ===");
        SistemaJardin sistema = new SistemaJardin();
        sistema.agregarNino(nino1);
        sistema.agregarNino(nino2);
        sistema.agregarMaestro(maestro1);
        sistema.agregarMaestro(maestro2);

        NinoHerencia encontrado = sistema.buscarNinoPorNombre("Ana");
        System.out.println("Búsqueda por nombre 'Ana': " +
                (encontrado != null ? "ENCONTRADO" : "NO ENCONTRADO"));

        ArrayList<NinoHerencia> ninos3a5 = sistema.buscarNinosPorEdad(3, 5);
        System.out.println("Niños entre 3-5 años: " + ninos3a5.size());

        ArrayList<MaestroHerencia> maestrosMusica = sistema.buscarMaestrosPorEspecialidad("Música");
        System.out.println("Maestros de música: " + maestrosMusica.size());

        // Demostrar SOBRESCRITURA
        System.out.println("\n=== DEMOSTRACIÓN SOBRESCRITURA ===");
        System.out.println("Niño 1 - Detalle: " + nino1.obtenerDetalle());
        System.out.println("Niño 1 - Costo: $" + nino1.calcularCosto());
        System.out.println("Maestro 1 - Detalle: " + maestro1.obtenerDetalle());
        System.out.println("Maestro 1 - Costo: $" + maestro1.calcularCosto());

        // Demostrar POLIMORFISMO
        System.out.println("\n=== DEMOSTRACIÓN POLIMORFISMO ===");
        GestorFinanciero gestor = new GestorFinanciero();

        ArrayList<Persona> personas = new ArrayList<>();
        personas.add(nino1);
        personas.add(maestro1);
        personas.add(nino2);
        personas.add(maestro2);

        System.out.println("\n--- Información de todas las personas ---");
        for (Persona persona : personas) {
            gestor.mostrarInformacion(persona);
            System.out.println("---");
        }

        double total = gestor.calcularTotal(personas);
        System.out.println("\nCosto total mensual del jardín: $" + total);

        System.out.println("\n--- Procesando pagos ---");
        for (Persona persona : personas) {
            gestor.procesarPago(persona);
            System.out.println("---");
        }

        System.out.println("\n=== DEMOSTRACIÓN COMPLETADA ===");
    }
}