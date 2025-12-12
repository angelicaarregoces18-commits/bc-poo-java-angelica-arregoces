package co.edu.sena.jardin;

public class ActividadMejorada {
    private String nombre;
    private String tipo;
    private int duracionMinutos;
    private String material;

    // Constructor completo
    public ActividadMejorada(String nombre, String tipo, int duracionMinutos, String material) {
        setNombre(nombre);
        setTipo(tipo);
        setDuracionMinutos(duracionMinutos);
        setMaterial(material);
    }

    // Constructor sin material (por defecto "Sin material")
    public ActividadMejorada(String nombre, String tipo, int duracionMinutos) {
        this(nombre, tipo, duracionMinutos, "Sin material");
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public String getMaterial() {
        return material;
    }

    // Setters con validación
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        String[] tiposValidos = {"Académica", "Recreativa", "Artística", "Física"};
        for (String t : tiposValidos) {
            if (t.equals(tipo)) {
                this.tipo = tipo;
                return;
            }
        }
        throw new IllegalArgumentException("Tipo no válido. Use: Académica, Recreativa, Artística o Física");
    }

    public void setDuracionMinutos(int duracionMinutos) {
        if (duracionMinutos < 15 || duracionMinutos > 120) {
            throw new IllegalArgumentException("La duración debe estar entre 15 y 120 minutos");
        }
        this.duracionMinutos = duracionMinutos;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    // Método de negocio
    public boolean esActividadLarga() {
        return duracionMinutos > 60;
    }

    // Método privado auxiliar
    private boolean requiereMaterialEspecial() {
        return !material.equals("Sin material");
    }

    // Método público
    public String obtenerRequisitosMaterial() {
        if (requiereMaterialEspecial()) {
            return "Se requiere: " + material;
        } else {
            return "No se requiere material especial";
        }
    }
}
