package co.edu.sena.jardin;

public class MainSemana04 {
    public static void main(String[] args) {
        System.out.println("=== SEMANA 4: HERENCIA Y POLIMORFISMO ===\n");

        // Crear array POLIMÓRFICO de Persona
        Persona[] personas = new Persona[4];

        // Llenar array con diferentes tipos (polimorfismo)
        personas[0] = new NiñoHerencia("Ana", "N001", 4, "María", "Párvulos");
        personas[1] = new MaestroHerencia("Laura", "M001", 35, "Desarrollo Infantil", 2000000);
        personas[2] = new NiñoHerencia("Carlos", "N002", 5, "Pedro", "Pre-jardín");
        personas[3] = new MaestroHerencia("Sofía", "M002", 28, "Música", 1800000);

        // Demostrar polimorfismo: mismo tipo, comportamientos diferentes
        System.out.println("=== LISTADO POLIMÓRFICO ===");
        for (Persona persona : personas) {
            persona.mostrarInfo();  // Se ejecuta la versión correcta según el tipo real

            // Verificar si es mayor de edad (método heredado)
            if (persona.esMayorDeEdad()) {
                System.out.println("Esta persona es mayor de edad");
            }

            // Llamar métodos específicos usando instanceof
            if (persona instanceof NiñoHerencia) {
                NiñoHerencia niño = (NiñoHerencia) persona;  // Casting
                System.out.println("¿Necesita vacunas? " + niño.necesitaVacunas());
            } else if (persona instanceof MaestroHerencia) {
                MaestroHerencia maestro = (MaestroHerencia) persona;
                System.out.println("Bono anual: $" + maestro.calcularBono());
            }

            System.out.println("---");
        }

        // Mostrar uso de getRol() polimórfico
        System.out.println("\n=== ROLES DE CADA PERSONA ===");
        for (Persona persona : personas) {
            System.out.println(persona.getNombre() + " → " + persona.getRol());
        }

        System.out.println("\n=== DEMOSTRACIÓN COMPLETADA ===");
    }
}