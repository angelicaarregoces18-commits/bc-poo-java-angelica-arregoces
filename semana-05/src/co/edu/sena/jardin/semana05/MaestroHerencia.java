package co.edu.sena.jardin.semana05;

public class MaestroHerencia extends Persona {
    private String especialidad;
    private double salario;

    public MaestroHerencia(String nombre, String identificacion, int edad,
                           String especialidad, double salario) {
        super(nombre, identificacion, edad);
        this.especialidad = especialidad;
        this.salario = salario;
    }

    @Override
    public String getRol() {
        return "Maestro del Jardín";
    }

    public double calcularBono() {
        return salario * 0.10;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Salario: $" + salario);
        System.out.println("Rol: " + getRol());
    }

    @Override
    public double calcularCosto() {
        return salario + (salario * 0.10);
    }

    @Override
    public String obtenerDetalle() {
        return "MAESTRO: " + nombre + " - Especialidad: " + especialidad + " - Salario: $" + salario;
    }

    // Getters específicos
    public String getEspecialidad() { return especialidad; }
    public double getSalario() { return salario; }
}