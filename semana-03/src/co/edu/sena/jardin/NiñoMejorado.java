package co.edu.sena.jardin;

public class NiñoMejorado {
    private String nombre;
    private int edad;
    private String nombreAcudiente;
    private boolean activo;

    // Constructor PRINCIPAL
    public NiñoMejorado(String nombre, int edad, String nombreAcudiente) {
        setNombre(nombre);
        setEdad(edad);
        setNombreAcudiente(nombreAcudiente);
        this.activo = true;
    }

    // Constructor ALTERNATIVO (solo nombre y edad)
    public NiñoMejorado(String nombre, int edad) {
        this(nombre, edad, "Sin acudiente registrado");
    }

    // GETTERS
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getNombreAcudiente() { return nombreAcudiente; }
    public boolean isActivo() { return activo; }

    // SETTERS con VALIDACIÓN
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if (edad < 1 || edad > 10) {
            throw new IllegalArgumentException("Edad debe ser entre 1 y 10 años");
        }
        this.edad = edad;
    }

    public void setNombreAcudiente(String nombreAcudiente) {
        if (nombreAcudiente == null || nombreAcudiente.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre del acudiente no puede estar vacío");
        }
        this.nombreAcudiente = nombreAcudiente;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // Método mejorado
    public String determinarGrupo() {
        if (edad <= 2) return "Lactantes";
        if (edad <= 4) return "Párvulos";
        if (edad <= 6) return "Pre-jardín";
        return "No aplica";
    }
}