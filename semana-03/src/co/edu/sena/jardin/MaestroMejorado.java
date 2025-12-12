package co.edu.sena.jardin;

public class MaestroMejorado {
    private String nombre;
    private String especialidad;
    private int añosExperiencia;
    private double salario;

    // Constructor completo
    public MaestroMejorado(String nombre, String especialidad, int añosExperiencia, double salario) {
        setNombre(nombre);
        setEspecialidad(especialidad);
        setAñosExperiencia(añosExperiencia);
        setSalario(salario);
    }

    // Constructor sin salario (por defecto 0)
    public MaestroMejorado(String nombre, String especialidad, int añosExperiencia) {
        this(nombre, especialidad, añosExperiencia, 0.0);
    }

    // Constructor mínimo
    public MaestroMejorado(String nombre, String especialidad) {
        this(nombre, especialidad, 0, 0.0);
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public int getAñosExperiencia() {
        return añosExperiencia;
    }

    public double getSalario() {
        return salario;
    }

    // Setters con validación
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad no puede estar vacía");
        }
        this.especialidad = especialidad;
    }

    public void setAñosExperiencia(int añosExperiencia) {
        if (añosExperiencia < 0) {
            throw new IllegalArgumentException("Los años de experiencia no pueden ser negativos");
        }
        this.añosExperiencia = añosExperiencia;
    }

    public void setSalario(double salario) {
        if (salario < 0) {
            throw new IllegalArgumentException("El salario no puede ser negativo");
        }
        this.salario = salario;
    }

    // Método de negocio
    public double calcularBono() {
        return añosExperiencia * 50000;
    }

    // Método privado auxiliar
    private boolean esEspecialista() {
        return añosExperiencia >= 5;
    }

    // Método público que usa el método privado
    public String obtenerNivelExperiencia() {
        if (esEspecialista()) {
            return "Especialista";
        } else {
            return "Principiante";
        }
    }
}