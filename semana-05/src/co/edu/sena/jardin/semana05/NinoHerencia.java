package co.edu.sena.jardin.semana05;

public class NinoHerencia extends Persona {
    private String nombreAcudiente;
    private String nivelEducativo;

    public NinoHerencia(String nombre, String identificacion, int edad,
                        String nombreAcudiente, String nivelEducativo) {
        super(nombre, identificacion, edad);
        this.nombreAcudiente = nombreAcudiente;
        this.nivelEducativo = nivelEducativo;
    }

    @Override
    public String getRol() {
        return "Niño del Jardín";
    }

    public boolean necesitaVacunas() {
        return edad < 5;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Acudiente: " + nombreAcudiente);
        System.out.println("Nivel: " + nivelEducativo);
        System.out.println("Rol: " + getRol());
    }

    @Override
    public double calcularCosto() {
        if (edad <= 3) return 300000;
        else if (edad <= 5) return 250000;
        else return 200000;
    }

    @Override
    public String obtenerDetalle() {
        return "NIÑO: " + nombre + " (" + edad + " años) - Nivel: " + nivelEducativo;
    }

    // Getters específicos
    public String getNombreAcudiente() { return nombreAcudiente; }
    public String getNivelEducativo() { return nivelEducativo; }
}
