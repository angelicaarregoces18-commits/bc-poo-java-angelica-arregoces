package co.edu.sena.jardin;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DEL JARDÍN INFANTIL ===\n");

        Maestros maestro1 = new Maestros("Laura Gómez", "Desarrollo Infantil", 5);
        Maestros maestro2 = new Maestros("Carlos Ruiz", "Educación Especial", 3);

        Nino nino1 = new Nino("Sofía Pérez", 4, "María Pérez", "Ninguna");
        Nino nino2 = new Nino("Juan López", 6, "Ana López", "Polen");

        System.out.println("--- MAESTROS DEL JARDÍN ---");
        maestro1.mostrarDatos();
        System.out.println();
        maestro2.mostrarDatos();

        System.out.println("\n--- NIÑOS INSCRITOS ---");
        nino1.mostrarInformacion();
        System.out.println("Grupo asignado: " + nino1.determinarGrupo());

        System.out.println();
        nino2.mostrarInformacion();
        System.out.println("Grupo asignado: " + nino2.determinarGrupo());

        System.out.println("\n--- FUNCIONALIDADES ---");

        maestro1.agregarNino();
        maestro1.agregarNino();

        // Verificar si puede asignar más
        System.out.println("\n¿" + maestro1.getNombre() + " puede asignar más niños? " +
                (maestro1.puedeAsignarMas() ? "SÍ" : "NO"));

        nino2.setActivo(false);
        System.out.println("\n--- Estado actualizado de " + nino2.getNombre() + " ---");
        nino2.mostrarInformacion();

        System.out.println("\n¿" + nino1.getNombre() + " puede ingresar? " +
                (nino1.puedeIngresar() ? "SÍ" : "NO"));
    }
}