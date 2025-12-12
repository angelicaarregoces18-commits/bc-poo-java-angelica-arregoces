package co.edu.sena.jardin;

public class ActividadMejorada {
    // Atributos PRIVADOS
    private String nombre;
    private String tipo; // "Académica", "Recreativa", "Artística", "Deportiva"
    private int duracionMinutos;
    private String materialRequerido;
    private boolean requiereEspacioExterior;

    // Constructor PRINCIPAL
    public ActividadMejorada(String nombre, String tipo, int duracionMinutos,
                             String materialRequerido, boolean requiereEspacioExterior) {
        setNombre(nombre);
        setTipo(tipo);
        setDuracionMinutos(duracionMinutos);
        setMaterialRequerido(materialRequerido);
        setRequiereEspacioExterior(requiereEspacioExterior);
    }

    // Constructor para actividades INTERIORES (sin espacio exterior)
    public ActividadMejorada(String nombre, String tipo, int duracionMinutos,
                             String materialRequerido) {
        this(nombre, tipo, duracionMinutos, materialRequerido, false);
    }

    // Constructor para actividades SIMPLES (sin material específico)
    public ActividadMejorada(String nombre, String tipo, int duracionMinutos) {
        this(nombre, tipo, duracionMinutos, "Ninguno", false);
    }

    // GETTERS
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getDuracionMinutos() { return duracionMinutos; }
    public String getMaterialRequerido() { return materialRequerido; }
    public boolean isRequiereEspacioExterior() { return requiereEspacioExterior; }

    // SETTERS con VALIDACIÓN
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().length() < 3) {
            throw new IllegalArgumentException("Nombre debe tener al menos 3 caracteres");
        }
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        String[] tiposValidos = {"Académica", "Recreativa", "Artística", "Deportiva"};
        boolean valido = false;
        for (String t : tiposValidos) {
            if (t.equals(tipo)) {
                valido = true;
                break;
            }
        }
        if (!valido) {
            throw new IllegalArgumentException("Tipo de actividad inválido");
        }
        this.tipo = tipo;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        if (duracionMinutos < 15 || duracionMinutos > 180) {
            throw new IllegalArgumentException("Duración debe ser entre 15 y 180 minutos");
        }
        this.duracionMinutos = duracionMinutos;
    }

    public void setMaterialRequerido(String materialRequerido) {
        this.materialRequerido = materialRequerido;
    }

    public void setRequiereEspacioExterior(boolean requiereEspacioExterior) {
        this.requiereEspacioExterior = requiereEspacioExterior;
    }

    // Métodos de negocio
    public boolean esActividadLarga() {
        return duracionMinutos > 60;
    }

    public boolean esActividadInterior() {
        return !requiereEspacioExterior;
    }

    public String getDescripcion() {
        return String.format("%s (%s) - %d minutos. Material: %s. %s",
                nombre, tipo, duracionMinutos, materialRequerido,
                requiereEspacioExterior ? "Requiere espacio exterior" : "Interior");
    }

    public double calcularCostoMaterial() {
        // Ejemplo simple: costo basado en duración y tipo
        double costoBase = duracionMinutos * 100; // $100 por minuto
        if (tipo.equals("Artística")) costoBase *= 1.5;
        if (requiereEspacioExterior) costoBase *= 0.8; // Descuento para exterior
        return costoBase;
    }
}
