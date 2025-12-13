package co.edu.sena.jardin.semana05;

import java.util.ArrayList;

public class GestorFinanciero {

    public void mostrarInformacion(Persona persona) {
        System.out.println(persona.obtenerDetalle());
        System.out.println("Costo asociado: $" + persona.calcularCosto());
    }

    public double calcularTotal(ArrayList<Persona> personas) {
        double total = 0;
        for (Persona persona : personas) {
            total += persona.calcularCosto();
        }
        return total;
    }

    public void procesarPago(Persona persona) {
        System.out.println("Procesando pago para: " + persona.getNombre());
        System.out.println("Monto: $" + persona.calcularCosto());
    }
}