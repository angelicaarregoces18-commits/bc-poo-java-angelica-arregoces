package co.edu.sena.jardin;

public class MaestroMejorado {
    // Atributos PRIVADOS
    private String nombre;
    private String especialidad;
    private int anosExperiencia;
    private int ninosACargo;
    private double salario;
    private boolean activo;

    // Constructor PRINCIPAL
    public MaestroMejorado(String nombre, String especialidad, int anosExperiencia,
                           int ninosACargo, double salario) {
        setNombre(nombre);
        setEspecialidad(especialidad);
        setAnosExperiencia(anosExperiencia);
        setNinosACargo(ninosACargo);
        setSalario(salario);
        this.activo = true;
    }

    // Constructor para maestro NUEVO (sin niños a cargo, salario base)
    public MaestroMejorado(String nombre, String especialidad) {
        this(nombre, especialidad, 0, 0, 1500000); // Salario base para nuevos
    }

    // Constructor para maestro CON EXPERIENCIA
    public MaestroMejorado(String nombre, String especialidad, int anosExperiencia) {
        this(nombre, especialidad, anosExperiencia, 0,
                calcularSalarioBase(anosExperiencia));
    }

    // Método privado para calcular salario (encapsulación)
    private static double calcularSalarioBase(int experiencia) {
        double base = 1500000; // Base $1.5M
        return base + (experiencia * 200000); // $200K por año de experiencia
    }

    // GETTERS
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public int getAnosExperiencia() { return anosExperiencia; }
    public int getNinosACargo() { return ninosACargo; }
    public double getSalario() { return salario; }
    public boolean isActivo() { return activo; }

    // SETTERS con VALIDACIÓN
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().length() < 2) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        this.nombre = nombre;
    }

    public void setEspecialidad(String especialidad) {
        String[] especialidadesValidas = {"Desarrollo Infantil", "Educación Especial",
                "Música", "Arte", "Educación Física"};
        boolean valido = false;
        for (String esp : especialidadesValidas) {
            if (esp.equals(especialidad)) {
                valido = true;
                break;
            }
        }
        if (!valido) {
            throw new IllegalArgumentException("Especialidad inválida");
        }
        this.especialidad = especialidad;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        if (anosExperiencia < 0 || anosExperiencia > 50) {
            throw new IllegalArgumentException("Experiencia inválida");
        }
        this.anosExperiencia = anosExperiencia;
    }

    public void setNinosACargo(int ninosACargo) {
        if (ninosACargo < 0 || ninosACargo > 20) {
            throw new IllegalArgumentException("Máximo 20 niños por maestro");
        }
        this.ninosACargo = ninosACargo;
    }

    public void setSalario(double salario) {
        if (salario < 1500000) {
            throw new IllegalArgumentException("Salario mínimo: $1.5M");
        }
        this.salario = salario;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // Métodos de negocio
    public void agregarNino() {
        if (ninosACargo >= 20) {
            throw new IllegalStateException("No puede tener más de 20 niños");
        }
        ninosACargo++;
    }

    public boolean puedeAsignarMas() {
        return ninosACargo < 20 && activo;
    }

    public double calcularBono() {
        if (ninosACargo >= 15) return salario * 0.20;
        if (ninosACargo >= 10) return salario * 0.15;
        if (ninosACargo >= 5) return salario * 0.10;
        return 0;
    }

    public String getInformacion() {
        return String.format("Maestro: %s - %s (%d años exp.) - %d niños a cargo - Salario: $%,.0f - %s",
                nombre, especialidad, anosExperiencia, ninosACargo, salario,
                activo ? "ACTIVO" : "INACTIVO");
    }
}