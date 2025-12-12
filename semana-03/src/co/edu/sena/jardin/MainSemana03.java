package co.edu.sena.jardin;

public class MainSemana03 {
    public static void main(String[] args) {
        System.out.println("=== SEMANA 3: ENCAPSULACIÓN Y CONSTRUCTORES ===\n");

        // 1. Demostrar constructores sobrecargados
        System.out.println("1. CONSTRUCTORES SOBRECARGADOS:");

        NiñoMejorado niño1 = new NiñoMejorado("Ana", 4, "María");
        NiñoMejorado niño2 = new NiñoMejorado("Carlos", 5);

        MaestroMejorado maestro1 = new MaestroMejorado("Laura", "Desarrollo Infantil", 5, 2000000);
        MaestroMejorado maestro2 = new MaestroMejorado("Carlos", "Música", 3);

        SalonMejorado salon1 = new SalonMejorado("A-101", 25, "Párvulos");
        SalonMejorado salon2 = new SalonMejorado("B-202", 15, "Lactantes", false);

        ActividadMejorada actividad1 = new ActividadMejorada("Pintura", "Artística", 45, "Pinceles y témperas");
        ActividadMejorada actividad2 = new ActividadMejorada("Juego Libre", "Recreativa", 30);

        System.out.println("Niño 1: " + niño1.getNombre() + " - " + niño1.getNombreAcudiente());
        System.out.println("Niño 2: " + niño2.getNombre() + " - " + niño2.getNombreAcudiente());
        System.out.println("Maestro 1: " + maestro1.getNombre() + " - Salario: " + maestro1.getSalario());
        System.out.println("Maestro 2: " + maestro2.getNombre() + " - Salario: " + maestro2.getSalario());
        System.out.println("Salón 1: " + salon1.getCodigo() + " - Disponible: " + salon1.isDisponible());
        System.out.println("Salón 2: " + salon2.getCodigo() + " - Disponible: " + salon2.isDisponible());
        System.out.println("Actividad 1: " + actividad1.getNombre() + " - Material: " + actividad1.getMaterial());
        System.out.println("Actividad 2: " + actividad2.getNombre() + " - Material: " + actividad2.getMaterial());

        // 2. Demostrar validaciones en setters
        System.out.println("\n2. VALIDACIONES EN SETTERS:");

        try {
            niño1.setEdad(15); // Esto debe lanzar excepción
        } catch (IllegalArgumentException e) {
            System.out.println("Error al set edad: " + e.getMessage());
        }

        try {
            salon1.setCodigo("101"); // Formato incorrecto
        } catch (IllegalArgumentException e) {
            System.out.println("Error al set código: " + e.getMessage());
        }

        try {
            actividad1.setTipo("Incorrecto"); // Tipo no válido
        } catch (IllegalArgumentException e) {
            System.out.println("Error al set tipo: " + e.getMessage());
        }

        // 3. Demostrar métodos de negocio y métodos privados a través de públicos
        System.out.println("\n3. MÉTODOS DE NEGOCIO Y ENCAPSULACIÓN:");

        System.out.println("Niño 1 - Grupo: " + niño1.determinarGrupo());
        System.out.println("Niño 1 - " + niño1.obtenerInformacionAcudiente());

        System.out.println("Maestro 1 - Bono: " + maestro1.calcularBono());
        System.out.println("Maestro 1 - Nivel: " + maestro1.obtenerNivelExperiencia());

        System.out.println("Salón 1 - ¿Puede albergar 30 niños?: " + salon1.puedeAlbergar(30));
        System.out.println("Salón 1 - Requisitos: " + salon1.obtenerRequisitos());

        System.out.println("Actividad 1 - ¿Es larga?: " + actividad1.esActividadLarga());
        System.out.println("Actividad 1 - " + actividad1.obtenerRequisitosMaterial());

        // 4. Demostrar AsignacionMejorada
        System.out.println("\n4. ASIGNACIÓN MEJORADA:");

        AsignacionMejorada asignacion1 = new AsignacionMejorada(niño1, maestro1, salon1, "Matutino");
        System.out.println(asignacion1.obtenerResumen());
        System.out.println("¿Asignación válida?: " + asignacion1.validarAsignacion());

        // Asignación no válida (salón no disponible)
        AsignacionMejorada asignacion2 = new AsignacionMejorada(niño2, maestro2, salon2);
        System.out.println("\n" + asignacion2.obtenerResumen());
        System.out.println("¿Asignación válida?: " + asignacion2.validarAsignacion());

        System.out.println("\n=== FIN DE DEMOSTRACIÓN ===");
    }
}
