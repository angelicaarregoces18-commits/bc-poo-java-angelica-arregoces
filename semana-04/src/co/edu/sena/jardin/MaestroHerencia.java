package co.edu.sena.jardin;

public class MaestroHerencia extends Persona {
    // Atributos específicos del maestro
    private String especialidad;
    private double salario;

    // Constructor usando super()
    public MaestroHerencia(String nombre, String identificacion, int edad,
                           String especialidad, double salario) {
        super(nombre, identificacion, edad);
        this.especialidad = especialidad;
        this.salario = salario;
    }

    // Sobrescribir método del padre
    @Override
    public String getRol() {
        return "Maestro del Jardín";
    }

    // Método específico del maestro
    public double calcularBono() {
        return salario * 0.10;  // 10% de bono
    }

    // Sobrescribir mostrarInfo
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Salario: $" + salario);
        System.out.println("Rol: " + getRol());
    }

    // Getters específicos
    public String getEspecialidad() { return especialidad; }
    public double getSalario() { return salario; }
}