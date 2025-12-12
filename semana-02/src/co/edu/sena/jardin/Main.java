package co.edu.sena.jardin;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA JARDIN INFANTIL - SEMANA 2 ===");

        // Nino: constructor con 3 argumentos
        Nino nino1 = new Nino("Sofia Perez", 4, "Maria Perez");
        Nino nino2 = new Nino("Juan Lopez", 6, "Ana Lopez");

        // Maestros: constructor con 3 argumentos (sin el cuarto)
        Maestros maestro1 = new Maestros("Laura Gomez", "Desarrollo Infantil", 5);

        // Nuevas clases de semana 2
        Salon salon1 = new Salon("A-101", 25, "Parvulos");
        Actividad actividad1 = new Actividad("Pintura", "Artistica", 45, "Pinceles y temperas");

        // Crear relación
        Asignacion asignacion1 = new Asignacion(nino1, maestro1, salon1, "Matutino");

        // Usar ArrayList con clase gestora
        JardinInfantil jardin = new JardinInfantil("Semillitas Felices");

        // Agregar niños
        jardin.agregarNino(nino1);
        jardin.agregarNino(nino2);

        // Hacer asignación
        jardin.asignarNinoAMaestro(asignacion1);

        // Mostrar información
        System.out.println("\n=== INFORMACION GENERAL ===");
        jardin.mostrarTodosNinos();
        System.out.println("Total de ninos: " + jardin.contarNinos());

        // Validar asignación
        System.out.println("\nValidacion de asignacion: " +
                (asignacion1.validarAsignacion() ? "APROBADA" : "RECHAZADA"));

        // Mostrar info de actividad
        System.out.println("\nActividad programada: " + actividad1.getDescripcion());
        System.out.println("¿Es actividad larga? " + actividad1.esActividadLarga());

        System.out.println("\n=== SISTEMA COMPLETADO ===");
    }
}