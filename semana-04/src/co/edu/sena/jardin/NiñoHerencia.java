package co.edu.sena.jardin;

public class NiñoHerencia extends Persona {
    // Atributos específicos del niño
    private String nombreAcudiente;
    private String nivelEducativo;

    // Constructor usando super()
    public NiñoHerencia(String nombre, String identificacion, int edad,
                        String nombreAcudiente, String nivelEducativo) {
        super(nombre, identificacion, edad);  // Llama al constructor del padre
        this.nombreAcudiente = nombreAcudiente;
        this.nivelEducativo = nivelEducativo;
    }

    // Sobrescribir método del padre
    @Override
    public String getRol() {
        return "Niño del Jardín";
    }

    // Método específico del niño
    public boolean necesitaVacunas() {
        return edad < 5;
    }

    // Sobrescribir mostrarInfo para añadir info específica
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();  // Llama al método del padre
        System.out.println("Acudiente: " + nombreAcudiente);
        System.out.println("Nivel: " + nivelEducativo);
        System.out.println("Rol: " + getRol());
    }

    // Getters específicos
    public String getNombreAcudiente() { return nombreAcudiente; }
    public String getNivelEducativo() { return nivelEducativo; }
}