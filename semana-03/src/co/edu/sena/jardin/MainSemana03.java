package co.edu.sena.jardin;

public class MainSemana03 {
    public static void main(String[] args) {
        System.out.println("=== SEMANA 3: DEMOSTRACIÓN ENCAPSULACIÓN ===\n");

        // 1. Crear objetos con diferentes constructores
        NiñoMejorado niño1 = new NiñoMejorado("Ana", 4, "María");
        NiñoMejorado niño2 = new NiñoMejorado("Carlos", 3); // Constructor alternativo

        // 2. Demostrar validación en setters
        System.out.println("1. Demostración validación en setters:");
        try {
            niño1.setEdad(15); // Esto debe fallar
            System.out.println("Edad asignada: 15");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Error capturado: " + e.getMessage());
        }

        // 3. Demostrar uso de getters
        System.out.println("\n2. Demostración getters:");
        System.out.println("Niño: " + niño1.getNombre());
        System.out.println("Edad: " + niño1.getEdad());
        System.out.println("Acudiente: " + niño1.getNombreAcudiente());
        System.out.println("Grupo: " + niño1.determinarGrupo());

        // 4. Crear otras clases mejoradas
        System.out.println("\n3. Creación de otras clases mejoradas:");
        SalonMejorado salon1 = new SalonMejorado("A-101", 25, "Párvulos");
        MaestroMejorado maestro1 = new MaestroMejorado("Laura", "Desarrollo Infantil", 5);

        System.out.println("✓ Salón creado: " + salon1.getCodigo());
        System.out.println("✓ Maestro creado: " + maestro1.getNombre());

        // 5. Demostrar this()
        System.out.println("\n4. Demostración de this():");
        NiñoMejorado niño3 = new NiñoMejorado("Pedro", 5);
        System.out.println("Niño creado con constructor alternativo:");
        System.out.println("  Nombre: " + niño3.getNombre());
        System.out.println("  Acudiente (por defecto): " + niño3.getNombreAcudiente());

        System.out.println("\n=== DEMOSTRACIÓN COMPLETADA ===");
    }
}
