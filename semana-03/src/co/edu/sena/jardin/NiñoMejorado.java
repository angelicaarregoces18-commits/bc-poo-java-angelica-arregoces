package co.edu.sena.jardin;

public class NiñoMejorado {
    private String nombre;
    private int edad;
    private String nombreAcudiente;
    private boolean activo;

    // Constructor completo
    public NiñoMejorado(String nombre, int edad, String nombreAcudiente, boolean activo) {
        setNombre(nombre);
        setEdad(edad);
        setNombreAcudiente(nombreAcudiente);
        setActivo(activo);
    }

    // Constructor sin activo (por defecto true)
    public NiñoMejorado(String nombre, int edad, String nombreAcudiente) {
        this(nombre, edad, nombreAcudiente, true);
    }

    // Constructor mínimo (sin acudiente, por defecto "Sin acudiente")
    public NiñoMejorado(String nombre, int edad) {
        this(nombre, edad, "Sin acudiente", true);
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getNombreAcudiente() {
        return nombreAcudiente;
    }

    public boolean isActivo() {
        return activo;
    }

    // Setters con validación
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if (edad < 1 || edad > 10) {
            throw new IllegalArgumentException("La edad debe estar entre 1 y 10 años");
        }
        this.edad = edad;
    }

    public void setNombreAcudiente(String nombreAcudiente) {
        if (nombreAcudiente == null || nombreAcudiente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del acudiente no puede estar vacío");
        }
        this.nombreAcudiente = nombreAcudiente;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // Método de negocio
    public String determinarGrupo() {
        if (edad <= 2) return "Lactantes";
        if (edad <= 4) return "Párvulos";
        if (edad <= 6) return "Pre-jardín";
        return "No aplica";
    }

    // Método privado auxiliar (para demostrar encapsulación)
    private boolean tieneAcudienteRegistrado() {
        return !nombreAcudiente.equals("Sin acudiente");
    }

    // Método público que usa el método privado
    public String obtenerInformacionAcudiente() {
        if (tieneAcudienteRegistrado()) {
            return "Acudiente: " + nombreAcudiente;
        } else {
            return "No tiene acudiente registrado";
        }
    }
}